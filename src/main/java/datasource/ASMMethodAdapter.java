package datasource;

import domain.OurMethod;
import domain.Pair;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ASMMethodAdapter implements OurMethod {
    private MethodNode methodNode;
    private ASMAccessSpecifier accessSpecifier;


    public ASMMethodAdapter(MethodNode methodNode) {

        accessSpecifier = new ASMAccessSpecifier(methodNode.access);
        this.methodNode = methodNode;
    }

    @Override
    public List<String> getParams() {
        List<String> params = new ArrayList<>();
        String parameters = methodNode.desc.substring(1, methodNode.desc.lastIndexOf(')'));
        while(!parameters.isEmpty()) {
            boolean isArray = false;
            String current = "";
            if(parameters.startsWith("[")) {
                isArray = true;
                parameters = parameters.substring(1);
            }
            if(parameters.startsWith("L")) {
                current = parameters.substring(1, parameters.indexOf(';'));
                parameters = parameters.substring(parameters.indexOf(';') + 1);
            }
            else {
                current = parameters.substring(0, 1);
                parameters = parameters.substring(1);
            }
            if(isArray) {
                current += "[]";
            }
            params.add(current);
        }
        return params;
    }

    @Override
    public Set<String> getDependencies() {
        Set<String> dependencies = new HashSet<>();
        if(getType().startsWith("L")) {
            dependencies.add(getType());
        }
        List<String> params = getParams();
        params.forEach(p -> {
            if(p.length() > 1) {
                p = p.replaceAll("\\[]", "");
                dependencies.add(p);
            }
        });
        return dependencies;
    }

    @Override
    public String getType() {
        String type = methodNode.desc.substring(methodNode.desc.lastIndexOf(')') + 1);
        if(type.startsWith("L")) {
            type = type.substring(1);
        }
        if(type.endsWith(";")) {
            type = type.substring(0, type.length() - 1);
        }
        return type;
    }

    @Override
    public String getName() {
        return methodNode.name;
    }

    @Override
    public List<String> getException() {
        return methodNode.exceptions;
    }

    @Override
    public boolean isConstructor() {
        return getName().equals("<init>") || getName().equals("<clinit>");
    }

    @Override
    public boolean isVoid() {
        return getType().equals("V");
    }

    @Override
    public List<Pair<String, String>> getInnerMethods() {
        List<Pair<String, String>> methods = new ArrayList<>();
        InsnList instructions = methodNode.instructions;
        instructions.forEach(i -> {
            if(i instanceof MethodInsnNode) {
                MethodInsnNode methodCall = (MethodInsnNode) i;
                String name = methodCall.name;
                int staticOpcode = 184;
                if(methodCall.getOpcode() == staticOpcode) {
                    name = "STATIC!" + name;
                }
                methods.add(new Pair<String, String>(name, methodCall.owner));
            }
        });
        return methods;
    }

    @Override
    public boolean isAbstract() {
        return accessSpecifier.isAbstract();
    }
}