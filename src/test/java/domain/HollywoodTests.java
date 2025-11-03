package domain;


import domain.checks.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HollywoodTests {

    static CheckResult result;
    static Check check = new HollywoodCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void hollywoodViolationFound() {
        assertTrue(result.createResultStrings().stream().anyMatch(string -> string.contains("SimpleGame/SwingAdapter")));
    }

    @Test
    public void hollywoodViolationNotFound() {
        assertFalse(result.createResultStrings().stream().anyMatch(string -> string.contains("draw")));
    }
}

