package io.github.anik_jana.core;

import io.github.anik_jana.ui.Util;

/**
 * This class prints the details of the current java exception.
 */
public class TraceSimplifier {
    private final StackTraceParser parser;
    private final ErrorExplanationStore explanationStore;

    public TraceSimplifier(StackTraceParser parser, ErrorExplanationStore explanationStore) {
        this.parser = parser;
        this.explanationStore = explanationStore;
    }

    /**
     * Prints all details of the current java exception.
     */
    void printExplanation() {
        System.out.println("Exception: " + parser.getException());
        System.out.println("Reason: " + parser.getReason());
        System.out.println("Explanation: " + explanationStore.getExplanation(parser.getException()));
        System.out.println("Class Name: " + parser.getClassName());
        System.out.println("Line no.: " + parser.getLineNo());
        System.out.println();
        Util.printDashes();
    }
}
