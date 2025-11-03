package domain;

import datasource.ASMClassAdapter;
import datasource.FileLoader;
import domain.checks.Check;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

public class Linter {
    // Map of class name to our parsed class representation.
    private final Map<String, OurClass> classes;
    // Map of check name to Check instance.
    private final Map<String, Check> checks;

    public Linter(List<String> classNames) {
        this.classes = new HashMap<>();
        this.checks = new HashMap<>();
        // Prepopulate with provided class names (if any)
        for(String name : classNames) {
            classes.put(name, null);
        }
    }

    public void registerCheck(String name, Check check) {
        checks.put(name, check);
    }

    /**
     * Runs the check registered under the given name against all loaded classes.
     */
    public CheckResult runCheck(String name) {
        Check check = checks.get(name);
        List<String> positives = new ArrayList<>();
        if (check != null) {
            // For each class, run the check
            for (String className : classes.keySet()) {
                if (check.matches(className, classes)) {
                    positives.add(check.getResultTemplate(className));
                }
            }
            return new CheckResult(positives, name);
        } else {
            positives.add("No check found for: " + name);
            return new CheckResult(positives, name);
        }
    }

    /**
     * Runs all registered checks.
     */
    public List<CheckResult> runAllChecks() {
        List<CheckResult> results = new ArrayList<>();
        for(String name : checks.keySet()) {
            results.add(runCheck(name));
        }
        return results;
    }

    /**
     * Configures the linter based on command-line input.
     * Expects args[0] to be the path to the directory containing .class files.
     * Uses FileLoader to load all such files and populates the classes map.
     */
    public void configure(String[] args) {
        String path = args[0];
        FileLoader fileLoader = new FileLoader(path);
        List<byte[]> classBytes = fileLoader.loadClassBytes();
        for (byte[] bytes : classBytes) {
            OurClass ourClass = new ASMClassAdapter(bytes);
            classes.put(ourClass.getName(), ourClass);
        }
    }
}
