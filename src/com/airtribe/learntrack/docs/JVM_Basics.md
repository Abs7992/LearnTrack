# JVM Basics

## What is JDK?

**JDK (Java Development Kit)** is the complete software development kit needed to develop Java applications.

It includes:
- Java compiler (`javac`)
- Java Runtime Environment (JRE)
- Development tools (debugger, documentation generator)

## What is JRE?

**JRE (Java Runtime Environment)** is the environment needed to **run** Java applications.

It includes:
- Java Virtual Machine (JVM)
- Core libraries
- Supporting files

**Note:** JRE does NOT include development tools like the compiler.

## What is JVM?

**JVM (Java Virtual Machine)** is the engine that executes Java bytecode.

Key functions:
- Loads bytecode (.class files)
- Verifies bytecode is valid
- Executes bytecode
- Manages memory

**Important:** JVM is platform-specific (Windows JVM is different from Linux JVM), but it executes the same platform-independent bytecode.

## What is Bytecode?

Bytecode is the intermediate representation of Java code after compilation.

Process:
```
Source Code (.java) → [Compiler] → Bytecode (.class) → [JVM] → Machine Code
```

Example:
- You write: `Student.java`
- Compiler creates: `Student.class` (bytecode)
- JVM executes: Platform-specific machine code

Bytecode is **platform-independent** - the same `.class` file runs on any platform with a JVM.

## Write Once, Run Anywhere

Java's core philosophy: compile your code once, run it anywhere.

**How it works:**

You write Java code once and compile it to bytecode. This bytecode can then run on any platform (Windows, Linux, macOS) that has a JVM installed, without needing to recompile.

**Example:**
1. Write `LearnTrack.java` on Windows
2. Compile to `LearnTrack.class` (bytecode)
3. This same `.class` file runs on:
    - Windows (with Windows JVM)
    - Linux (with Linux JVM)
    - macOS (with macOS JVM)

No recompilation needed! The JVM on each platform translates the bytecode to that platform's machine code.

This makes Java applications portable across different operating systems.