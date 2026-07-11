# 2.1 Conditional Statements

## Introduction

Welcome to the **Conditional Statements** chapter of the **Java-Mastery** course.

So far, you've learned how to write Java programs, declare variables, perform calculations using operators, and display output. However, every program you've written has followed the same execution path—from the first statement to the last—without making any decisions.

In real-world applications, programs rarely execute the same instructions every time. Instead, they make decisions based on user input, data, or changing conditions.

For example:

* Should a user be allowed to log in?
* Is a student eligible to pass an exam?
* Does a customer qualify for a discount?
* Should an ATM dispense cash?
* Which menu option did the user select?

These decisions are made using **Conditional Statements**.

This chapter introduces Java's decision-making statements, which allow programs to execute different blocks of code depending on whether a condition is true or false.

---

# Learning Objectives

After completing this chapter, you will be able to:

* Understand why decision-making is necessary in programming.
* Write programs using `if`, `if-else`, `else-if`, and nested `if`.
* Use `switch` statements and modern switch expressions.
* Simplify simple conditions using the ternary operator.
* Choose the most appropriate conditional statement for different scenarios.
* Understand how the JVM executes conditional statements.
* Trace program execution using dry runs and flowcharts.
* Build real-world decision-making applications.

---

# Why Do We Need Conditional Statements?

Imagine a traffic signal.

When the light is:

* Green → Vehicles move.
* Yellow → Vehicles slow down.
* Red → Vehicles stop.

The traffic signal makes a decision depending on its current state.

Similarly, software must make decisions based on conditions.

Without conditional statements, every Java program would execute every statement in sequence, regardless of whether it made sense.

For example:

* An ATM would dispense cash even with an incorrect PIN.
* Every student would pass an examination.
* Every customer would receive a discount.
* Every login attempt would succeed.

Clearly, programs need a way to make intelligent decisions.

---

# Real-World Analogy

Imagine a teacher checking exam marks.

```
If marks >= 35
    Student Passes
Else
    Student Fails
```

The teacher first checks a condition.

Only after evaluating that condition is the decision made.

Java programs behave in exactly the same way.

---

# What is a Conditional Statement?

A **Conditional Statement** is a control flow statement that allows a program to decide which block of code should execute based on a Boolean condition.

A condition always evaluates to one of two values:

```
true
false
```

If the condition is true, one block executes.

If the condition is false, another block may execute—or the program simply continues with the next statement.

---

# How Decision Making Works

```
        Start
          |
          v
   Evaluate Condition
          |
     +----+----+
     |         |
   True      False
     |         |
 Execute A  Execute B
     |         |
     +----+----+
          |
          v
         End
```

Every conditional statement follows this basic decision-making process.

---

# Boolean Expressions

Conditional statements rely on **Boolean expressions**.

A Boolean expression always evaluates to either:

```
true
```

or

```
false
```

Examples:

```java
age >= 18
marks >= 35
salary > 50000
number % 2 == 0
username.equals("admin")
```

Each expression produces a Boolean result, which determines the program's execution path.

---

# Types of Conditional Statements in Java

Java provides several ways to make decisions.

## 1. `if` Statement

Executes a block of code only when the condition is true.

Best for single-condition checks.

---

## 2. `if-else` Statement

Executes one block if the condition is true and another if it is false.

Useful when there are exactly two possible outcomes.

---

## 3. `if-else-if` Ladder

Checks multiple conditions one after another.

The first matching condition executes.

Commonly used for grading systems, tax calculations, and age categories.

---

## 4. Nested `if`

Places one `if` statement inside another.

Useful when a decision depends on another decision.

Example:

* User exists
* Password is correct
* OTP is verified

---

## 5. `switch` Statement

Used when one variable can have multiple fixed values.

Instead of writing many `if-else` statements, a `switch` makes the code cleaner and easier to read.

---

## 6. Switch Expression (Java 14+)

A modern version of the traditional `switch` statement.

It is more concise, expressive, and less error-prone.

---

## 7. Ternary Operator (`?:`)

A shorthand replacement for simple `if-else` statements.

Example:

```java
String result = marks >= 35 ? "Pass" : "Fail";
```

Use it only for simple expressions to keep code readable.

---

# Comparison of Conditional Statements

