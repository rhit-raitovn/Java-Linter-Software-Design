package domain;


import domain.checks.Check;
import domain.checks.MissingImplementationOfAbstractClassCheck;
import domain.checks.ProgramToInterfaceAndNotImplementationCheck;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MissingImplementationOfAbstractClassCheckTest {

    static CheckResult result;
    static Check check = new MissingImplementationOfAbstractClassCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void missingImplementationOfAbstractClassFound() {
        assertTrue(result.createResultStrings().stream().anyMatch(string -> string.contains("Ability")));
    }

    @Test
    public void missingImplementationOfAbstractClassNotFound() {
        assertFalse(result.createResultStrings().stream().anyMatch(string -> string.contains("Player")));
    }
}

