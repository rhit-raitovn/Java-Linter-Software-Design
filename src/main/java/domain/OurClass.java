package domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class OurClass {
    protected List<OurField> fields;
    protected List<OurMethod> methods;

    public abstract String getName();
    public abstract String getPrettyName();
    public abstract String superClass();
    public abstract List<String> interfaces();
    public abstract boolean isAbstract();
    public abstract boolean isInterface();
    public abstract boolean isPublic();
    public abstract boolean isPrivate();

    public Set<String> hasA() {
        Set<String> result = new HashSet<>();
        for (OurField field : fields) {
//            System.out.println("tapatipo1: "+field.getType());
            if (!field.isPrimitive() && !field.isMany()) {
//                System.out.println("tapatipo2: "+field.getType());
                result.add(field.getType());
            }
        }
        return result;
    }

    public Set<String> hasMany() {
        Set<String> result = new HashSet<>();
        for (OurField field : fields) {
            if (!field.isPrimitive() && field.isMany()) {
                result.add(field.getType());
            }
        }
        return result;
    }

    public Set<String> hasA2() {
        Set<String> result = new HashSet<>();
        for (OurField field : fields) {
            if (!field.isMany()) {
                result.add(field.getType());
            }
        }
        return result;
    }

    public Set<String> hasMany2() {
        Set<String> result = new HashSet<>();
        for (OurField field : fields) {
            if (field.isMany()) {
                result.add(field.getType());
            }
        }
        return result;
    }

    public Set<String> getDependencies() {
        Set<String> result = new HashSet<>();
        for (OurField field : fields) {
            if (!field.isPrimitive()) {
                result.add(field.getType());
            }
        }
        for (OurMethod method : methods) {
            result.addAll(method.getDependencies());
        }
        return result;
    }

    public List<OurMethod> getMethods() {
        return this.methods;
    }
    public List<OurField> getFields() {
        return this.fields;
    }

}
