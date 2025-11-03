package domain.checks;

import domain.InternalCheck;
import domain.OurClass;
import domain.OurMethod;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SingleResponsibilityCheck extends InternalCheck {
    private List<String> violations;
    private static final int MAX_METHODS_THRESHOLD = 5;
    private DataClassCheck dataCheck;

    public SingleResponsibilityCheck() {
        super();
        violations = new ArrayList<>();
        dataCheck = new DataClassCheck();
    }

    @Override
    public boolean importantMethod(OurMethod method, String classToCheck, Map<String, OurClass> classes) {
        return dataCheck.importantMethod(method, classToCheck, classes);
    }

    @Override
    public boolean evaluateCheck(OurClass clazz) {
        violations.clear(); // Clear violations to avoid stale data

        if (clazz == null || clazz.getMethods() == null) {
            return false; // No methods, no violation
        }

        int methodCount = clazz.getMethods().size();

        if (methodCount > MAX_METHODS_THRESHOLD) {
            violations.add("Class '" + clazz.getName() + "' has " + methodCount + " methods, exceeding the threshold of "
                    + MAX_METHODS_THRESHOLD + ". This may indicate multiple responsibilities.");
        }

        return !violations.isEmpty();
    }

    public List<String> getViolations() {
        return new ArrayList<>(violations); // Return a copy to avoid external modification
    }

    @Override
    public String getResultTemplate(String className) {
        return className + " should ideally have a single responsibility.";
    }
}
