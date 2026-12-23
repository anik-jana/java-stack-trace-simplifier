Contributing

Thanks for your interest in contributing! Whether you are fixing a bug, improving documentation, or suggesting a new feature, your help is appreciated.

Prerequisites

• Java: JDK 21 or higher (or your project's target JDK version)
• Maven: Apache Maven 3.9+ (or ./mvnw if using the Maven Wrapper)
• Git: For version control and pull requests

How to Contribute

1. Fork the repository on GitHub and clone your fork locally:
```bash
git clone https://github.com/anik-jana/java-stack-trace-simplifier.git
cd java-stack-trace-simplifier
```
Use code with caution.
3. Create a branch from main for your change:bash
git checkout -b fix/short-description
Use code with caution.
Use fix/... for bug fixes, feat/... for new features, and docs/... for documentation updates.
4. Make your changes and keep them focused on a single issue or feature.
5. Build and run tests locally to verify everything passes:bash
mvn clean test
Use code with caution.
6. Commit your changes with a clear, present-tense message (for example, Handle empty stack trace input):bash
git add .
git commit -m "Describe your change here"
Use code with caution.
7. Push your branch to your fork and open a Pull Request against main:bash
git push origin fix/short-description
Use code with caution.

Reporting Bugs

Before opening a new issue, please search existing issues to avoid duplicates. When filing a bug report, include:
• Summary: What happened versus what you expected to happen
• Environment: Your OS, Java version (java -version), and Maven version (mvn -version)
• Reproduction: The command you ran and a minimal sample input or stack trace (with any private paths or data removed)

Suggesting Features

Open an issue with the enhancement label and describe:
• The problem or use case you are trying to solve
• An example of how the CLI flag, output, or behavior should work

Pull Request Checklist

• [ ] Code compiles cleanly and mvn test passes without errors
• [ ] New unit tests are included for new functionality or bug fixes
• [ ] Changes are focused and do not include unrelated formatting or build artifacts (target/)
• [ ] README.md or CLI help text is updated if usage or flags changed

Code of Conduct

This project follows our Code of Conduct. By participating, you are expected to uphold these standards.
