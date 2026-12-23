package io.github.anik_jana.core;

import java.util.ArrayList;

public class StackTraceParser {

    private String exception;
    private String clazz;
    private String lineNo;
    private String reason;

    /**
     * Returns the current exception.
     *
     * @return the current exception.
     */
    public String getException() {
        return (exception != null) ? exception : "Unknown";
    }

    /**
     * Returns the current class name in which the exception occurred.
     *
     * @return the current class name in which the exception occurred.
     */
    public String getClassName() {
        return (clazz != null) ? clazz : "Unknown";
    }

    /**
     * Returns the current line no where the exception actually occurred.
     *
     * @return the current lineno where the exception actually occurred.
     */
    public String getLineNo() {
        return (lineNo != null) ? lineNo : "Unknown";
    }

    /**
     * Returns the reason for the current exception.
     *
     * @return the reason for the current exception.
     */
    public String getReason() {
        return (reason != null) ? reason : "Unknown";
    }

    /**
     * Parses the raw java exception statements.
     *
     * @param lines All the lines of user given java exception.
     */
    void getRawStackTrace(ArrayList<String> lines) {
        String line;
        int i;
        for (i = 0; i < lines.size(); i++)
        {
            line = lines.get(i);

            if (line.contains("Exception at") || line.contains("Exception in")) {
                exception = line.substring(line.lastIndexOf('.') + 1, line.indexOf(':', line.lastIndexOf('.')));
                reason = line.substring(line.lastIndexOf(':') + 2);
            }
            else if (!line.contains("at java")) {
                clazz = line.substring(line.lastIndexOf('(') + 1, line.lastIndexOf(':'));
                lineNo= line.substring(line.lastIndexOf(':') + 1, line.lastIndexOf(')'));
                break;
            }
        }
    }

    /**
     * Clears data for new java exceptions.
     */
    void clear() {
        exception = null;
        clazz = null;
        lineNo = null;
        reason = null;
    }
}
