package domain.checks;

import domain.*;

import java.util.*;

public class PrincipleOfLeastKnowledgeCheck implements Check {
    Set<String> violators;

    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
        List<OurMethod> methods = classes.get(classToCheck).getMethods();
        List<OurField> fields = classes.get(classToCheck).getFields();
        Set<String> supers = getSuperClasses(classToCheck, classes);
        // Allows classes defined inside another class to use its methods
        if(classToCheck.contains("$")) {
            supers.add(classToCheck.substring(0, classToCheck.indexOf('$')));
        }
        violators = new HashSet<>();
        for(OurMethod m : methods) {
            List<String> innerConstructors = new ArrayList<>();
            for(Pair<String, String> im : m.getInnerMethods()) {
                String owner = im.from;
                String name = im.to;

                // Iterators typically return a call to new, so using their methods is not a violation.
                // Can result in edge cases.
                if(owner.toLowerCase().contains("iterator")) {
                    continue;
                }

                // Methods called on thrown objects do not violate PLK
                if(owner.equals("java/lang/Throwable")) {
                    continue;
                }

                // Static method calls do not violate PLK
                if(name.startsWith("STATIC!")) {
                    continue;
                }

                // Checks if inner method is constructing a new object
                if(name.equals("<init>")) {
                    innerConstructors.add(owner);
                    continue;
                }

                // Checks if inner method belongs to this class or a superclass
                if(supers.contains(owner)) {
                    continue;
                }

                // Checks if inner method belongs to one of the current method's parameters
                if(m.getParams().contains(owner)) {
                    continue;
                }

                // Checks if inner method belongs to one this class's fields or its superclasses' fields
                if(checkFieldsOfSupers(owner, supers, classes)) {
                    continue;
                }

                // Allows System.out.println, can result in false negatives for other PrintStreams
                if(owner.equals("java/io/PrintStream") && name.equals("println")) {
                    continue;
                }

                // Exceptions do not violate PLK
                if(owner.toLowerCase().contains("exception")) {
                    continue;
                }

                // Checks if inner method belongs to a class that was constructed by the current method
                if(!innerConstructors.contains(owner)) {
                    violators.add(m.getName());
                }
            }
        }
        return !violators.isEmpty();
    }

    private boolean checkFieldsOfSupers(String owner, Set<String> supers, Map<String, OurClass> classes) {
        for(String s : supers) {
            if(ownerInFields(owner, classes.get(s).getFields())) {
                return true;
            }
        }
        return false;
    }

    private boolean ownerInFields(String owner, List<OurField> fields) {
        for(OurField field : fields) {
            if(field.getRawType().equals(owner) || field.getType().equals(owner)) {
                return true;
            }
        }
        return false;
    }

    private Set<String> getSuperClasses(String classToCheck, Map<String, OurClass> classes) {
        Set<String> supers = new HashSet<>();
        String current = classToCheck;
        while(classes.containsKey(current)) {
            supers.add(current);
            current = classes.get(current).superClass();
        }
        return supers;
    }

    @Override
    public String getResultTemplate(String className) {
        return "Class " + className + " violates the Principle of Least Knowledge in the following method(s): "
                + String.join(", ", violators) + ".";
    }
}
