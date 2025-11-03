package datasource;

import domain.OurField;
import org.objectweb.asm.tree.FieldNode;

public class ASMFieldAdapter implements OurField {
    private FieldNode fieldNode;
    private ASMAccessSpecifier accessSpecifier;

    public ASMFieldAdapter(FieldNode fieldNode) {
        this.fieldNode = fieldNode;
        this.accessSpecifier = new ASMAccessSpecifier(fieldNode.access);
    }

    @Override
    public String getName() {
        return fieldNode.name;
    }

    @Override
    public String getRawType() {
        return fieldNode.desc.replaceAll(";", "").substring(1);
    }

    @Override
    public String getType() {

        String type = fieldNode.desc.replaceAll("\\[", "").replaceAll(";", "");
        if (type.length() == 1){
            return type;
        }
        if (type.contains("java/util/List") || type.contains("java/util/Set") || type.contains("java/util/ArrayList")) {
            type = fieldNode.signature.replaceAll(";", "");
            type = type.substring(type.indexOf("<")+2, type.lastIndexOf(">"));
        } else {
            type = type.substring(1);
        }

        return type;
    }

    @Override
    public boolean isPrimitive() {
        String type = getType();

        return type.length() == 1;
    }

    @Override
    public boolean isMany() {
        String type = fieldNode.desc;
        return (type.contains("java/util/List") || type.contains("java/util/ArrayList") || type.contains("["));
    }

    @Override
    public boolean isPrivate() {
        return accessSpecifier.isPrivate();
    }

    @Override
    public boolean isPublic() {
        return accessSpecifier.isPublic();
    }

    @Override
    public boolean isStatic() {
        return accessSpecifier.isStatic();
    }
}
