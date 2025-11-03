package domain;


import domain.checks.AdapterPatternCheck;
import domain.checks.Check;
import domain.checks.DecoratorPatternCheck;
import domain.checks.ObserverPatternCheck;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ObserverPatternTests {

    static CheckResult result;
    static Check check = new ObserverPatternCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void observerPatternFound() {
        assertTrue(result.createResultStrings().stream().anyMatch(string -> string.contains("Observer -> SimpleGame/Record")));
    }

    @Test
    public void observerPatternNotFound() {
        assertFalse(result.createResultStrings().stream().anyMatch(string -> string.contains("Observer -> SimpleGame/JFrame")));
    }
}

