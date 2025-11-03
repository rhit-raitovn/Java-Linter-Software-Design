package domain;

import java.util.ArrayList;
import java.util.List;

public class CheckResult {
    private List<String> positives;
    private String checkName;

    public CheckResult(List<String> positives) {
        this.positives = positives;
    }

    public CheckResult(List<String> positives, String checkName) {
        this.positives = positives;
        this.checkName = checkName;
    }

    public List<String> getPositives() {
        return positives;
    }

    public List<String> createResultStrings() {
        List<String> result = new ArrayList<>();
        result.add(checkName);

        if (positives.isEmpty()){
            result.add("  ✔   Nothing found.");
        }

        for (String positive : positives) {
            result.add("  ⁉️  " + positive);
        }

        return result;
    }
}
