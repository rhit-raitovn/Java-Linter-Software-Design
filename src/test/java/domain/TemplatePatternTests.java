package domain;


import domain.checks.Check;
import domain.checks.StrategyPatternCheck;
import domain.checks.TemplatePatternCheck;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TemplatePatternTests {

    static CheckResult result;
    static Check check = new TemplatePatternCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void templatePatternFound() {
        assertTrue(result.createResultStrings().stream().anyMatch(string -> string.contains("Character")));
    }

    @Test
    public void templatePatternNotFound() {
        assertFalse(result.createResultStrings().stream().anyMatch(string -> string.contains("MyUI")));
    }
}

