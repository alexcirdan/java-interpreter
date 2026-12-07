# Java Interpreter

An interpreter for a small, typed, imperative programming language, written in Java as a university course project (Babeș-Bolyai University, 2026).

## Features

- **12 statement types:** variable declaration, assignment, compound statements, `if`, `while`, `print`, no-op, file operations (`openRFile`, `readFile`, `closeRFile`) and heap operations (allocation and writing)
- **Expressions:** arithmetic, relational, logical, variables, constants and heap reads
- **Types and values:** `int`, `bool`, `string` and reference types
- **Program state:** execution stack, symbol table, output list, file table and heap, each built on its own generic ADT (`MyStack`, `MyDictionary`, `MyList`, `MyHeap`)
- **Garbage collector** that removes heap entries no longer reachable from the symbol table
- **Execution log:** every step of a program's state is written to a log file
- **Text menu** for choosing and running example programs
- **Custom exception hierarchy** for expression, statement, ADT and repository errors

## Structure

The project follows the Model–View–Controller pattern:

```
src/main/java/interpreter/
├── model/        program state, statements, expressions, types, values, ADTs
├── repository/   stores the program states and writes the execution log
├── controller/   runs programs step by step, garbage collector
├── view/         text menu and example programs
└── exceptions/   custom exceptions
```

## Running

```bash
./gradlew run     # start the text menu
./gradlew test    # run the test suite
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

## Tests

125 JUnit tests in 28 test classes cover the ADTs, expressions, statements, types, the controller and the garbage collector.

## Planned

- Graphical user interface
