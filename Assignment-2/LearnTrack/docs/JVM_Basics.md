# JVM Basics

## JDK, JRE and JVM
**write and compile** with the JDK, and the program **runs** on the JVM, using the
libraries that make up the JRE. 

## What is bytecode?

When you run `javac Student.java`, the compiler does **not** produce machine code for your specific
processor. It produces **bytecode**: a compact set of instructions for the JVM, stored in a
`.class` file (`Student.class`).

```text
Student.java  --javac-->  Student.class (bytecode)  --JVM-->  machine code for this computer
```

## "Write once, run anywhere"

Because `javac` produces platform-neutral bytecode rather than a Windows `.exe` or a Linux binary, the
**same `.class` files** can run on any computer that has a JVM. You compile LearnTrack once on
Windows, and those exact files run unchanged on a Mac or a Linux server.

