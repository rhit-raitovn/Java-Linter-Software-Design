package datasource;

import org.objectweb.asm.Opcodes;

public class ASMAccessSpecifier {

    int access;

    public ASMAccessSpecifier (int access) {
        this.access = access;
    }

    public boolean isPublic() {
        return ((access & Opcodes.ACC_PUBLIC) != 0);
    }

    public boolean isPrivate() {
        return ((access & Opcodes.ACC_PRIVATE) != 0);
    }

    public boolean isStatic() {
        return ((access & Opcodes.ACC_STATIC) != 0);
    }

    public boolean isAbstract() { return ((access & Opcodes.ACC_ABSTRACT) != 0) && (!isInterface()); }

    public boolean isInterface() { return ((access & Opcodes.ACC_INTERFACE) != 0); }
}
