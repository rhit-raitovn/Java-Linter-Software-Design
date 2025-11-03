package domain.checks;

import domain.EdgeType;
import domain.OurClass;
import domain.Pair;
import domain.patterns.ClassGraph;

import java.util.*;

public class PatternCheck implements Check {
    private final ClassGraph pattern;
    private final StringBuilder sb;
    public PatternCheck(ClassGraph pattern) {
        this.pattern = pattern;
        this.sb = new StringBuilder("Matched patterns: \n");
    }

    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
        // Strategy
        // We traverse the classgraph, starting from the main class
        // We look for matches with the ourclass
        // then once we have that list of anchors we run the traversal against all of thm
        // BFS
//        System.out.println("Pattern class to check: "+this.pattern.getMainClass());
        ClassGraph ourClassGraph = new ClassGraph(classToCheck, classes);
//        System.out.println("Our class to check: "+classToCheck);
//        if (classToCheck.equals("A")) {
//            System.out.println("Pattern class graph: \n"+this.pattern);
//            System.out.println("Our class graph: \n"+ourClassGraph);
//        }
        return patternMatch(this.pattern, ourClassGraph);
    }

    private boolean patternMatch(ClassGraph pattern, ClassGraph ourClassGraph) {
        String patternRoot = pattern.getMainClass();
        String ourRoot = ourClassGraph.getMainClass();
        // ArrayList is the accumulator of nodes; Pair<PatternName, OurClassName>
        // First HashMap is map version of accumulator of node; Map<PatternName, OurClassName>
        // HashSet of visited nodes in the pattern is the keys
        List<Pair<String, String>> acc = new ArrayList<>();
        Map<String,String> accMap = new HashMap<>();
        if (pattern.getNodeType(patternRoot) != ourClassGraph.getNodeType(ourRoot)) {
            return false;
        }
        acc.add(new Pair<>(patternRoot, ourRoot));
        accMap.put(patternRoot, ourRoot);
        return recursiveHelper(
                patternRoot,
                ourRoot,
                acc,
                accMap,
                pattern,
                ourClassGraph);
    }

    private boolean recursiveHelper(String patternRoot,
                                    String ourRoot,
                                    List<Pair<String, String>> acc,
                                    Map<String,String> accMap,
                                    ClassGraph pattern,
                                    ClassGraph ourClassGraph) {
        // initialize a boolean to false
        // will be or'd against the output of every call, or we just return
        // true up ourselves
        boolean found = false;
        // match correct class type, otherwise remove from accumulators and return
        // false
        if (pattern.getNodeType(patternRoot) != ourClassGraph.getNodeType(ourRoot)) {
            Pair<String, String> pair = acc.remove(acc.size() - 1);
            accMap.remove(pair.a);
            return false;
        }

        // check if the length of the accumulator is the same as the number of
        // nodes in the pattern. If it is, run a check of all node pairs for
        // analogous match of their edge relationship (so like our graph's
        // edges need to be at least as connected as the pattern's). It should
        // be O(pattern size or edges^2) or whatever, but will rarely happen
        // return true if it succeeds and print/add to the string output thing.
        // Don't forget to remove the last node before returning true regardless
        if (acc.size() == pattern.numberOfClasses()) {
            for (int i = 0; i < acc.size(); i++) {
                for (int j = 0; j < acc.size(); j++) {
                    String patternNodeFrom = acc.get(i).a;
                    String patternNodeTo = acc.get(j).a;
                    String ourClassNodeFrom = acc.get(i).b;
                    String ourClassNodeTo = acc.get(j).b;
                    Set<EdgeType> patternEdgeTypes = pattern.getEdgeTypes(patternNodeFrom,patternNodeTo);
                    Set<EdgeType> ourClassEdgeTypes = ourClassGraph.getEdgeTypes(ourClassNodeFrom,ourClassNodeTo);
//                    System.out.println("Pattern edges"+patternEdgeTypes);
//                    System.out.println("Our class edges"+ourClassEdgeTypes);
                    if (!ourClassEdgeTypes.containsAll(patternEdgeTypes)) { // it fits the pattern
                        Pair<String, String> pair = acc.remove(acc.size() - 1);
                        accMap.remove(pair.a);
                        return false;
                    }
                }
            }
            addMatchToOutputString(acc);
            Pair<String, String> pair = acc.remove(acc.size() - 1);
            accMap.remove(pair.a);
            return true;
        }
        // dfs traverse through the pattern graph
        // depending on the edge type for our current adjacent in the pattern
        // graph, only iterate through analogous ones in our class graph and,
        // for every matching pair, make the iteration downward and build
        // both accumulators and pass the next roots. The matching pair must
        // gel with the accumulator; if we've already committed to a pattern-
        // our class binding, then we can't undermine it
        List<Pair<String, Set<EdgeType>>> patternEdges = pattern.getEdges(patternRoot);
        for (Pair<String, Set<EdgeType>> patternEdge : patternEdges) {
            String patternTo = patternEdge.a;
            Set<EdgeType> patternEdgeTypes = patternEdge.b;
            if (!accMap.containsKey(patternTo)) { // checks gelling by preventing us from reusing this mapping
                List<Pair<String, Set<EdgeType>>> ourEdges = ourClassGraph.getEdges(ourRoot);
                for (Pair<String, Set<EdgeType>> ourEdge : ourEdges) {
                    String ourEdgeTo = ourEdge.a;
                    Set<EdgeType> ourEdgeTypes = ourEdge.b;
                    if (ourEdgeTypes.containsAll(patternEdgeTypes)) {
                        acc.add(new Pair<>(patternTo, ourEdgeTo));
                        accMap.put(patternTo, ourEdgeTo);
                        // recursiveHelper(String patternRoot,
                        //                                   String ourRoot,
                        //                                   List<Pair<String, String>> acc,
                        //                                   Map<String,String> accMap,
                        //                                   ClassGraph pattern,
                        //                                   ClassGraph ourClassGraph)
                        found |= recursiveHelper(
                                patternTo,
                                ourEdgeTo,
                                acc,
                                accMap,
                                pattern,
                                ourClassGraph
                        );
                    }
                }
            }
        }
        return found;
        // NOTE: we can check analogous connections easily; the ourClassGraph's
        // specific edge set can do .containsAll on the pattern's
    }

    private void addMatchToOutputString(List<Pair<String, String>> acc) {
        Iterator<Pair<String, String>> iterator = acc.iterator();
        while (iterator.hasNext()) {
            Pair<String, String> edge = iterator.next();
            sb.append("\t\t");
            sb.append("\u001B[32m").append(edge.a).append(" -> ").append(edge.b);;
            if (iterator.hasNext()) {
                sb.append("\n");
            }
            sb.append("\u001B[0m");
        }
    }

    @Override
    public String getResultTemplate(String className) {
        return sb.toString();
    }
}
