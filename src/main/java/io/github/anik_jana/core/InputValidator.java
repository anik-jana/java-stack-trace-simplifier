package io.github.anik_jana.core;

import java.util.ArrayList;

/**
 * This class checks whether the input given by the user is valid or not.
 */
public class InputValidator {

    private final ArrayList<String> lines;

    InputValidator(ArrayList<String> lines) {
        this.lines = lines;
    }

    /**
     * Checks whether the given input is a proper and complete java exception.
     *
     * @return {@code true} if the input is a proper java exception, otherwise {@code false}.
     */
    boolean isInputValid() {
        String line;
        int i = 0;
        boolean isHeaderFound = false, isClassDetailsFound = false;

        // Removing blank lines from start of input.
        while (!lines.isEmpty() && lines.getFirst().isBlank()) {
            lines.removeFirst();
        }

        while (i < lines.size()) {
            line = lines.get(i);

            // Checks whether the header of exception is present or not.
            if (line.contains("Exception ") && line.contains("Exception:"))
                isHeaderFound = true;


            // Checks whether the class which caused the error is present or not.
            if (isHeaderFound && !line.contains("at java")
                    && (line.contains("(") && line.contains(":") && line.contains(")"))
                    && (line.indexOf('(') < line.indexOf(':') && line.indexOf(':') < line.indexOf(')')))
                isClassDetailsFound = true;
            i++;
        }

        return isHeaderFound && isClassDetailsFound;
    }
}
