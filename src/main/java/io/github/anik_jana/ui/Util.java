package io.github.anik_jana.ui;

public class Util {

    static final String BLUE = "\u001B[34m";
    static final String RED = "\u001b[31m";
    static final String WHITE = "\u001B[0m";

    /**
     * Prints dashes.
     */
    public static void printDashes() {
        System.out.println("--------------------------------------------------------------------------------");
    }

    /**
     * Changes terminal text color from white to blue.
     */
    public static void change2Blue() {
        System.out.print(BLUE);
    }

    public static void change2Normal() {
        System.out.print(WHITE);
    }

    public static void printError(String error) {
        System.out.println(RED + error + WHITE);
    }
}
