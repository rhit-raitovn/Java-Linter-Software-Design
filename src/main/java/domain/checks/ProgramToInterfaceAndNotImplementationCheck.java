package domain.checks;

import domain.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProgramToInterfaceAndNotImplementationCheck implements Check {

    private List<String> callers;

    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
        callers = new ArrayList<>();
        OurClass ourClass = classes.get(classToCheck);
        if (ourClass.isInterface() || ourClass.isAbstract()) {
            return false;
        }
        if (ourClass.interfaces().isEmpty()) {
            return false;
        }
        for (OurClass otherClass : classes.values()) {
            if (otherClass.getDependencies().contains(classToCheck)){
                callers.add(otherClass.getName());
            }
        }
        return !callers.isEmpty();
    }

    @Override
    public String getResultTemplate(String className) {
        StringBuilder result = new StringBuilder("\u001B[33m");
        result.append(className);
        result.append(" is directly referenced but it implements an interface!\n");
        result.append("\t\t");
        result.append("Referenced by:\n");
        callers.forEach(caller -> result.append("\t\t\t").append(caller).append("\n"));
        result.append("\u001B[0m");
        return result.toString();
    }
}
