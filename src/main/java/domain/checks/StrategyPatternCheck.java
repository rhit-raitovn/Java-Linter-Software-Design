package domain.checks;

import domain.InternalCheck;
import domain.OurClass;
import domain.OurField;
import domain.OurMethod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StrategyPatternCheck extends InternalCheck {
    private Map<String, List<String>> interfaces;

    public StrategyPatternCheck() {
        interfaces = new HashMap<>();
    }

    @Override
    public boolean importantField(OurField field, String classToCheck, Map<String, OurClass> classes) {
        interfaces.put(classToCheck, new ArrayList<String>());

        if (!field.isPrimitive() && classes.get(field.getType()) != null && classes.get(field.getType()).isInterface()) {
            interfaces.get(classToCheck).add(field.getType());
            return true;
        }
        return false;
    }

    @Override
    public boolean importantMethod(OurMethod method, String classToCheck, Map<String, OurClass> classes) {
        if (interfaces.get(classToCheck) == null) return false;

        for (String s : method.getParams()) {
            if (interfaces.get(classToCheck).contains(s)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean evaluateCheck(OurClass clazz) {
        return !importantMethods.isEmpty();
    }

    @Override
    public String getResultTemplate(String className) {
        return className + " has the following strategies: " + String.join(", ", interfaces.get(className)) + ".";
    }
}
