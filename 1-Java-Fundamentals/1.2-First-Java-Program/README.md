# 1.2 First Java Program

# Introduction

Every programmer begins with a simple program called **Hello World**.

Although it prints only one line, it teaches many important concepts about Java:

- Program structure
- Class creation
- Main method
- Compilation
- Execution
- JVM execution process

This topic builds the foundation for every Java application.

---

# Why Do We Need a First Program?

Before learning variables, loops, or objects, we need to understand how Java executes code.

Unlike scripting languages, Java programs go through multiple stages before execution.

```
Java Source Code
        ↓
Compiler (javac)
        ↓
Bytecode (.class)
        ↓
JVM
        ↓
Machine Code
        ↓
Output
```

Understanding this process makes debugging much easier later.

---

# Creating Your First Program

```java
public class HelloWorld {

    public static void main(String[] args) {

        System.out.println("Hello, World!");

    }

}
```

Output

```
Hello, World!
```

---

# Breaking Down the Program

Let's understand every single word.

---

## public

Means everyone can access this class or method.

Without public, Java may restrict access.

---

## class

A class is a blueprint.

Everything in Java exists inside a class.

Example:

```
Car
Student
Employee
Book
```

Each of these can become a Java class.

---

## HelloWorld

This is the class name.

Rules:

- Begins with a letter
- Cannot contain spaces
- Cannot start with numbers
- Uses PascalCase

Example:

```
Student
BankAccount
LibraryManagement
```

---

## {

Curly braces define a block of code.

Everything inside belongs to the class.

---

## public static void main(String[] args)

This is the most important line.

It is called the **entry point** of every Java application.

Execution always starts here.

---

## Understanding main()

```
public
```

Accessible from anywhere.

---

```
static
```

Allows JVM to call the method without creating an object.

---

```
void
```

Returns nothing.

---

```
main
```

Special method recognized by JVM.

---

```
String[] args
```

Stores command-line arguments.

Example

```
java HelloWorld John
```

Then

```
args[0]
```

contains

```
John
```

---

# Why Does Java Need main()?

Imagine the JVM opening your class.

It asks:

> "Where should I begin?"

It searches for

```java
public static void main(String[] args)
```

If not found,

the JVM cannot start the program.

---

# System.out.println()

This prints data on the console.

Let's divide it.

```
System
```

Built-in Java class.

↓

```
out
```

Standard output stream.

↓

```
println()
```

Prints data and moves to next line.

---

# JVM Execution Flow

Step 1

Write code

```
HelloWorld.java
```

↓

Step 2

Compile

```
javac HelloWorld.java
```

↓

Produces

```
HelloWorld.class
```

↓

Step 3

Run

```
java HelloWorld
```

↓

JVM loads bytecode

↓

Verifies bytecode

↓

Converts into machine code

↓

CPU executes instructions

↓

Output appears.

---

# What Happens Inside Memory?

When JVM starts,

it creates:

- Method Area
- Heap Memory
- Stack Memory

The main() method is pushed onto the Stack.

Execution begins there.

```
Stack

----------------
main()
----------------
```

After execution,

the stack frame is removed.

Program ends.

---

# Compilation vs Execution

Compilation

```
javac HelloWorld.java
```

Checks

- Syntax
- Errors
- Generates bytecode

Execution

```
java HelloWorld
```

Runs bytecode using JVM.

---

# print() vs println()

print()

```java
System.out.print("Hello");
System.out.print("World");
```

Output

```
HelloWorld
```

---

println()

```java
System.out.println("Hello");
System.out.println("World");
```

Output

```
Hello
World
```

---

# Escape Sequences

| Escape | Meaning |
|----------|----------|
| \n | New Line |
| \t | Tab |
| \" | Double Quote |
| \' | Single Quote |
| \\ | Backslash |

Example

```java
System.out.println("Java\nProgramming");
```

Output

```
Java
Programming
```

---

# Comments

Single Line

```java
// comment
```

Multi-line

```java
/*
multiple
lines
*/
```

Documentation

```java
/**
 * Documentation
 */
```

Comments improve readability but are ignored by the compiler.

---

# Common Beginner Mistakes

## Forgetting semicolon

Wrong

```java
System.out.println("Hello")
```

Correct

```java
System.out.println("Hello");
```

---

## File name and class name differ

Wrong

```
Student.java

public class Hello
```

Correct

```
Hello.java

public class Hello
```

---

## Wrong main method

Wrong

```java
public void main()
```

Correct

```java
public static void main(String[] args)
```

---

# Best Practices

✔ Use meaningful class names

✔ One public class per file

✔ Proper indentation

✔ Write comments only when necessary

✔ Use PascalCase for class names

✔ Keep code clean

---

# Interview Questions

## Why is main() static?

Because JVM calls it without creating an object.

---

## Why does Java require main()?

It is the entry point where JVM begins execution.

---

## Difference between compilation and execution?

Compilation creates bytecode.

Execution runs bytecode using JVM.

---

## Difference between print() and println()?

print() stays on same line.

println() moves to next line.

---

## What happens when we execute a Java program?

Source Code

↓

Compiler

↓

Bytecode

↓

JVM

↓

Machine Code

↓

Output

---

# Summary

After completing this topic, you should understand:

- Java program structure
- main() method
- Class declaration
- JVM execution
- Compilation
- Execution
- print() vs println()
- Escape sequences
- Comments