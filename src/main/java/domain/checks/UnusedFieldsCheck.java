package domain.checks;

import domain.InternalCheck;
import domain.OurClass;
import domain.OurField;
import domain.OurMethod;
import java.util.HashSet;
import java.util.Set;

public class UnusedFieldsCheck extends InternalCheck {

    private Set<String> unusedFieldNames;
    private boolean skipped; // Flag to track if the check was skipped.

    @Override
    public boolean evaluateCheck(OurClass clazz) {
        // 🛑 DEBUG LOG: Check class type before anything else.

        // 🛑 SKIP CHECK if it's an interface and return immediately.
        if (clazz.isInterface()) {
            unusedFieldNames = new HashSet<>();
            skipped = true;
            return false;
        }

        // 🛑 SKIP CHECK if it's a data class.
        if (isDataClass(clazz)) {
            unusedFieldNames = new HashSet<>();
            skipped = true;
            return false;
        }

        skipped = false;

        // 🛠 Collect all field references in the class from all its methods.
        Set<String> referencedFields = new HashSet<>();
        for (OurMethod method : clazz.getMethods()) {
            for (String dep : method.getDependencies()) {
                referencedFields.add(normalize(dep));
            }
        }

        // 🔍 Identify truly unused fields.
        unusedFieldNames = new HashSet<>();
        for (OurField field : clazz.getFields()) {
            if (!referencedFields.contains(field.getName())) {
                unusedFieldNames.add(field.getName());
            }
        }

        return !unusedFieldNames.isEmpty();
    }

    @Override
    public String getResultTemplate(String className) {
        // 🚨 SKIP REPORTING if this check was intentionally skipped.
        if (skipped) {
            return "";
        }
        if (unusedFieldNames == null || unusedFieldNames.isEmpty()) {
            return className + " has no unused fields.";
        }
        return className + " has unused fields: " + String.join(", ", unusedFieldNames) + ".";
    }

    // Helper to normalize field references (removes "this." prefix)
    private String normalize(String reference) {
        return reference.startsWith("this.") ? reference.substring(5) : reference;
    }

    // Heuristic: consider a method trivial if its name indicates it's just a getter, setter, or common utility.
    private boolean isTrivialMethod(OurMethod method) {
        String name = method.getName();
        return name.startsWith("get") || name.startsWith("set") || name.startsWith("is")
                || name.equals("toString") || name.equals("hashCode") || name.equals("equals");
    }

    // Heuristic: consider a class a data class if all its non-constructor methods are trivial.
    private boolean isDataClass(OurClass clazz) {
        for (OurMethod method : clazz.getMethods()) {
            if (!method.isConstructor() && !isTrivialMethod(method)) {
                return false;
            }
        }
        return true;
    }
}
