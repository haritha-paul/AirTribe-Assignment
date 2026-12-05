# Setup Instructions

## JDK version used

```text
> java -version
java version "21.0.5" 2024-10-15 LTS
Java(TM) SE Runtime Environment (build 21.0.5+9-LTS-239)
Java HotSpot(TM) 64-Bit Server VM (build 21.0.5+9-LTS-239, mixed mode, sharing)

> javac -version
javac 21.0.5
```

- **JDK:** Oracle JDK 21.0.5 (an LTS, or Long-Term Support, release)



## Hello World program

`HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile and run it from a terminal in the same folder:

```text
> javac HelloWorld.java
> dir /b
HelloWorld.class
HelloWorld.java

> java HelloWorld
Hello, World!
```

### What happened

1. **`javac HelloWorld.java`** runs the Java compiler, which ships with the JDK. It checks the code for
   errors and translates it into **bytecode**, saved as `HelloWorld.class`. Bytecode is not tied to
   Windows or any other operating system.
2. **`java HelloWorld`** starts the **JVM** (Java Virtual Machine). The JVM loads `HelloWorld.class`,
   finds the `public static void main(String[] args)` method and runs it, which prints `Hello, World!`.
   You pass the *class name* (`HelloWorld`), not the file name (`HelloWorld.class`).

The class name must match the file name (`HelloWorld` → `HelloWorld.java`) because the class is `public`.

