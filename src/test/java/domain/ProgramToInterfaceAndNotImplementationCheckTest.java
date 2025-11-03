package domain;


import domain.checks.AdapterPatternCheck;
import domain.checks.Check;
import domain.checks.ProgramToInterfaceAndNotImplementationCheck;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProgramToInterfaceAndNotImplementationCheckTest {

    static CheckResult result;
    static Check check = new ProgramToInterfaceAndNotImplementationCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void programToInterfaceAndNotImplementationFound() {
        assertTrue(result.createResultStrings().stream().anyMatch(string -> string.contains("SwingAdapter")));
    }

    @Test
    public void programToInterfaceAndNotImplementationNotFound() {
        assertFalse(result.createResultStrings().stream().anyMatch(string -> string.contains("JFrame")));
    }
}

