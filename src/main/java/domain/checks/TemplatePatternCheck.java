package domain.checks;

import domain.InternalCheck;
import domain.OurClass;
import domain.OurMethod;
import java.util.List;

public class TemplatePatternCheck extends InternalCheck {
    @Override
    public boolean evaluateCheck(OurClass clazz) {
        // Check if the class is abstract
        if (!clazz.isAbstract()) {
            return false;
        }

        boolean hasAbstractMethod = false;
        boolean hasTemplateMethod = false;
        List<OurMethod> methods = clazz.getMethods();

        for (OurMethod method : methods) {
            if (!method.isConstructor() && method.isAbstract()) {
                hasAbstractMethod = true;
                break;
            }
        }

        for (OurMethod method : methods) {
            if (method.isConstructor() || method.isAbstract()) {
                continue;
            }
            for (OurMethod calledMethod : methods) {
                if (calledMethod.isAbstract() &&
                        method.getInnerMethods().stream()
                                .anyMatch(pair -> pair.getFirst().equals(calledMethod.getName()))) {
                    hasTemplateMethod = true;
                    break;
                }
            }
            if (hasTemplateMethod) {
                break;
            }
        }

        return hasAbstractMethod && hasTemplateMethod;
    }

    @Override
    public String getResultTemplate(String className) {
        return "Class " + className + " follows the Template Method Pattern.";
    }
}