package domain.checks;

import domain.OurClass;

import java.util.Map;

public interface Check {
    boolean matches(String classToCheck, Map<String, OurClass> classes);
    String getResultTemplate(String className);
}
