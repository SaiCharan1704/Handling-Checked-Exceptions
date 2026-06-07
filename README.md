# Handling Checked Exceptions in Java

This project demonstrates proper control flow and resource management when working with Java's **Checked Exceptions** (specifically `FileNotFoundException` and `IOException`).

## ⚠️ Exception Handling Architectural Strategy

* **Specific Catch Blocks First:** `FileNotFoundException` extends `IOException`. Java requires specific exception handlers to sit higher up in the execution order than general catches. Placing `IOException` first would consume all occurrences, triggering compile-time errors for unreachable code.
* **Try-With-Resources:** Instead of using old `try-catch-finally` templates with manual close logic, this project uses the `AutoCloseable` structure to guarantee the system safely drops OS-level data stream hooks cleanly under any exit environment.
