package domain.checks;

import domain.OurClass;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class OrCheck extends CombinedCheck {
    StringBuilder sb = new StringBuilder();
    public OrCheck(List<Check> checks) {
        super(checks);
    }

    @Override
    public boolean matches(String classToCheck, Map<String, OurClass> classes) {
        Iterator<Check> checkIterator = checks.iterator();
        while (checkIterator.hasNext()) {
            Check check = checkIterator.next();
            if (check.matches(classToCheck, classes)) {
                sb.append(check.getResultTemplate(classToCheck));
                if (checkIterator.hasNext()) {
                    sb.append("\n");
                }
                return true;
            }
        }

        return false;
    }

    public String getAggregateResultString() {
        return sb.toString();
    }
}
