package io.github.anik_jana.core;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class StackTraceParserTest {
    private StackTraceParser stackTraceParser;
    private ClassDetail classDetails;
    private ArrayList<String> lines = new ArrayList<>();

    @BeforeAll
    void setup() {
        stackTraceParser = new StackTraceParser();

        lines.add("Exception at java.lang.ArithmeticException: /by zero");
        lines.add("at java.lang.ArithmeticException");
        lines.add("at io.github.anikdeveloper.Main.input(Main.java:37)");
        lines.add("at io.github.anikdeveloper.Main.main(Main.java:49)");

        stackTraceParser.getRawStackTrace(lines);

        classDetails = stackTraceParser.getExceptionClassDetail();
    }

    @Test
    void getExceptionName() {
        assertEquals("ArithmeticException", stackTraceParser.getException());
    }

    @Test
    void getReason() {
        assertEquals("/by zero", stackTraceParser.getReason());
    }

    @Test
    void getClassName() {
        assertEquals("Main", classDetails.getClassName());
    }

    @Test
    void getMethodName() {
        assertEquals("input", classDetails.getMethodName());
    }

    @Test
    void getLineNo() {
        assertEquals("37", classDetails.getLineNo());
    }
}
