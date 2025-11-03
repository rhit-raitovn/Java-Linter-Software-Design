package domain.checks;

import domain.OurClass;

import java.util.Map;

public class MissingImplementationOfAbstractClassCheck implements Check {
    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
        if (!classes.get(classToCheck).isAbstract()){
            return false;
        }
        for (OurClass clazz : classes.values()) {
            if (clazz.superClass().equals(classToCheck)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String getResultTemplate(String className) {
        return "\u001B[31m" + "Abstract class " + className + " is missing a concrete implementation!" + "\u001B[0m";
    }
}
