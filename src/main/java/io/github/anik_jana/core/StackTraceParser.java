package io.github.anik_jana.core;

import java.util.ArrayList;

public class StackTraceParser {

    private String exception;
    private String reason;
    private String causedByException;
    private String causedByReason;

    private ClassDetail exceptionClassDetail;
    private ClassDetail causedByClassDetail;

    /**
     * Returns the current exception.
     *
     * @return the current exception.
     */
    public String getException() {
        return (exception != null) ? exception : "Unknown";
    }

    /**
     * Returns the reason for the current exception.
     *
     * @return the reason of the current exception.
     */
    public String getReason() {
        return (reason != null) ? reason : "Unknown";
    }

    /**
     * Returns the exception for which the current exception occured.
     *
     * @return the exception for which the current exception occured.
     */
    public String getCausedByException() {
        return (causedByException != null) ? causedByException : "Unknown";
    }

    /**
     * Returns the reason for which the current exception occured.
     *
     * @return the reason for which the current exception occured.
     */
    public String getCausedByReason() {
        return (causedByReason != null) ? causedByReason : "Unknown";
    }

    /**
     * Parses the raw java exception statements.
     *
     * @param lines All the lines of user given java exception.
     */
    void getRawStackTrace(ArrayList<String> lines) {
        boolean isExceptionFound = false, isCausedByExceptionFound = false, isCausedByFound = false;
        String line;

        // Refreash
        exceptionClassDetail = null;
        causedByClassDetail = null;

        ClassDetailExtractor classDetailExtractor = new ClassDetailExtractor();

        int i;
        for (i = 0; i < lines.size(); i++)
        {
            line = lines.get(i);

            if (line.contains("Exception at") || line.contains("Exception in")) {
                exception = line.substring(line.lastIndexOf('.') + 1, line.indexOf(':', line.lastIndexOf('.')));
                reason = line.substring(line.lastIndexOf(':') + 2);
            }
            else if (!isExceptionFound && !line.contains("at java")) {
                isExceptionFound = true;

                exceptionClassDetail = classDetailExtractor.extractDetails(line);
            }
            else if (line.contains("Caused by:")) {
                causedByException = line.substring(line.indexOf(':') + 2, line.indexOf(':', line.indexOf(':') + 1));
                causedByException = causedByException.substring(causedByException.lastIndexOf('.') + 1);

                causedByReason = line.substring(line.indexOf(causedByException) + 3);
                causedByReason = causedByReason.substring(causedByReason.indexOf(':') + 1);
                isCausedByFound = true;
            }
            else if (isCausedByFound && !isCausedByExceptionFound && !line.contains("at java")) {
                causedByClassDetail = classDetailExtractor.extractDetails(line);
                isCausedByExceptionFound = true;
                break;
            }
            else if (isExceptionFound || isCausedByExceptionFound || line.contains("at java")) {
                continue;
            }
        }
    }

    public ClassDetail getExceptionClassDetail() {
        return exceptionClassDetail;
    }

    public ClassDetail getCausedByExceptionClassDetail() {
        return causedByClassDetail;
    }

    /**
     * Clears data for new java exceptions.
     */
    void clear() {
        exception = null;
        reason = null;

        causedByException = null;
        causedByReason = null;
    }
}
