package domain.checks;

import domain.EdgeType;
import domain.OurClass;
import domain.patterns.ClassGraph;
import domain.patterns.NodeType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CompositionOverInheritanceCheck implements Check {
    Check orCheck;

    public CompositionOverInheritanceCheck() {
        List<Check> checks = new ArrayList<>();

        ClassGraph classGraph = new ClassGraph("C", NodeType.CONCRETE);
        classGraph.addClass("A", NodeType.CONCRETE);
        adapterSetup(classGraph);
        checks.add(new PatternCheck(classGraph));

        classGraph = new ClassGraph("C", NodeType.CONCRETE);
        classGraph.addClass("A", NodeType.ABSTRACT);
        adapterSetup(classGraph);
        checks.add(new PatternCheck(classGraph));

        orCheck = new OrCheck(checks);
    }

    private void adapterSetup(ClassGraph classGraph) {
        classGraph.addClass("B", NodeType.CONCRETE);
        classGraph.addEdge("C","B", EdgeType.EXTENDS);
        classGraph.addEdge("B","A", EdgeType.EXTENDS);
    }

    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
        return orCheck.matches(classToCheck, classes);
    }

    @Override
    public String getResultTemplate(String className) {
        return className + " should be implemented using composition instead of inheritance.";
    }
}
