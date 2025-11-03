package domain;

import java.util.List;
import java.util.Set;

public interface OurMethod {
    Set<String> getDependencies();
    String getName();
    String getType();
    List<String> getParams();
    List<String> getException();
    boolean isConstructor();
    boolean isVoid();
    List<Pair<String, String>> getInnerMethods();

    boolean isAbstract();
}
