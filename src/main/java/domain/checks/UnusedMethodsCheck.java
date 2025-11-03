package domain.checks;

import domain.OurClass;
import domain.OurMethod;
import domain.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class UnusedMethodsCheck implements Check {
	List<String> unused;

	@Override
	public boolean matches(String classToCheck, Map<String, OurClass> classes) {
		List<OurMethod> methods = classes.get(classToCheck).getMethods();
		List<String> methodNames = new ArrayList<>();
		unused = new ArrayList<>();
		methods.forEach(m -> methodNames.add(m.getName()));
		methodNames.remove("<clinit>");
		methodNames.remove("main");
		for(OurClass c : classes.values()) {
			for(OurMethod m : c.getMethods()) {
				for(Pair<String, String> im : m.getInnerMethods()) {
					if(checkSubClasses(im.from, classToCheck, classes)) {
						methodNames.remove(im.to);
					}
				}
			}
		}
		// By this point the only remaining method names are those that haven't been used
		unused.addAll(methodNames);
		return !unused.isEmpty();
	}

	private boolean checkSubClasses(String owner, String classToCheck, Map<String, OurClass> classes) {
		String current = classToCheck;
		while(classes.containsKey(current)) {
			if(current.equals(owner)) {
				return true;
			}
			boolean changed = false;
			for(OurClass clazz : classes.values()) {
				if(clazz.superClass().equals(current)) {
					current = clazz.getName();
					changed = true;
				}
			}
			if(!changed) {
				return false;
			}
		}
		return false;
	}

	@Override
	public String getResultTemplate(String className) {
		return "Class " + className + " has the following unused methods: " + String.join(", ", unused) + ".";
	}
}
