package domain.checks;

import domain.InternalCheck;
import domain.OurClass;
import domain.OurMethod;
import domain.Pair;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

public class HollywoodCheck extends InternalCheck {
    private Set<String> violations = new HashSet<>();
    @Override
    public boolean evaluateCheck(OurClass clazz) {
        // all of the interfaces implemented, and all of the methods involved
        Set<String> interfaceMethods = new HashSet<>();
        for (String interfaces: clazz.interfaces()) {
            List<OurMethod> cur = classMap.get(interfaces).getMethods();
            for (OurMethod m: cur) {
                interfaceMethods.add(m.getName());
            }
        }

        if (interfaceMethods.isEmpty()) {
            return false;
        }

        List<String> justOurMethods = new ArrayList<>();
        for (OurMethod m: clazz.getMethods()) {
            if (!interfaceMethods.contains(m.getName())) {
                justOurMethods.add(m.getName());
            }
        }

        // getInnerMethods clutches (returns pair of name of the method and the class it belongs to)
        boolean found = false;
        for (String className:this.classMap.keySet()) {
            for (OurMethod m: classMap.get(className).getMethods()) {
                for (Pair<String,String> p:m.getInnerMethods()) {
                    String methodName = p.a;
                    String methodClass = p.b;
                    // if they're calling a method that belongs to only us
                    if (justOurMethods.contains(methodName) && methodClass.equals(clazz.getName()) && !methodName.equals("<init>")) {
                        violations.add(className+" at "+methodName+" violates the Hollywood Principle by calling "+clazz.getName()+"'s method "+methodName);
                        found = true;
                    }
                }
            }
        }

        return found;
    }

    @Override
    public String getResultTemplate(String className) {
        if (!violations.isEmpty()) {
            StringBuilder sb = new StringBuilder("Found the following violations:\n");
            for (String violation:violations) {
                sb.append("\t\t").append(violation).append("\n");
            }
            return sb.toString();
        }
        return "";
    }
}
