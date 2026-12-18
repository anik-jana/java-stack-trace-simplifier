package io.github.anik_jana.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;



class InputValidatorTest {

    private InputValidator inputValidator;

    @Test
    void isInputValid() {
        ArrayList<String> lines = new ArrayList<>();

        lines.add("Exception at java.lang.ArithmeticException: /by zero");
        lines.add("at java.lang.ArithmeticException");
        lines.add("at io.github.anikdeveloper.Main.input(Main.java:37)");
        lines.add("at io.github.anikdeveloper.Main.main(Main.java:49)");

        inputValidator = new InputValidator(lines);

        assertEquals(inputValidator.isInputValid(), true);
    }

    @Test
    void isInputInvalid_missing_header_line() {
        ArrayList<String> lines = new ArrayList<>();

        // lines.add("Exception at java.lang.ArithmeticException: /by zero");
        lines.add("at java.lang.ArithmeticException");
        lines.add("at io.github.anikdeveloper.Main.input(Main.java:37)");
        lines.add("at io.github.anikdeveloper.Main.main(Main.java:49)");

        inputValidator = new InputValidator(lines);

        assertNotEquals(inputValidator.isInputValid(), true);
    }

    @Test
    void isInputInvalid_missing_class_details() {
        ArrayList<String> lines = new ArrayList<>();

        lines.add("Exception at java.lang.ArithmeticException: /by zero");
        lines.add("at java.lang.ArithmeticException");
        // lines.add("at io.github.anikdeveloper.Main.input(Main.java:37)");
        // lines.add("at io.github.anikdeveloper.Main.main(Main.java:49)");

        inputValidator = new InputValidator(lines);

        assertNotEquals(inputValidator.isInputValid(), true);
    }
}