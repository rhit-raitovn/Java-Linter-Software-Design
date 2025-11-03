package domain;

import domain.checks.Check;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

abstract public class InternalCheck implements Check {
    protected List<OurField> importantFields;
    protected List<OurMethod> importantMethods;
    protected Map<String, OurClass> classMap;

    public InternalCheck() {
        importantFields = new ArrayList<>();
        importantMethods = new ArrayList<>();
    }

    @Override
    public final boolean matches(String classToCheck, Map<String, OurClass> classes) {
        this.classMap = classes;
        importantFields = new ArrayList<>();
        importantMethods = new ArrayList<>();

        for (OurField field : classes.get(classToCheck).fields) {
            if (importantField(field, classToCheck, classes)) {
                importantFields.add(field);
            }
        }

        for (OurMethod method : classes.get(classToCheck).methods) {
            if (importantMethod(method, classToCheck, classes)) {
                importantMethods.add(method);
            }
        }

        return evaluateCheck(classes.get(classToCheck));
    }

    public boolean importantField(OurField field, String classToCheck, Map<String, OurClass> classes) {return true;}
    public boolean importantMethod(OurMethod method, String classToCheck, Map<String, OurClass> classes) {return true;}

    public abstract boolean evaluateCheck(OurClass clazz);
}
