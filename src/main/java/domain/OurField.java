package domain;

public interface OurField {

    public String getName();
    public String getRawType();
    public String getType();
    public boolean isPrimitive();
    public boolean isMany();
    public boolean isPrivate();
    public boolean isPublic();
    public boolean isStatic();
}
