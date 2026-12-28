package io.github.anik_jana.core;

import io.github.anik_jana.ui.Logo;
import io.github.anik_jana.ui.Util;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    /**
     * Takes java exception from user and prints its details.
     */
    void input() {
        Scanner sc = new Scanner(System.in);
        String line;

        InputValidator inputValidator;

        StackTraceParser stackTraceParser = new StackTraceParser();

        ErrorExplanationStore errorExplanationStore = new ErrorExplanationStore();
        errorExplanationStore.loadFromFile("exceptions.json");

        Util.printDashes();
        System.out.println();

        while (true) {
            ArrayList<String> lines = new ArrayList<>();
            System.out.println("Enter your error (or \"/exit\" or \"/quit\" or \"/bye\" to exit):");
            Util.change2BrightRed();

            line = sc.nextLine();

            Util.change2Normal();

            line = line.trim();

            if (line.equals("/exit") || line.equals("/quit") || line.equals("/bye"))
                break;

            if (line.equals("/clear")) {
                // Moves the cursor to the top-left corner (row 1, col 1)
                // Clears the entire visible screen
                System.out.print("\033[H\033[2J");

                // forces Java to immediately send any text sitting in its output memory buffer
                // to the terminal screen
                // instead of waiting for a newline (\n) or for the buffer to fill up.
                System.out.flush();
                continue;
            }

            while (true) {
                if (line.isBlank()) {
                    break;
                }

                lines.add(line);

                if (!sc.hasNextLine()) {
                    break;
                }

                Util.change2BrightRed();
                line = sc.nextLine();
                Util.change2Normal();
            }

            inputValidator = new InputValidator(lines);

            if (inputValidator.isInputValid()) {
                stackTraceParser.getRawStackTrace(lines);

                SimplifiedDisplayer simplifiedDisplayer = new SimplifiedDisplayer(stackTraceParser, errorExplanationStore);
                simplifiedDisplayer.printExplanation();

                stackTraceParser.clear();
            } else {
                Util.printError("\n⚠️ Please enter a valid error message❗❗❗");
                Util.printDashes();
            }
        }

        Util.change2Normal();

        System.out.println("GoodBye!");

        sc.close();
    }

    public static void main(String[] args) {
        // CLI always outputs UTF-8 regardless of how Maven runs it
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));

        Main main = new Main();
        Logo n = new Logo();
        n.printLogo();
        main.input();
    }
}
