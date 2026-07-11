# 1.1 Introduction to Java

## What is Java?

Java is a high-level, object-oriented programming language created by James Gosling at Sun Microsystems in 1995.

Java is designed with the principle:

> Write Once, Run Anywhere (WORA)

It means Java programs can run on different operating systems without rewriting the code.

Example:

A Java program created on Windows can run on:

- Windows
- Linux
- MacOS

because Java runs on the JVM.


---

# Features of Java


## 1. Simple

Java syntax is easy to understand and similar to C/C++.

Java removed complicated concepts like:

- Pointers
- Manual memory management


Example:

```java
System.out.println("Hello Java");
```

This single line prints output to the screen.


---

## 2. Object-Oriented Programming

Java follows Object-Oriented Programming concepts.

Everything in Java is based around classes and objects.

Main OOP concepts:

- Class
- Object
- Inheritance
- Polymorphism
- Encapsulation
- Abstraction


Example:

```java
class Student {

    String name;

    void study(){
        System.out.println(name + " is studying");
    }
}
```

Here:

Student → Class

name → Data

study() → Behaviour


---

## 3. Platform Independent

Java code does not directly convert into machine code.

Java Source Code

```
Program.java
```

is compiled into:

```
Program.class
```

which contains:

```
Bytecode
```

Bytecode runs using JVM.

Flow:

```
.java file

     ↓

Compiler (javac)

     ↓

Bytecode (.class)

     ↓

JVM

     ↓

Machine Code
```


---

# Java Editions


## 1. Java SE (Standard Edition)

Used for:

- Core Java applications
- Desktop applications


Includes:

- OOP
- Collections
- File Handling
- Threads


Example:

Calculator application


---

## 2. Java EE (Enterprise Edition)

Used for enterprise backend development.

Examples:

- Web Applications
- REST APIs
- Large business software


Technologies:

- Servlets
- JSP
- Spring Boot


Example:

Banking backend system


---

## 3. Java ME (Micro Edition)

Used for small devices.

Examples:

- Embedded systems
- IoT devices


---


# JVM, JRE, JDK


## JVM (Java Virtual Machine)

JVM executes Java bytecode.

Responsibilities:

- Runs Java programs
- Converts bytecode to machine code
- Manages memory


JVM makes Java platform independent.


---

## JRE (Java Runtime Environment)

JRE provides the environment to run Java applications.

Contains:

```
JRE
 |
 ├── JVM
 |
 └── Libraries
```


If you only want to run Java programs:

Install JRE.


---

## JDK (Java Development Kit)

JDK is used by developers to create Java applications.


Contains:

```
JDK

 |
 ├── JRE
 |
 ├── Compiler (javac)
 |
 └── Development Tools
```


To write Java code:

Install JDK.


Relationship:

```
JDK
 |
 └── JRE
      |
      └── JVM
```


---

# Java Compilation Process


Step 1:

Create Java file

```
HelloWorld.java
```


Step 2:

Compile

```bash
javac HelloWorld.java
```


Output:

```
HelloWorld.class
```


Step 3:

Execute

```bash
java HelloWorld
```


Output:

```
Hello Java
```


---

# Summary

| Concept | Meaning |
|-|-|
| Java | Programming Language |
| JVM | Runs bytecode |
| JRE | Environment to run Java |
| JDK | Tools to develop Java apps |
| javac | Java compiler |
| Bytecode | Intermediate Java code |


---

# Interview Questions

1. What is Java?
2. Why is Java platform independent?
3. Difference between JDK, JRE and JVM?
4. What is bytecode?
5. Explain Java execution process.