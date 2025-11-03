package datasource;

import domain.OurClass;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.ArrayList;
import java.util.List;

public class ASMClassAdapter extends OurClass {
    private ClassNode classNode;
    private ASMAccessSpecifier accessSpecifier;

    public ASMClassAdapter(byte[] inputStream) {
        ClassReader reader = new ClassReader(inputStream);
        classNode = new ClassNode();
        reader.accept(classNode, ClassReader.EXPAND_FRAMES);

        accessSpecifier = new ASMAccessSpecifier(classNode.access);

        this.fields = new ArrayList<>();
        for (FieldNode fieldNode : classNode.fields) {
//            System.out.println("nombre: "+fieldNode.name);
            this.fields.add(new ASMFieldAdapter(fieldNode));
//            System.out.println("tipo: "+this.fields.get(fields.size()-1).getType());
        }

        this.methods = new ArrayList<>();
        for (MethodNode methodNode : classNode.methods) {
            this.methods.add(new ASMMethodAdapter(methodNode));
        }
    }

    @Override
    public String getName() {
        return classNode.name;
    }

    @Override
    public String getPrettyName() {
        return classNode.name.substring(classNode.name.lastIndexOf("/") + 1);
    }

    @Override
    public String superClass() {
        return classNode.superName;
    }

    @Override
    public List<String> interfaces() {
        return classNode.interfaces;
    }

    @Override
    public boolean isAbstract() {
        return accessSpecifier.isAbstract();
    }

    @Override
    public boolean isInterface() {
        return accessSpecifier.isInterface();
    }

    @Override
    public boolean isPublic() {
        return accessSpecifier.isPublic();
    }

    @Override
    public boolean isPrivate() {
        return accessSpecifier.isPrivate();
    }
}
