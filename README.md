
# java-stack-trace-simplifier

• A lightweight Java utility that cleans, filters, and formats verbose Java stack traces—and pairs common exceptions with plain-English explanations—for faster debugging.



## Features

- **Noise Filtering:** Strips out repetitive framework and JVM internal stack frames to surface your application code first.
- **Plain-English Explanations:** Matches exception types against `errors.json` via `ErrorExplanationStore` to explain *why* the error happened and how to fix it.
- **Input Validation:** Safeguards against empty, malformed, or non-stack-trace inputs (`InputValidator`).
- **Structured Logging:** Built-in logging support configured via `logback.xml`.
- **Unit Tested:** Includes automated JUnit test coverage for input validation and error lookup logic.

## Usage/Examples

### Interactive CLI Commands
Once running, paste any multi-line Java stack trace and press **Enter** on a blank line to analyze it:

| Command | Action |
| :--- | :--- |
| `Enter` + `<Paste Stack Trace>` + `Enter` (x2) | Parses the trace, filters noise, and prints the explanation |
| `/clear` | Clears the terminal screen |
| `/exit`, `/quit`, or `/bye` | Exits the application |

### Example Input & Explanation

**Input:**
```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at io.github.anik_jana.core.Main.input(Main.java:37)
	at io.github.anik_jana.core.Main.main(Main.java:49)
```

**Matched Explanation (from `errors.json`):**
> **ArrayIndexOutOfBoundsException:** You accessed an array index outside its valid range.  
> **ClassCastException:** You attempted to cast an object to a subclass of which it is not an instance.  
> **IllegalArgumentException:** You passed an inappropriate or invalid argument to a method.


## Run Locally

Clone the project

```bash
  git clone https://github.com/anik-jana/java-stack-trace-simplifier.git
```

Go to the project directory

```bash
  cd java-stack-trace-simplifier
```

Build the project with Maven

```bash
  mvn clean compile
```

Run the interactive CLI

```bash
  mvn exec:java -Dexec.mainClass="io.github.anik_jana.core.Main"
```


## Running Tests

To run the JUnit 5 test suite (`ErrorExplanationStoreTest` and `InputValidatorTest`), run:

```bash
  mvn test
```

## Customizing Error Explanations

All exception descriptions are stored in `errors.json` at the project root. You can add new Java exceptions or customize existing messages without recompiling the code:

```json
{
  "ArrayIndexOutOfBoundsException": "You accessed an array index outside its valid range.",
  "ClassCastException": "You attempted to cast an object to a subclass of which it is not an instance.",
  "IllegalArgumentException": "You passed an inappropriate or invalid argument to a method."
}
```

## Contributing

Contributions are welcome! Whether you want to add new exception explanations to `errors.json`, improve stack trace parsing, or fix bugs, feel free to contribute:

1. **Fork the repository** on GitHub.
2. **Create a new branch** for your feature or fix:
   ```bash
   git checkout -b feat/add-more-exceptions
   ```
3. **Make your changes** and ensure all tests pass (`mvn test`).
4. **Commit your changes** with a clear message:
   ```bash
   git commit -m "feat: add explanations for IOException and SQLException"
   ```
5. **Push to your branch** and open a **Pull Request**.

If you spot a bug or want to suggest a new feature, please open an [Issue](https://github.com).


## License

Distributed under the [MIT License](LICENSE). See `LICENSE` for more information.

## Authors

- [@anik-jana](https://github.com)
