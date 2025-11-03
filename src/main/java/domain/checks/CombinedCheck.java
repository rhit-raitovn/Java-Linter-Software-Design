package domain.checks;

import java.util.List;

abstract public class CombinedCheck implements Check {
    protected List<Check> checks;

    public CombinedCheck(List<Check> checks) {
        this.checks = checks;
    }

    @Override
    public String getResultTemplate(String className) {
        return getAggregateResultString();
    }

    abstract String getAggregateResultString();
}
