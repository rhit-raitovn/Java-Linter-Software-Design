package domain;

import domain.checks.Check;
import domain.checks.UnusedMethodsCheck;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UnusedMethodsTests {
    static CheckResult result;
    static Check check = new UnusedMethodsCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void unusedMethodFound() {
        boolean found = false;
        for(String s : result.createResultStrings()) {
            if(s.contains("validAttack")) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    public void unusedMethodNotFound() {
        boolean found = false;
        for(String s : result.createResultStrings()) {
            if(s.contains("otherDraw")) {
                found = true;
                break;
            }
        }
        assertFalse(found);
    }
}
