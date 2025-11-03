package domain.checks;

import domain.InternalCheck;
import domain.OurClass;
import domain.OurMethod;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class StringEqualsCheck extends InternalCheck {
    private List<String> violations;

    public StringEqualsCheck() {
        super();
        violations = new ArrayList<>();
    }

    /**
     * If any method's dependencies include the marker "STRING_COMPARE_==",
     * a violation is recorded.
     */
    @Override
    public boolean evaluateCheck(OurClass clazz) {
        violations.clear();
        for (OurMethod method : clazz.getMethods()) {
            Set<String> deps = method.getDependencies();
            // Only record a violation if both markers are present.
            if (deps.contains("STRING_COMPARE_==") && deps.contains("java/lang/String")) {
                violations.add(getResultTemplate(clazz.getName()));
            }
        }
        return !violations.isEmpty();
    }


    public List<String> getViolations() {
        return violations;
    }

    @Override
    public String getResultTemplate(String className) {
        return className + " '==' for string comparison instead of equals() method.";
    }
}
