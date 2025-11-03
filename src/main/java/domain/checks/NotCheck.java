package domain.checks;

import domain.OurClass;

import java.util.List;
import java.util.Map;

public class NotCheck implements Check {
    Check check;
    public NotCheck(Check check) {
        this.check = check;
    }

    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
            return !check.matches(classToCheck, classes);
    }

    @Override
    public String getResultTemplate(String className) {
        return "Class "+className+" does not meet the given check";
    }
}
