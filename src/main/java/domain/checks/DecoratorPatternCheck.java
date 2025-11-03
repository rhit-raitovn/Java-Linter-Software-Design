package domain.checks;

import domain.patterns.ClassGraph;
import domain.OurClass;
import domain.patterns.NodeType;
import domain.EdgeType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DecoratorPatternCheck implements Check {
    OrCheck orCheck;

    public DecoratorPatternCheck() {
        List<Check> checks = new ArrayList<>();

        // Abstract class version
        ClassGraph classGraph = new ClassGraph("Decorator",NodeType.ABSTRACT);
        classGraph.addClass("Core", NodeType.ABSTRACT);
        classGraph.addEdge("Decorator","Core",EdgeType.EXTENDS);
        classGraph.addEdge("Decorator","Core",EdgeType.HAS_ONE);
        checks.add(new PatternCheck(classGraph));

        // Interface version
        classGraph = new ClassGraph("Decorator",NodeType.ABSTRACT);
        classGraph.addClass("Core", NodeType.INTERFACE);
        classGraph.addEdge("Decorator","Core",EdgeType.IMPLEMENTS);
        classGraph.addEdge("Decorator","Core",EdgeType.HAS_ONE);
        checks.add(new PatternCheck(classGraph));

        orCheck = new OrCheck(checks);
    }

    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
        return orCheck.matches(classToCheck, classes);
    }

    @Override
    public String getResultTemplate(String className) {
        return orCheck.getAggregateResultString();
    }
}
