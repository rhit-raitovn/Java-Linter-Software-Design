package domain.checks;

import domain.InternalCheck;
import domain.OurClass;
import domain.OurField;
import domain.OurMethod;

import java.util.Map;

public class BadNamingCheck extends InternalCheck {
    private boolean firstMethodCheck = true;
    private boolean firstFieldCheck = true;

    @Override
    public boolean importantMethod(OurMethod method, String classToCheck, Map<String, OurClass> classes) {
        String methodName = method.getName();
        if (firstMethodCheck) {
            if (methodName.equals("<init>")) {
                return false;
            }
            if (isSnakeCased(methodName)) {
                firstMethodCheck = false;
                return false;
            } else if (isCamelCased(methodName)) {
                firstMethodCheck = false;
                return false;
            } else {
                return true; // it's important because it's bad
            }
        }
        // bad
        boolean matchesNoConvention = !(isSnakeCased(methodName) || isCamelCased(methodName));
        return (matchesNoConvention) && !methodName.equals("<init>");
    }

    @Override
    public boolean importantField(OurField field, String classToCheck, Map<String, OurClass> classes) {
        String fieldName = field.getName();

        if (firstFieldCheck) {
            if (fieldName.equals("<init>")) {
                return false;
            }
            if (isSnakeCased(fieldName)) {
                firstFieldCheck = false;
                return false;
            } else if (isCamelCased(fieldName)) {
                firstFieldCheck = false;
                return false;
            } else {
                return true; // it's important because it's bad
            }
        }
        // bad
        boolean matchesNoConvention = !(isSnakeCased(fieldName) || isCamelCased(fieldName));
        return ( matchesNoConvention)  && !fieldName.equals("<init>");
    }

    private boolean isCamelCased(String name) {
        return  name.matches("^(?!.+_.)[a-z_]\\w*[a-z_]$") || isAllLowercase(name);
    }

    private boolean isSnakeCased(String name) {
        return name.matches("[a-zA-Z]+(_[a-zA-Z]+)*") || isAllLowercase(name);
    }

    private boolean isAllLowercase(String name) {
        for (char c : name.toCharArray()) {
            if (!('a' <= c && c <= 'z')) {
                return false;
            }
        }

        return true;
    }

    @Override
    public boolean evaluateCheck(OurClass clazz) {
        return !importantMethods.isEmpty() || !importantFields.isEmpty();
    }

    @Override
    public String getResultTemplate(String className) {

        StringBuilder sb = new StringBuilder(className+" has the following poorly named: \n");

        if (!importantMethods.isEmpty()) {
            sb.append("Methods: \n");
            for (OurMethod method : importantMethods) {
                sb.append(method.getName()).append("\n");
            }
        }
        if (!importantFields.isEmpty()) {
            sb.append("Fields: \n");
            for (OurField field : importantFields) {
                sb.append(field.getName()).append("\n");
            }
        }
        return sb.toString();    }
}
