package domain;


import domain.checks.Check;
import domain.checks.DecoratorPatternCheck;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class DecoratorPatternTests {

    static CheckResult result;
    static Check check = new DecoratorPatternCheck();

    @BeforeAll
    static void setup() {
        List<String> classNames = new ArrayList<>();
        Linter linter = new Linter(classNames);

        linter.configure(new String[]{"inputs"});

        linter.registerCheck("check", check);

        result = linter.runCheck("check");
    }

    @Test
    public void decoratorPatternFound() {
        boolean found = false;
        for(String s : result.createResultStrings()) {
            if(s.contains("Ability")) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    public void decoratorPatternNotFound() {
        boolean found = false;
        for(String s : result.createResultStrings()) {
            if(s.contains("Attack")) {
                found = true;
                break;
            }
        }
        assertFalse(found);
    }
}

