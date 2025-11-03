package domain;


import domain.checks.Check;
import domain.checks.DataClassCheck;
import domain.checks.DecoratorPatternCheck;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DataClassTests {

    static CheckResult result;
    static Check check = new DataClassCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void dataClassFound() {
        assertTrue(result.createResultStrings().stream().anyMatch(string ->string.contains("Position")));
    }

    @Test
    public void dataClassNotFound() {
        assertFalse(result.createResultStrings().contains("Game"));
    }
}

