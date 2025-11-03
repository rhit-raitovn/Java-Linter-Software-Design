package domain.patterns;
import domain.EdgeType;
import domain.OurClass;
import domain.Pair;

import java.util.ArrayList;
import java.util.*;

public class ClassGraph {
    private final Map<String, NodeType> classes;
    private final Map<String,List<Pair<String, Set<EdgeType>>>> edges; // we're using this like a terrible map
    private String mainClass;

    public ClassGraph(String mainClassName, NodeType mainClassType) {
        this.classes = new HashMap<>();
        this.edges = new HashMap<>();
        this.addClass(mainClassName, mainClassType);
        this.setMainClass(mainClassName);
    }

    public ClassGraph(String classToCheck, Map<String, OurClass> classes) {
        this.classes = new HashMap<>();
        this.edges = new HashMap<>();
        // add all nodes
        for (String className : classes.keySet()) {
            OurClass node = classes.get(className);
            this.addClass(className, this.convertToNodeType(node));
        }
        // add all edges
        for (String className : classes.keySet()) {
            OurClass node = classes.get(className);
            Set<String> dependOn = node.getDependencies();
            for (String dependOnName : dependOn) {
                this.addEdge(className, dependOnName, EdgeType.DEPENDS_ON);
            }
            Set<String> hasA = node.hasA2();
            for (String hasAName : hasA) {
                this.addEdge(className,hasAName, EdgeType.HAS_ONE);
            }
            Set<String> hasMany = node.hasMany2();
            for (String hasManyName : hasMany) {
                this.addEdge(className,hasManyName, EdgeType.HAS_MANY);
            }
            String extend = node.superClass();
            if (extend != null && !extend.isEmpty()) {
                this.addEdge(className, extend, EdgeType.EXTENDS);
            }
            Set<String> implement = new HashSet<>(node.interfaces());
            for (String implementName: implement) {
                this.addEdge(className, implementName, EdgeType.IMPLEMENTS);
            }
        }
        this.setMainClass(classToCheck);
    }

    public int numberOfClasses() {
        return this.classes.size();
    }

    private boolean setMainClass(String mainClassName) {
        if (!classes.containsKey(mainClassName)) {
            return false;
        }
        this.mainClass = mainClassName;
        return true;
    }

    public String getMainClass() {
        return mainClass; // will be null if its null
    }

    public boolean addClass(String className, NodeType nodeType) {
        classes.put(className, nodeType);
        return true;
    }

    public boolean addEdge(String from, String to, EdgeType edgeType) {
        if (!classes.containsKey(from) || !classes.containsKey(to)) {
            return false;
        }
        return this.internalAddEdge(from, to, edgeType) && this.internalAddEdge(to, from, this.getReverseEdgeType(edgeType));
    }

    private boolean internalAddEdge(String from, String to, EdgeType edgeType) {
        List<Pair<String,Set<EdgeType>>> currentEdges = edges.getOrDefault(from, new ArrayList<>());
        boolean added = false;
        for (Pair<String,Set<EdgeType>> pair : currentEdges) {
            if (pair.a.equals(to)) {
                Set<EdgeType> set = pair.b;
                set.add(edgeType);
                added = true;
                break;
            }
        }
        if (!added) {
            Set<EdgeType> toAdd = new HashSet<>();
            toAdd.add(edgeType);
            currentEdges.add(new Pair<>(to, toAdd));
            added = true;
        }

        edges.put(from, currentEdges);
        return added;
    }

    public List<Pair<String, Set<EdgeType>>> getEdges(String className) {
        return this.edges.getOrDefault(className, new ArrayList<>());
    }

    public NodeType convertToNodeType(OurClass node) {
        if (node.isAbstract()) {
            return NodeType.ABSTRACT;
        } else if (node.isInterface()) {
            return NodeType.INTERFACE;
        } else {
            return NodeType.CONCRETE;
        }
    }

    public NodeType getNodeType(String className) {
        return this.classes.get(className);
    }

    public Set<EdgeType> getEdgeTypes(String from, String to) {
        if (!classes.containsKey(from) || !classes.containsKey(to)) {
            return Collections.emptySet();
        }
        List<Pair<String, Set<EdgeType>>> fromEdges = this.getEdges(from);
        for (Pair<String, Set<EdgeType>> fromEdge : fromEdges) {
            if (fromEdge.a.equals(to)) {
                return fromEdge.b;
            }
        }
        return Collections.emptySet();
    }

    private EdgeType getReverseEdgeType(EdgeType edgeType) {
        switch (edgeType) {
            case DEPENDS_ON:
                return EdgeType.REVERSE_DEPENDS_ON;
            case HAS_ONE:
                return EdgeType.REVERSE_HAS_ONE;
            case HAS_MANY:
                return EdgeType.REVERSE_HAS_MANY;
            case EXTENDS:
                return EdgeType.REVERSE_EXTENDS;
            case IMPLEMENTS:
                return EdgeType.REVERSE_IMPLEMENTS;
            default:
                return null;
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("Classes: ");
        for (String className : classes.keySet()) {
            builder.append(className + ": " + classes.get(className)+", ");
        }
        for (String className : classes.keySet()) {
            builder.append("\nFrom Node "+className + ": \n");
            List<Pair<String, Set<EdgeType>>> edges = this.getEdges(className);
            for (Pair<String, Set<EdgeType>> edge : edges) {
                builder.append("To Node "+edge.a+": ");
                for (EdgeType edgeType : edge.b) {
                    builder.append(edgeType + ", ");
                }
            }
        }
        builder.append("\n");
        return builder.toString();
    }
}
