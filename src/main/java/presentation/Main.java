package presentation;

import domain.checks.Check;
import domain.CheckResult;
import domain.checks.*;
import domain.Linter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws IOException {
        List<CheckResult> results = new ArrayList<>();

        if(args.length < 1) {
            System.err.println("Usage: java presentation.Main <directory-path>");
            System.exit(1);
        } else if (args.length < 2) {
            Linter linter = linterSetup(args);

            // Run all registered checks.
            results = linter.runAllChecks();
        } else {
            Linter linter = linterSetup(args);

            results.add(linter.runCheck(args[1]));
        }

        // Print the results.
        System.out.println("\n=== Linter Analysis Report ===");
        for (CheckResult result : results) {
            List<String> strings = result.createResultStrings();
            for (String line : strings) {
                System.out.println(line);
            }
            System.out.println();
        }
    }

    private static Linter linterSetup(String[] args) throws IOException {
        // The directory containing .class files is the first argument.
        String directoryPath = args[0];

        // Create a Linter instance with an initially empty class list.
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        // Configure the linter: this will use FileLoader to load all .class files from the directory.
        linter.configure(new String[]{directoryPath});

        // Register your lint checks in this method.
        addAllChecks(linter);

        return linter;
    }

    private static void addAllChecks(Linter linter) {
        Map<String, Check> allChecks = Map.ofEntries(
                Map.entry("Missing Implementation Of Abstract Class Check", new MissingImplementationOfAbstractClassCheck()),
                Map.entry("Data Class Check", new DataClassCheck()),
                Map.entry("Single Responsibility Check", new SingleResponsibilityCheck()),
                Map.entry("Unused Fields Check", new UnusedFieldsCheck()),
                Map.entry("Program to Interface, Not Implementation Check", new ProgramToInterfaceAndNotImplementationCheck()),
                Map.entry("Unused Methods Check", new UnusedMethodsCheck()),
                Map.entry("Principle of Least Knowledge Check", new PrincipleOfLeastKnowledgeCheck()),
                Map.entry("Favor Composition over Inheritance Principle Check", new CompositionOverInheritanceCheck()),
                Map.entry("Bad Naming Check", new BadNamingCheck()),
                Map.entry("Hollywood Principle Check", new HollywoodCheck()),

                // PATTERNS
                Map.entry("Strategy Pattern Check", new StrategyPatternCheck()),
                Map.entry("Adapter Pattern Check", new AdapterPatternCheck()),
                Map.entry("Template Pattern Check", new TemplatePatternCheck()),
                Map.entry("Observer Pattern Check", new ObserverPatternCheck()),
                Map.entry("Decorator Pattern Check", new DecoratorPatternCheck())
        );

        for (String key : allChecks.keySet()) {
            linter.registerCheck(key, allChecks.get(key));
        }
    }
}
