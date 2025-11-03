package domain.checks;

import domain.InternalCheck;
import domain.OurClass;
import domain.OurMethod;

import java.util.Map;

public class DataClassCheck extends InternalCheck {
    @Override
    public boolean importantMethod(OurMethod method, String classToCheck, Map<String, OurClass> classes) {
        return  !method.getName().matches("get[A-Za-z]*") &&
                !method.getName().matches("set[A-Za-z]*") &&
                !method.getName().matches("is[A-Za-z]*") &&
                !method.getName().matches("toString") &&
                !method.isConstructor();
    }
    
    @Override
    public boolean evaluateCheck(OurClass clazz) {
        return importantMethods.isEmpty() && !clazz.isInterface() && !clazz.isAbstract();
    }

    @Override
    public String getResultTemplate(String className) {
        return className + " is a data class.";
    }
}
