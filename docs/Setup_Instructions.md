# Setup Instructions

## JDK used
This project is compatible with JDK 8 or later. Record the exact JDK version installed on your machine by running:

```bash
java -version
javac -version
```

## Compile and run
From the project root:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.ui.Main
```

## Hello World verification
Create `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile and run:

```bash
javac HelloWorld.java
java HelloWorld
```

Expected output:

```text
Hello, World!
```

Add a screenshot of your own successful run here if screenshots are required.
