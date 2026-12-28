package io.github.anik_jana.core;

public class ClassDetailExtractor {

    private String packageName;
    private String className;
    private String methodName;
    private String lineNo;

    /**
     * Extracts the package name, class name, method name, line no.
     *
     * @param line raw line containing the details.
     * @return a {@link ClassDetail} object.
     */
    public ClassDetail extractDetails(String line) {

        methodName = line.substring(line.indexOf('.') + 1, line.lastIndexOf('('));
        methodName = methodName.substring(methodName.lastIndexOf('.') + 1);

        className = line.substring(line.lastIndexOf('(') + 1, line.lastIndexOf('.'));

        if (line.indexOf("at ") + 3 != line.indexOf(className))
            packageName = line.substring(line.indexOf("at ") + 3, line.indexOf(className) - 1);

        lineNo = line.substring(line.lastIndexOf(':') + 1, line.lastIndexOf(')'));

        return new ClassDetail(packageName, className, methodName, lineNo);
    }
}
