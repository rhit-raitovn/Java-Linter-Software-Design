package domain;


import domain.checks.BadNamingCheck;
import domain.checks.Check;
import domain.checks.SingleResponsibilityCheck;
import domain.checks.UnusedFieldsCheck;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BadMethodAndFieldNamingConventionTest {

    static CheckResult result;
    static Check check = new BadNamingCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void badNamesFound() {
        assertTrue(result.createResultStrings().stream().anyMatch(string -> string.contains("$")));
    }

    @Test
    public void badNamesNotFound() {
        assertFalse(result.createResultStrings().stream().anyMatch(string -> string.contains("BigEnemy")));
    }
}

