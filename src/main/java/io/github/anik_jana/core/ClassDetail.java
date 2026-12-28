package io.github.anik_jana.core;

public class ClassDetail {
    private String packageName;
    private String className;
    private String methodName;
    private String lineNo;

    public ClassDetail(String packageName, String className, String methodName, String lineNo) {
        this.packageName = packageName;
        this.className = className;
        this.methodName = methodName;
        this.lineNo = lineNo;
    }

    /**
     * Returns the current package name in which the exception occured.
     *
     * @return the current package name in which the exception occured.
     */
    public String getPackageName() {
        return (packageName != null) ? packageName : "Unknown";
    }

    /**
     * Returns the current method name in which the exception occured.
     *
     * @return the current method name in which the exception occured.
     */
    public String getMethodName() {
        return (methodName != null) ? methodName : "Unknown";
    }

    /**
     * Returns the current class name in which the exception occurred.
     *
     * @return the current class name in which the exception occurred.
     */
    public String getClassName() {
        return (className != null) ? className : "Unknown";
    }

    /**
     * Returns the current line no where the exception actually occurred.
     *
     * @return the current lineno where the exception actually occurred.
     */
    public String getLineNo() {
        return (lineNo != null) ? lineNo : "Unknown";
    }
}