| Statement         | Purpose                                  | Best Used For            |
| ----------------- | ---------------------------------------- | ------------------------ |
| `if`              | Execute code when a condition is true    | Single condition         |
| `if-else`         | Choose between two paths                 | Two possible outcomes    |
| `else-if` Ladder  | Check multiple conditions                | Multiple choices         |
| Nested `if`       | Decision inside another decision         | Complex validations      |
| `switch`          | Compare one value against many constants | Menus, options, commands |
| Switch Expression | Modern, concise switch                   | Java 14+ applications    |
| Ternary Operator  | Short conditional expression             | Simple assignments       |

---

# How the JVM Executes Conditional Statements

The JVM executes Java programs one statement at a time.

When it reaches a conditional statement:

1. It evaluates the condition.
2. The result becomes either `true` or `false`.
3. Based on the result, it jumps to the appropriate block of code.
4. After executing that block, control continues with the next statement after the conditional structure.

This selective execution makes programs dynamic and responsive to different inputs.

---

# Stack Memory During Conditional Execution

Conditional statements do **not** create new objects or allocate special memory.

They simply control which instructions are executed.

Example:

```java
int age = 20;

if (age >= 18) {
    System.out.println("Eligible");
}
```

### Stack Memory

```
+--------------------+
| main()             |
|--------------------|
| age = 20           |
+--------------------+
```

The variable `age` is stored in the method's stack frame.

The `if` statement evaluates the condition using this existing value. No additional memory is created for the `if` statement itself.

---

# Program Flow Example

```
Start
  |
Read age
  |
age >= 18 ?
  |
+------+------+
|             |
Yes           No
|             |
Eligible   Not Eligible
      \     /
       \   /
        End
```

---

# Common Beginner Mistakes

* Using `=` instead of `==` in comparisons.
* Forgetting braces `{}` when multiple statements should execute together.
* Writing conditions that are always true or always false.
* Creating deeply nested `if` statements that reduce readability.
* Using a long `if-else` ladder when a `switch` statement is more appropriate.

---

# Best Practices

* Keep conditions simple and meaningful.
* Use descriptive variable names.
* Prefer `switch` for multiple fixed choices.
* Use the ternary operator only for short, simple expressions.
* Avoid excessive nesting by breaking complex logic into methods.
* Always format conditional blocks consistently for readability.

---

# Real-World Applications

Conditional statements are used in almost every software application, including:

* User authentication systems
* ATM machines
* Banking applications
* Online shopping websites
* Hospital management systems
* Student result processing
* Payroll systems
* Traffic control software
* Flight booking systems
* Mobile applications
* Games
* Artificial Intelligence systems

---

# Folder Structure

```
2.1-Conditional-Statements/
│
├── README.md
├── 01-if-Statement/
├── 02-if-else-Statement/
├── 03-if-else-if-Ladder/
├── 04-Nested-if/
├── 05-Switch-Statement/
├── 06-Switch-Expression-Java14+/
├── 07-Ternary-Operator/
├── 08-Decision-Making-Projects/
└── Exercises/
```

---

# What You Will Build

By the end of this chapter, you will create programs such as:

* Voting Eligibility Checker
* Student Grade Calculator
* Login Validation System
* ATM Menu
* Calculator using Switch
* Electricity Bill Calculator
* Income Tax Calculator
* Discount System
* Age Category Finder
* Banking Decision System

These projects demonstrate how conditional statements are used in real-world software development.

---

# Summary

Conditional statements are the foundation of decision-making in Java. They allow programs to evaluate conditions and execute different blocks of code based on the result.

In this chapter, you will progress from simple `if` statements to more advanced decision-making techniques such as nested `if`, `switch`, switch expressions, and the ternary operator. Understanding these concepts is essential before moving on to loops, methods, object-oriented programming, and more advanced Java topics.

---

# What's Next?

The next lesson is:

## 01 - if Statement

In the next section, you will learn:

* What an `if` statement is
* Why it exists
* Syntax and rules
* JVM execution
* Flowcharts
* Dry runs
* Memory explanation
* Beginner to advanced examples
* Common mistakes
* Best practices
* Interview questions
* Practice exercises

Let's begin building intelligent Java programs by mastering the `if` statement.
