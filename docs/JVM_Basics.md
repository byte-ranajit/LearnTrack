# JVM Basics

## JDK
The Java Development Kit (JDK) is the toolkit developers install to write, compile, and run Java programs. It includes tools such as the Java compiler (`javac`) and the runtime components needed to run Java applications.

## JRE
The Java Runtime Environment (JRE) provides the libraries and runtime components required to run Java applications. Modern JDK distributions include the runtime needed for development and execution.

## JVM
The Java Virtual Machine (JVM) runs Java bytecode. It manages program execution and provides services such as memory management and garbage collection.

## Bytecode
When Java source code is compiled with `javac`, the compiler produces `.class` files containing bytecode. Bytecode is an intermediate instruction format understood by the JVM rather than being tied directly to one computer processor.

## Write once, run anywhere
A Java program can be compiled into bytecode once and then run on any platform that has a compatible JVM. This is the idea behind “write once, run anywhere.” The same `.class` files can therefore run on different operating systems without recompiling the source code for each one, assuming the required Java version and libraries are available.
