package domain.checks;

import domain.OurClass;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class AndCheck extends CombinedCheck {
    StringBuilder sb = new StringBuilder();
    public AndCheck(List<Check> checks) {
        super(checks);
    }

    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
        Iterator<Check> checkIterator = checks.iterator();
        while (checkIterator.hasNext()) {
            Check check = checkIterator.next();
            if (!check.matches(classToCheck, classes)) {
                sb.append(check.getResultTemplate(classToCheck));
                if (checkIterator.hasNext()) {
                    sb.append("\n");
                }
                return false;
            }
        }

        return true;
    }

    public String getAggregateResultString() {
        return sb.toString();
    }
}
