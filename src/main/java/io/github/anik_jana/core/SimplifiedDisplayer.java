package io.github.anik_jana.core;

import io.github.anik_jana.ui.Util;

/**
 * This class prints the details of the current java exception.
 */
public class SimplifiedDisplayer {
    private final StackTraceParser parser;
    private final ErrorExplanationStore explanationStore;

    public SimplifiedDisplayer(StackTraceParser parser, ErrorExplanationStore explanationStore) {
        this.parser = parser;
        this.explanationStore = explanationStore;
    }

    /**
     * Prints all details of the current java exception.
     */
    void printExplanation() {
        ClassDetail exceptionClassDetails = parser.getExceptionClassDetail();
        ClassDetail causedByClassDetails = parser.getCausedByExceptionClassDetail();

        Util.printDashes();
        System.out.println("🔴 Exception: " + parser.getException());
        System.out.println("☕ Reason: " + parser.getReason());
        System.out.println();
        System.out.println("💡 Explanation: " + explanationStore.getExplanation(parser.getException()));
        System.out.println();

        System.out.println("📍 Location:");
        if (!exceptionClassDetails.getPackageName().equals("Unknown"))
            System.out.println("   Package Name: " + exceptionClassDetails.getPackageName());
        System.out.println("   Class Name: " + exceptionClassDetails.getClassName());
        System.out.println("   Method Name: " + exceptionClassDetails.getMethodName());
        System.out.println("   Line no.: " + exceptionClassDetails.getLineNo());
        System.out.println();
        System.out.println();

        if (causedByClassDetails != null) {
            System.out.println("ROOT CAUSE");
            System.out.println("🔴 Exception: " + parser.getCausedByException());
            System.out.println("☕ Reason: " + parser.getCausedByReason());
            System.out.println();
            System.out.println("💡 Explanation: " + explanationStore.getExplanation(parser.getCausedByException()));
            System.out.println();
            
            System.out.println("📍 Location:");
            
            if (!causedByClassDetails.getPackageName().equals("Unknown")) {
                System.out.println("    Package Name: " + causedByClassDetails.getPackageName());
            }

            System.out.println("    Class Name: " + causedByClassDetails.getClassName());
            System.out.println("    Method Name: " + causedByClassDetails.getMethodName());
            System.out.println("    Line No.: " + causedByClassDetails.getLineNo());
        }

        System.out.println();
        Util.printDashes();
        Util.printDashes();
    }
}
