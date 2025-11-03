package domain.checks;

import domain.patterns.ClassGraph;
import domain.OurClass;
import domain.patterns.NodeType;
import domain.EdgeType;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class ObserverPatternCheck implements Check {
    OrCheck orCheck;
    public ObserverPatternCheck() {
        List<Check> patternChecks = new ArrayList<>();
        // Observer as it appears in the slides
        ClassGraph classGraph1 = new ClassGraph("Subject",NodeType.ABSTRACT);
        classGraph1.addClass("Observer", NodeType.INTERFACE);
        classGraph1.addClass("ConcreteSubject", NodeType.CONCRETE);
        classGraph1.addClass("ConcreteObserver", NodeType.CONCRETE);
        classGraph1.addEdge("ConcreteSubject","Subject",EdgeType.EXTENDS);
        classGraph1.addEdge("ConcreteObserver","Observer",EdgeType.IMPLEMENTS);
        classGraph1.addEdge("ConcreteObserver","ConcreteSubject",EdgeType.HAS_ONE);
        classGraph1.addEdge("Subject","Observer",EdgeType.HAS_MANY);

        ClassGraph classGraph2 = new ClassGraph("Subject",NodeType.CONCRETE);
        classGraph2.addClass("Observer", NodeType.INTERFACE);
        classGraph2.addClass("ConcreteObserver", NodeType.CONCRETE);
        classGraph2.addEdge("ConcreteObserver","Observer",EdgeType.IMPLEMENTS);
        classGraph2.addEdge("Subject","Observer",EdgeType.HAS_MANY);

        patternChecks.add(new PatternCheck(classGraph1));
        patternChecks.add(new PatternCheck(classGraph2));

        orCheck = new OrCheck(patternChecks);
    }

    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
//        System.out.println("Checking Pattern or Whatever for "+classToCheck+"\n==============================");
        return orCheck.matches(classToCheck, classes);
    }

    @Override
    public String getResultTemplate(String className) {
        return orCheck.getAggregateResultString();
    }
}
