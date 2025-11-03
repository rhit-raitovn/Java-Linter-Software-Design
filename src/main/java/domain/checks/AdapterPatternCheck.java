package domain.checks;

import domain.EdgeType;
import domain.OurClass;
import domain.patterns.ClassGraph;
import domain.patterns.NodeType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class AdapterPatternCheck implements Check {
    OrCheck orCheck;

    public AdapterPatternCheck() {
        List<Check> checks = new ArrayList<>();

        ClassGraph classGraph = new ClassGraph("Adapter", NodeType.CONCRETE);
        adapterSetup(classGraph);
        classGraph.addEdge("Caller","AdapterInt", EdgeType.HAS_ONE);
        checks.add(new PatternCheck(classGraph));

        classGraph = new ClassGraph("Adapter", NodeType.CONCRETE);
        adapterSetup(classGraph);
        classGraph.addEdge("Caller","AdapterInt", EdgeType.HAS_MANY);
        checks.add(new PatternCheck(classGraph));

        orCheck = new OrCheck(checks);
    }

    private void adapterSetup(ClassGraph classGraph) {
        classGraph.addClass("Caller", NodeType.CONCRETE);
        classGraph.addClass("Adaptee", NodeType.CONCRETE);
        classGraph.addClass("AdapterInt", NodeType.INTERFACE);
        classGraph.addEdge("Adapter","AdapterInt", EdgeType.IMPLEMENTS);
        classGraph.addEdge("Adapter","Adaptee", EdgeType.HAS_ONE);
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
