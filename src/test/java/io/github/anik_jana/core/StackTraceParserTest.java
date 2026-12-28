package io.github.anik_jana.core;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class StackTraceParserTest {
    private StackTraceParser stackTraceParser;
    private ArrayList<String> lines = new ArrayList<>();

    @BeforeAll
    void setup() {
        stackTraceParser = new StackTraceParser();

        lines.add("Exception at java.lang.ArithmeticException: /by zero");
        lines.add("at java.lang.ArithmeticException");
        lines.add("at io.github.anikdeveloper.Main.input(Main.java:37)");
        lines.add("at io.github.anikdeveloper.Main.main(Main.java:49)");

        stackTraceParser.getRawStackTrace(lines);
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
        assertEquals("Main", stackTraceParser.getClassName());
    }

    @Test
    void getMethodName() {
        assertEquals("input", stackTraceParser.getMethodName());
    }

    @Test
    void getLineNo() {
        assertEquals("37", stackTraceParser.getLineNo());
    }

    @Test
    void getExceptionNameUnknown() {
        ArrayList<String> localLines = new ArrayList<>();
        StackTraceParser localStackTraceParser = new StackTraceParser();
        localStackTraceParser.getRawStackTrace(localLines);

        assertEquals("Unknown", localStackTraceParser.getException());
    }

    @Test
    void getReasonUnknown() {
        ArrayList<String> localLines = new ArrayList<>();
        StackTraceParser localStackTraceParser = new StackTraceParser();
        localStackTraceParser.getRawStackTrace(localLines);

        assertEquals("Unknown", localStackTraceParser.getReason());
    }

    @Test
    void getClassNameUnknown() {
        ArrayList<String> localLines = new ArrayList<>();
        StackTraceParser localStackTraceParser = new StackTraceParser();
        localStackTraceParser.getRawStackTrace(localLines);

        assertEquals("Unknown", localStackTraceParser.getClassName());
    }

    @Test
    void getMethodNameUnkown() {
        ArrayList<String> localLines = new ArrayList<>();
        StackTraceParser localStackTraceParser = new StackTraceParser();
        localStackTraceParser.getRawStackTrace(localLines);
        assertEquals("Unkown", localStackTraceParser.getMethodName());
    }

    @Test
    void getLineNoUnknown() {
        ArrayList<String> localLines = new ArrayList<>();
        StackTraceParser localStackTraceParser = new StackTraceParser();
        localStackTraceParser.getRawStackTrace(localLines);

        assertEquals("Unknown", localStackTraceParser.getLineNo());
    }
}
