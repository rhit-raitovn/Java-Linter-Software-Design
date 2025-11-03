package domain;


import domain.checks.Check;
import domain.checks.SingleResponsibilityCheck;
import domain.checks.StrategyPatternCheck;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SingleResponsibilityTests {

    static CheckResult result;
    static Check check = new SingleResponsibilityCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void singleResponsibilityFound() {
        assertTrue(result.createResultStrings().stream().anyMatch(string -> string.contains("Player")));
    }

    @Test
    public void singleResponsibilityNotFound() {
        assertFalse(result.createResultStrings().stream().anyMatch(string -> string.contains("MyUI")));
    }
}

