# 01 - if Statement

## Introduction

Welcome to your first lesson on **Conditional Statements** in Java.

Until now, every Java program you've written has executed statements one after another in a fixed sequence. This type of execution is called **sequential execution**.

For example:

```java
System.out.println("Step 1");
System.out.println("Step 2");
System.out.println("Step 3");
```

**Output**

```text
Step 1
Step 2
Step 3
```

The JVM executes these statements exactly in the order they appear.

While this works for simple programs, real-world software rarely follows a single execution path. Modern applications need to make decisions based on user input, business rules, or changing data.

Consider the following situations:

* Should a student pass the examination?
* Is a customer eligible for a discount?
* Can a user log in with the entered credentials?
* Is a bank account balance sufficient for withdrawal?
* Is the entered password correct?

Each of these questions requires the program to evaluate a condition before deciding what to do next.

This is where the **`if` statement** becomes essential.

The `if` statement allows a Java program to execute a block of code **only when a specified condition evaluates to `true`**. If the condition evaluates to `false`, the block is skipped, and the program continues with the next statement.

It is the simplest and most fundamental decision-making statement in Java, forming the foundation for all other conditional constructs such as `if-else`, `else-if`, nested `if`, and even many real-world algorithms.

---

# Learning Objectives

After completing this lesson, you will be able to:

* Understand why the `if` statement exists.
* Explain the concept of decision-making in programming.
* Write programs using the `if` statement.
* Understand how the JVM executes an `if` statement.
* Evaluate Boolean expressions correctly.
* Predict program execution using dry runs.
* Understand variable usage during conditional execution.
* Apply the `if` statement to solve practical problems.
* Avoid common beginner mistakes.
* Write clean and readable conditional logic.

---

# Why Does the `if` Statement Exist?

Imagine if every computer program always executed every line of code, regardless of the situation.

Consider this simple banking example:

```java
System.out.println("Checking account balance...");
System.out.println("Dispensing ₹10,000");
System.out.println("Transaction Completed");
```

What happens if the user's account balance is only ₹500?

The ATM would still dispense money because there is no decision-making process.

That would be a serious flaw.

Instead, the program should first check whether the account has sufficient funds.

Only if the condition is satisfied should the money be dispensed.

This is exactly the purpose of the `if` statement.

It allows the program to ask a question before taking an action.

For example:

* Is the balance sufficient?
* Is the password correct?
* Is the user an adult?
* Has the payment been completed?
* Is the entered OTP valid?

If the answer is **true**, the program performs the action.

If the answer is **false**, the action is skipped.

Without conditional statements, software would be unable to adapt to different situations, making it impractical for real-world use.

---

# The Problem Before Conditional Execution

Let's look at a simple example.

Suppose we want to allow only adults (18 years or older) to vote.

Without using an `if` statement, we might write:

```java
System.out.println("Welcome to the Voting System");
System.out.println("You are eligible to vote.");
```

**Output**

```text
Welcome to the Voting System
You are eligible to vote.
```

This output is incorrect because it declares everyone eligible, regardless of age.

The program never checks the user's age.

Now consider the same scenario using an `if` statement:

```java
int age = 20;

if (age >= 18) {
    System.out.println("You are eligible to vote.");
}
```

The program now evaluates the condition `age >= 18`.

Only when the condition is true will the message be displayed.

This simple decision transforms a static program into an intelligent one.

---

# Real-World Analogy

Imagine a security guard standing at the entrance of a company.

Every visitor arrives at the gate.

The guard checks the visitor's identity card.

If the ID card is valid, the visitor is allowed inside.

Otherwise, entry is denied.

The guard follows a simple decision-making process:

```text
Visitor Arrives
       |
       v
Check ID Card
       |
  +----+----+
  |         |
Valid     Invalid
  |         |
Enter     Stop
```

The security guard behaves exactly like an `if` statement.

The guard first evaluates a condition.

Only after that decision does the appropriate action occur.

Java follows the same approach when executing an `if` statement.

---

# What Is an `if` Statement?

An **`if` statement** is a decision-making statement in Java that executes a block of code **only when a specified Boolean condition evaluates to `true`**.

If the condition evaluates to `false`, the statements inside the `if` block are skipped, and execution continues with the next statement after the block.

This behavior allows programs to react dynamically to different situations instead of always following the same path.

In simple terms:

> "Execute this block only if the condition is true."

---

# How the `if` Statement Thinks

You can imagine the `if` statement asking a single yes-or-no question.

For example:

```text
Is age greater than or equal to 18?
```

There are only two possible answers:

```text
Yes (true)
No (false)
```

If the answer is **Yes**, the block executes.

If the answer is **No**, the block is ignored.

Every `if` statement in Java follows this simple pattern, regardless of how complex the condition becomes.

---

# Everyday Examples of the `if` Statement

You interact with decision-making systems every day.

| Situation       | Condition                     | Action                 |
| --------------- | ----------------------------- | ---------------------- |
| ATM             | Balance is sufficient         | Dispense cash          |
| Login System    | Password is correct           | Allow login            |
| Online Shopping | Coupon is valid               | Apply discount         |
| University      | Marks are above passing score | Pass the student       |
| Traffic Signal  | Light is green                | Allow vehicles to move |
| Mobile Phone    | Fingerprint matches           | Unlock device          |
| Email Service   | Credentials are valid         | Open mailbox           |
| Banking App     | OTP is verified               | Complete transaction   |

Every one of these systems uses conditional logic, and the simplest form of that logic begins with the `if` statement.

---

# Key Characteristics of the `if` Statement

* It evaluates a Boolean condition.
* The condition always results in either `true` or `false`.
* The associated block executes only when the condition is `true`.
* If the condition is `false`, the block is skipped.
* It is the foundation for all other decision-making statements in Java.
* It improves program flexibility by allowing different execution paths.

---

# Why Master the `if` Statement First?

Many advanced Java concepts depend on understanding the `if` statement.

For example:

* `if-else`
* `else-if` ladder
* Nested `if`
* `switch`
* Loops with conditions
* Exception handling
* Input validation
* Authentication systems
* Business rule implementation
* Data filtering
* Algorithms

A strong understanding of the `if` statement will make these topics much easier to learn.

---

# What's Coming Next?

In the next section of this chapter, you will learn:

* The syntax of the `if` statement
* Rules for writing an `if` statement
* Flow of execution
* Flowcharts
* JVM execution process
* Stack and Heap memory behavior
* Step-by-step program execution

These concepts will help you understand not only **how** to use an `if` statement, but also **why** it works the way it does.

---

# Syntax of the `if` Statement

The general syntax of an `if` statement in Java is:

```java
if (condition) {
    // Code to execute if the condition is true
}
```

Let's understand each part of this syntax.

```java
if (age >= 18) {
    System.out.println("Eligible to vote");
}
```

### Breakdown

| Part          | Description                                                                  |
| ------------- | ---------------------------------------------------------------------------- |
| `if`          | Java keyword used to begin a conditional statement.                          |
| `(condition)` | A Boolean expression that evaluates to either `true` or `false`.             |
| `{ }`         | Curly braces that define the block of code controlled by the `if` statement. |
| Statements    | The code inside the braces executes only when the condition is `true`.       |

---

# Understanding the Syntax Step by Step

Consider the following example:

```java
int age = 20;

if (age >= 18) {
    System.out.println("Eligible to vote");
}

System.out.println("Program Finished");
```

Execution occurs as follows:

### Step 1

Variable `age` is created.

```text
age = 20
```

---

### Step 2

The JVM evaluates:

```java
age >= 18
```

which becomes

```java
20 >= 18
```

Result:

```text
true
```

---

### Step 3

Since the condition is `true`, the JVM enters the `if` block.

```java
System.out.println("Eligible to vote");
```

executes.

---

### Step 4

The `if` block ends.

Execution continues with the next statement.

```java
System.out.println("Program Finished");
```

---

### Output

```text
Eligible to vote
Program Finished
```

---

# What Happens if the Condition is False?

Now consider:

```java
int age = 15;

if (age >= 18) {
    System.out.println("Eligible to vote");
}

System.out.println("Program Finished");
```

The JVM evaluates:

```java
15 >= 18
```

Result:

```text
false
```

Since the condition is `false`, the entire `if` block is skipped.

The JVM immediately moves to the next statement after the closing brace.

### Output

```text
Program Finished
```

Notice that the message `"Eligible to vote"` is never printed.

---

# Flow of Execution

The execution flow of an `if` statement can be represented as:

```text
Start
   |
   v
Evaluate Condition
   |
+--+------------------+
|                     |
| true                | false
|                     |
v                     |
Execute if Block      |
|                     |
+----------+----------+
           |
           v
Continue Program
           |
           v
          End
```

This flow diagram demonstrates the two possible execution paths.

---

# Flowchart of an `if` Statement

```text
             +----------------------+
             |      Start           |
             +----------+-----------+
                        |
                        v
              +---------------------+
              | Evaluate Condition  |
              +----------+----------+
                         |
               +---------+---------+
               |                   |
             True               False
               |                   |
               v                   |
      +--------------------+       |
      | Execute if Block   |       |
      +---------+----------+       |
                |                  |
                +--------+---------+
                         |
                         v
                +------------------+
                | Next Statement   |
                +--------+---------+
                         |
                         v
                     +-------+
                     |  End  |
                     +-------+
```

Whenever you encounter an `if` statement, mentally visualize this flowchart.

---

# Rules of the `if` Statement

Java enforces several rules when writing an `if` statement.

## Rule 1: The Condition Must Be Boolean

Correct:

```java
if (age >= 18)
```

Incorrect:

```java
if (age)
```

Unlike languages such as C or C++, Java does **not** treat integers as Boolean values.

---

## Rule 2: Parentheses Are Mandatory

Correct:

```java
if (marks >= 35)
```

Incorrect:

```java
if marks >= 35
```

The condition must always be enclosed within parentheses.

---

## Rule 3: Braces Are Recommended

Single statement:

```java
if (age >= 18)
    System.out.println("Eligible");
```

Although this is valid Java, it is not recommended.

Preferred style:

```java
if (age >= 18) {
    System.out.println("Eligible");
}
```

Using braces improves readability and prevents logical errors when additional statements are added later.

---

## Rule 4: The Block Executes Only When the Condition is True

Example:

```java
if (10 > 5) {
    System.out.println("Executed");
}
```

Output:

```text
Executed
```

Now:

```java
if (10 < 5) {
    System.out.println("Executed");
}
```

Output:

```text
(No output)
```

---

## Rule 5: Control Continues After the Block

An `if` statement does not stop program execution.

Example:

```java
if (false) {
    System.out.println("Inside");
}

System.out.println("Outside");
```

Output:

```text
Outside
```

The JVM simply skips the `if` block and continues executing the remaining statements.

---

# How the JVM Executes an `if` Statement

The Java Virtual Machine (JVM) executes bytecode instructions sequentially.

When it encounters an `if` statement, it performs the following steps:

1. Read the condition.
2. Evaluate the Boolean expression.
3. Store the result temporarily.
4. If the result is `true`, jump into the `if` block.
5. If the result is `false`, jump to the instruction immediately after the `if` block.
6. Continue executing the remaining program.

This process happens extremely quickly and is handled automatically by the JVM.

---

# Internal Execution Process

Consider the following code:

```java
int marks = 75;

if (marks >= 35) {
    System.out.println("Pass");
}

System.out.println("End");
```

The JVM internally follows a process similar to:

```text
Create variable marks

↓

Store value 75

↓

Evaluate:

75 >= 35

↓

Result = true

↓

Jump into if block

↓

Print "Pass"

↓

Exit block

↓

Print "End"

↓

Program finishes
```

The JVM never executes both paths. It executes only the path selected by the condition.

---

# Stack Memory During Execution

Local variables are stored in the **Stack Memory**.

Example:

```java
int marks = 75;
```

Memory representation:

```text
+-------------------------+
|        main()           |
|-------------------------|
| marks = 75              |
+-------------------------+
```

When the condition is evaluated:

```java
marks >= 35
```

the JVM reads the value of `marks` from the stack.

No new variable is created.

No additional object is allocated.

The `if` statement simply uses the existing value stored in memory.

---

# Heap Memory During Execution

Consider the following code:

```java
String name = "Alice";
```

Memory representation:

```text
Stack Memory                 Heap Memory

+------------------+        +----------------------+
| name ----------+ |------->| "Alice"              |
+------------------+        +----------------------+
```

When the condition is:

```java
if (name.equals("Alice"))
```

the reference `name` is read from the stack, and the actual `String` object is accessed in the heap.

The `if` statement itself does **not** create any additional heap memory.

---

# Important Observation

The `if` statement is **not** responsible for creating variables or objects.

Its only responsibility is to decide **whether a block of code should execute**.

Think of it as a gatekeeper.

It does not create the road.

It simply decides whether traffic is allowed to pass.

---

# Key Takeaways

* Every `if` statement evaluates exactly one Boolean condition.
* The condition must produce either `true` or `false`.
* Only the `true` branch executes.
* If the condition is `false`, the block is skipped entirely.
* The JVM continues execution after the closing brace.
* The `if` statement does not allocate additional memory.
* Local variables remain in stack memory, while objects remain in heap memory.
* Understanding the execution flow makes debugging much easier.

---

# Boolean Expressions

The most important part of an `if` statement is its **condition**.

A condition is simply a question that Java evaluates.

Unlike humans, Java cannot answer questions with words such as **Yes** or **No**.

Instead, every condition must produce one of only two values:

```text
true
false
```

A condition that evaluates to either `true` or `false` is called a **Boolean Expression**.

For example:

```java
age >= 18
```

If `age` is `20`:

```text
20 >= 18
```

Result:

```text
true
```

If `age` is `15`:

```text
15 >= 18
```

Result:

```text
false
```

The `if` statement uses this result to decide whether the code block should execute.

---

# Why Are Boolean Expressions Important?

Imagine a security guard asking:

> "Are you an employee?"

There are only two possible answers:

* Yes
* No

Similarly, Java asks:

```java
age >= 18
```

Possible answers:

```text
true
false
```

The JVM never receives answers like:

* Maybe
* Probably
* Almost

Every condition must produce **exactly one Boolean value**.

---

# Examples of Boolean Expressions

```java
age >= 18
```

Possible result:

```text
true
```

---

```java
salary > 50000
```

Possible result:

```text
false
```

---

```java
marks == 100
```

Possible result:

```text
true
```

---

```java
temperature < 0
```

Possible result:

```text
false
```

---

```java
username.equals("admin")
```

Possible result:

```text
true
```

Every one of these expressions returns a Boolean value.

---

# Using Boolean Expressions Inside an `if`

Example:

```java
int marks = 72;

if (marks >= 35) {
    System.out.println("Pass");
}
```

Execution:

```text
marks = 72

↓

72 >= 35

↓

true

↓

Execute block

↓

Print "Pass"
```

---

# Relational Operators

Most Boolean expressions are created using **Relational Operators**.

These operators compare two values.

| Operator | Meaning               | Example    | Result  |
| -------- | --------------------- | ---------- | ------- |
| `==`     | Equal to              | `10 == 10` | `true`  |
| `!=`     | Not equal to          | `10 != 5`  | `true`  |
| `>`      | Greater than          | `8 > 5`    | `true`  |
| `<`      | Less than             | `3 < 2`    | `false` |
| `>=`     | Greater than or equal | `18 >= 18` | `true`  |
| `<=`     | Less than or equal    | `15 <= 10` | `false` |

These operators are used extensively with `if` statements.

---

# Example: Greater Than

```java
int age = 25;

if (age > 18) {
    System.out.println("Adult");
}
```

Evaluation:

```text
25 > 18

↓

true
```

---

# Example: Equal To

```java
int number = 50;

if (number == 50) {
    System.out.println("Matched");
}
```

Evaluation:

```text
50 == 50

↓

true
```

---

# Example: Not Equal To

```java
int pin = 1234;

if (pin != 1111) {
    System.out.println("Incorrect PIN");
}
```

Evaluation:

```text
1234 != 1111

↓

true
```

---

# Logical Operators

Sometimes one condition is not enough.

Suppose a student passes only if:

* Marks are at least 35 **and**
* Attendance is at least 75%

This requires multiple conditions.

Java provides **Logical Operators** for combining Boolean expressions.

| Operator | Meaning     |   |            |
| -------- | ----------- | - | ---------- |
| `&&`     | Logical AND |   |            |
| `        |             | ` | Logical OR |
| `!`      | Logical NOT |   |            |

---

# Logical AND (`&&`)

The AND operator returns `true` only when **both conditions are true**.

Example:

```java
int marks = 80;
int attendance = 90;

if (marks >= 35 && attendance >= 75) {
    System.out.println("Eligible");
}
```

Evaluation:

```text
80 >= 35

↓

true

AND

90 >= 75

↓

true

↓

Overall Result

true
```

Since both conditions are true, the block executes.

---

# AND Truth Table

| Condition 1 | Condition 2 | Result |
| ----------- | ----------- | ------ |
| true        | true        | true   |
| true        | false       | false  |
| false       | true        | false  |
| false       | false       | false  |

A useful way to remember this:

> **AND is strict. Every condition must be true.**

---

# Logical OR (`||`)

The OR operator returns `true` if **at least one condition is true**.

Example:

```java
boolean hasCoupon = false;
boolean isPremium = true;

if (hasCoupon || isPremium) {
    System.out.println("Discount Applied");
}
```

Evaluation:

```text
false

OR

true

↓

Overall Result

true
```

The discount is applied because one condition is true.

---

# OR Truth Table

| Condition 1 | Condition 2 | Result |
| ----------- | ----------- | ------ |
| true        | true        | true   |
| true        | false       | true   |
| false       | true        | true   |
| false       | false       | false  |

Remember:

> **OR is flexible. Only one condition needs to be true.**

---

# Logical NOT (`!`)

The NOT operator reverses a Boolean value.

Example:

```java
boolean loggedIn = false;

if (!loggedIn) {
    System.out.println("Please Login");
}
```

Evaluation:

```text
loggedIn

↓

false

↓

NOT

↓

true
```

Output:

```text
Please Login
```

---

# Combining Multiple Conditions

Example:

```java
int age = 22;
boolean citizen = true;

if (age >= 18 && citizen) {
    System.out.println("Eligible to Vote");
}
```

Evaluation:

```text
22 >= 18

↓

true

AND

citizen

↓

true

↓

true

↓

Execute Block
```

---

# Short-Circuit Evaluation

One of Java's optimization techniques is **Short-Circuit Evaluation**.

Suppose we have:

```java
if (false && someMethod()) {
}
```

What happens?

The first condition is already `false`.

Since `false && anything` can never become `true`, Java **does not evaluate** `someMethod()`.

This saves execution time.

Similarly:

```java
if (true || someMethod()) {
}
```

The first condition is already `true`.

Since `true || anything` will always be `true`, Java skips evaluating `someMethod()`.

This optimization is called **Short-Circuit Evaluation**.

---

# Operator Precedence

Consider:

```java
if (age > 18 && marks > 35 || isAdmin)
```

Java evaluates operators according to precedence.

The order is:

1. Parentheses `()`
2. Relational operators (`>`, `<`, `>=`, `<=`)
3. Equality operators (`==`, `!=`)
4. Logical AND (`&&`)
5. Logical OR (`||`)

To avoid confusion, always use parentheses when combining multiple logical operators.

Example:

```java
if ((age > 18 && marks > 35) || isAdmin)
```

This improves readability and reduces mistakes.

---

# Common Beginner Mistakes

## Mistake 1: Using `=` Instead of `==`

Incorrect:

```java
if (age = 18)
```

This causes a compilation error because `=` is the assignment operator.

Correct:

```java
if (age == 18)
```

---

## Mistake 2: Comparing Strings with `==`

Incorrect:

```java
if (name == "John")
```

Correct:

```java
if (name.equals("John"))
```

`==` compares object references, while `equals()` compares the actual content of strings.

---

## Mistake 3: Overcomplicating Conditions

Instead of:

```java
if ((age > 18 && marks > 35) || (isAdmin && verified))
```

Break complex logic into smaller, meaningful variables:

```java
boolean eligibleStudent = age > 18 && marks > 35;

if (eligibleStudent || isAdmin) {
    // Code
}
```

This improves readability and makes the code easier to maintain.

---

# Key Takeaways

* Every `if` statement depends on a Boolean expression.
* A Boolean expression always evaluates to `true` or `false`.
* Relational operators compare values.
* Logical operators combine multiple conditions.
* `&&` requires all conditions to be true.
* `||` requires at least one condition to be true.
* `!` reverses a Boolean value.
* Java uses short-circuit evaluation to improve performance.
* Use parentheses to make complex conditions easier to understand.
* Write clear, readable conditions instead of overly complex expressions.

---

# Your First `if` Statement Program

Now that you understand how the `if` statement works internally, it's time to write your first Java program using it.

```java
public class BasicIfExample {

    public static void main(String[] args) {

        int age = 20;

        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        }

        System.out.println("Program Finished.");
    }
}
```

### Output

```text
You are eligible to vote.
Program Finished.
```

---

# Understanding the Program

Let's examine each line carefully.

## Step 1: Program Starts

```java
public static void main(String[] args)
```

The JVM begins execution from the `main()` method.

---

## Step 2: Variable Creation

```java
int age = 20;
```

A local variable named `age` is created inside the `main()` method.

Current Stack Memory:

```text
+--------------------------+
|         main()           |
|--------------------------|
| age = 20                |
+--------------------------+
```

---

## Step 3: JVM Evaluates the Condition

```java
if (age >= 18)
```

The JVM replaces the variable with its stored value.

```text
20 >= 18
```

Result:

```text
true
```

---

## Step 4: Enter the `if` Block

Since the condition is `true`, execution enters the block.

```java
System.out.println("You are eligible to vote.");
```

Output:

```text
You are eligible to vote.
```

---

## Step 5: Exit the Block

After executing the statements inside the braces, control moves to the next statement.

```java
System.out.println("Program Finished.");
```

Output:

```text
Program Finished.
```

---

# Dry Run

| Step | Current Statement   | Result           |
| ---- | ------------------- | ---------------- |
| 1    | `age = 20`          | Variable created |
| 2    | `age >= 18`         | `true`           |
| 3    | Enter `if` block    | Yes              |
| 4    | Print message       | Executed         |
| 5    | Print final message | Executed         |
| 6    | Program ends        | Completed        |

---

# Visual Execution Flow

```text
Start
   |
   v
age = 20
   |
   v
age >= 18 ?
   |
+--+-----------+
|              |
| true         |
|              |
v              |
Print          |
"You are       |
eligible"      |
+------+-------+
       |
       v
Print
"Program Finished"
       |
       v
      End
```

---

# Example 2: Condition Evaluates to False

Let's change the value.

```java
public class BasicIfExample {

    public static void main(String[] args) {

        int age = 15;

        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        }

        System.out.println("Program Finished.");
    }
}
```

### Output

```text
Program Finished.
```

---

# Dry Run

Stack Memory

```text
+--------------------------+
|        main()            |
|--------------------------|
| age = 15                |
+--------------------------+
```

Condition:

```text
15 >= 18
```

Result:

```text
false
```

Since the condition is false, the JVM skips every statement inside the `if` block.

Execution immediately continues after the closing brace.

---

# Important Observation

Notice that the program did **not** stop.

The JVM simply skipped one block of code.

Execution continued normally.

This is one of the most important concepts beginners should understand.

The `if` statement changes the execution path—it does **not** terminate the program.

---

# Example 3: Positive Number Checker

```java
public class PositiveNumber {

    public static void main(String[] args) {

        int number = 25;

        if (number > 0) {
            System.out.println(number + " is a positive number.");
        }
    }
}
```

### Output

```text
25 is a positive number.
```

### Execution

```text
number = 25

↓

25 > 0

↓

true

↓

Print message
```

---

# Example 4: Even Number Checker

```java
public class EvenNumberChecker {

    public static void main(String[] args) {

        int number = 18;

        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        }
    }
}
```

### Output

```text
18 is even.
```

### Dry Run

```text
number = 18

↓

18 % 2

↓

0

↓

0 == 0

↓

true

↓

Execute if block
```

---

# Example 5: Divisibility by 5

```java
public class DivisibilityChecker {

    public static void main(String[] args) {

        int number = 40;

        if (number % 5 == 0) {
            System.out.println(number + " is divisible by 5.");
        }
    }
}
```

### Output

```text
40 is divisible by 5.
```

---

# Example 6: Temperature Alert

```java
public class TemperatureChecker {

    public static void main(String[] args) {

        int temperature = 42;

        if (temperature > 40) {
            System.out.println("High Temperature Warning!");
        }
    }
}
```

### Output

```text
High Temperature Warning!
```

---

# Example 7: Simple Login Validation

```java
public class LoginValidation {

    public static void main(String[] args) {

        String username = "admin";

        if (username.equals("admin")) {
            System.out.println("Welcome Administrator");
        }
    }
}
```

### Why Use `equals()`?

Strings in Java are objects.

The `==` operator compares object references, not the actual text.

The `equals()` method compares the contents of the strings, making it the correct choice for checking whether two strings contain the same characters.

---

# Example 8: Highest Score Check

```java
public class HighestScore {

    public static void main(String[] args) {

        int score = 100;

        if (score == 100) {
            System.out.println("Perfect Score!");
        }
    }
}
```

Output

```text
Perfect Score!
```

---

# What All These Examples Teach

Although each example solves a different problem, they all follow the same execution pattern.

```text
Create Variable

↓

Evaluate Condition

↓

Condition becomes

true
or
false

↓

If true

↓

Execute Block

↓

Continue Program
```

No matter how large your application becomes, every `if` statement follows this same decision-making process.

---

# Common Pattern of an `if` Statement

```java
if (condition) {

    // Execute only if condition is true

}
```

Every program you've seen in this section follows this exact structure.

The only thing that changes is the condition being evaluated.

---

# Key Takeaways

* The `if` statement executes its block only when the condition evaluates to `true`.
* If the condition is `false`, the block is skipped completely.
* Program execution always continues after the closing brace.
* The JVM evaluates the condition before deciding whether to enter the block.
* The same execution model applies whether you're checking numbers, strings, temperatures, marks, or user credentials.
* Mastering this simple execution flow is the foundation for learning `if-else`, `else-if`, nested `if`, and other decision-making constructs.

---

# Intermediate Examples

The following examples demonstrate how the `if` statement is used to solve slightly more practical problems. These examples combine arithmetic operations, relational operators, and business logic.

---

# Example 9: Checking Passing Marks

Suppose a school considers **35 marks** as the minimum passing score.

```java
public class PassChecker {

    public static void main(String[] args) {

        int marks = 67;

        if (marks >= 35) {
            System.out.println("Congratulations! You passed the examination.");
        }
    }
}
```

### Output

```text
Congratulations! You passed the examination.
```

### Dry Run

```text
marks = 67

↓

67 >= 35

↓

true

↓

Execute if block

↓

Print message
```

---

# Example 10: Checking Account Balance

Banks should allow withdrawals only if sufficient funds are available.

```java
public class BankBalance {

    public static void main(String[] args) {

        double balance = 25000;

        if (balance >= 1000) {
            System.out.println("Withdrawal Allowed");
        }
    }
}
```

Output

```text
Withdrawal Allowed
```

---

# Example 11: Scholarship Eligibility

Suppose students receiving **90% or above** qualify for a scholarship.

```java
public class ScholarshipEligibility {

    public static void main(String[] args) {

        int percentage = 94;

        if (percentage >= 90) {
            System.out.println("Eligible for Scholarship");
        }
    }
}
```

Output

```text
Eligible for Scholarship
```

---

# Example 12: Speed Limit Warning

Traffic monitoring systems continuously check vehicle speed.

```java
public class SpeedLimit {

    public static void main(String[] args) {

        int speed = 95;

        if (speed > 80) {
            System.out.println("Overspeed Warning!");
        }
    }
}
```

Output

```text
Overspeed Warning!
```

---

# Example 13: Stock Availability

E-commerce websites check inventory before allowing customers to purchase products.

```java
public class StockAvailability {

    public static void main(String[] args) {

        int stock = 15;

        if (stock > 0) {
            System.out.println("Product Available");
        }
    }
}
```

Output

```text
Product Available
```

---

# Example 14: Email Verification

Many applications allow users to continue only after verifying their email address.

```java
public class EmailVerification {

    public static void main(String[] args) {

        boolean emailVerified = true;

        if (emailVerified) {
            System.out.println("Access Granted");
        }
    }
}
```

Notice that a Boolean variable can be used directly inside an `if` statement because its value is already either `true` or `false`.

---

# Real-World Applications of the `if` Statement

Although the `if` statement is simple, it is one of the most frequently used constructs in software development.

Almost every software application contains thousands of `if` statements.

Some common applications include:

## Banking Systems

```text
If balance is sufficient

↓

Allow withdrawal
```

---

## ATM Machines

```text
If PIN is correct

↓

Display transaction menu
```

---

## Login Systems

```text
If username and password are valid

↓

Allow login
```

---

## Online Shopping

```text
If coupon is valid

↓

Apply discount
```

---

## Hospital Management

```text
If patient is an emergency case

↓

Immediate treatment
```

---

## College Management

```text
If attendance >= 75%

↓

Allow examination
```

---

## Flight Booking

```text
If seats are available

↓

Confirm booking
```

---

## Mobile Applications

```text
If internet connection exists

↓

Load data
```

---

## Games

```text
If player health <= 0

↓

Game Over
```

---

## Artificial Intelligence

```text
If confidence score > threshold

↓

Accept prediction
```

Decision-making is one of the most fundamental concepts in computer science, and the `if` statement is often the first step toward implementing intelligent behavior.

---

# Performance Considerations

A common beginner question is:

> **"Is using an `if` statement expensive?"**

The answer is **No**.

Evaluating a simple condition such as:

```java
if (age >= 18)
```

takes a negligible amount of time.

Modern JVM implementations optimize conditional execution very efficiently.

However, performance can be affected when:

* The condition calls expensive methods.
* Database queries are performed inside the condition.
* Network requests are made during evaluation.
* Complex nested conditions become difficult to optimize.

For example:

```java
if (isDatabaseConnected() && validateUser() && processPayment())
```

Each method call may perform significant work.

Whenever possible, keep conditions simple and let methods handle complex logic separately.

---

# Common Beginner Mistakes

## 1. Forgetting Curly Braces

Incorrect:

```java
if (age >= 18)
    System.out.println("Eligible");
    System.out.println("Welcome");
```

Many beginners expect both statements to execute only when the condition is true.

Actually, only the first statement belongs to the `if`.

Correct:

```java
if (age >= 18) {
    System.out.println("Eligible");
    System.out.println("Welcome");
}
```

---

## 2. Writing Impossible Conditions

Example:

```java
if (age > 18 && age < 10)
```

This condition can never become true because no value can be greater than 18 and less than 10 at the same time.

Always think through the logic before writing conditions.

---

## 3. Comparing Floating-Point Numbers with `==`

Avoid:

```java
if (price == 10.5)
```

Floating-point values may have tiny precision differences.

When exact comparison is required, compare within an acceptable tolerance or use types such as `BigDecimal` for financial calculations.

---

## 4. Creating Deeply Nested Logic

Instead of writing long, deeply nested conditions, break complex logic into smaller methods with meaningful names.

This improves readability and maintainability.

---

## 5. Ignoring Readability

Compare these two conditions:

```java
if ((age >= 18 && marks >= 35) || admin)
```

vs.

```java
boolean eligibleStudent = age >= 18 && marks >= 35;

if (eligibleStudent || admin)
```

The second version is much easier to understand.

Readable code is easier to debug and maintain.

---

# Best Practices

Follow these guidelines whenever you write `if` statements.

## Keep Conditions Simple

A short, clear condition is usually better than a long, complicated one.

---

## Use Meaningful Variable Names

Prefer:

```java
boolean isEligible
```

instead of:

```java
boolean x
```

Descriptive names make code self-explanatory.

---

## Avoid Magic Numbers

Instead of:

```java
if (marks >= 35)
```

consider:

```java
final int PASS_MARKS = 35;

if (marks >= PASS_MARKS)
```

Named constants improve readability and simplify future changes.

---

## Always Use Curly Braces

Even if the `if` block contains only one statement, use braces consistently.

This reduces the chance of introducing bugs when additional statements are added later.

---

## Write Conditions That Read Naturally

For example:

```java
if (isLoggedIn)
```

is easier to understand than:

```java
if (loginStatus == true)
```

The first version is shorter and more expressive.

---

# Code Readability Matters

Professional developers spend far more time **reading** code than **writing** it.

Clear, well-structured `if` statements make programs easier to understand, test, and maintain.

Whenever you write an `if` statement, ask yourself:

* Can another developer understand this easily?
* Can I understand it after six months?
* Can this condition be simplified?

If the answer is **yes**, your code is likely well written.

---

# Interview Questions

This section contains some of the most frequently asked interview questions related to the `if` statement.

## Beginner Level

### 1. What is an `if` statement in Java?

**Answer:**

An `if` statement is a decision-making statement that executes a block of code only when the specified condition evaluates to `true`. If the condition is `false`, the block is skipped.

---

### 2. What type of value must an `if` condition return?

**Answer:**

The condition must evaluate to a **Boolean** value:

* `true`
* `false`

Any other data type is not allowed.

Example:

```java
if (age >= 18)
```

---

### 3. Can we write an `if` statement without curly braces?

**Answer:**

Yes.

If there is only one statement, braces are optional.

Example:

```java
if (age >= 18)
    System.out.println("Eligible");
```

However, using braces is considered a best practice because it improves readability and prevents bugs.

---

### 4. What happens if the condition is `false`?

**Answer:**

The JVM skips the entire `if` block and continues executing the next statement after the closing brace.

---

### 5. Can we use variables inside an `if` condition?

**Answer:**

Yes.

Example:

```java
int age = 25;

if (age >= 18) {
    System.out.println("Adult");
}
```

---

## Intermediate Level

### 6. What is a Boolean expression?

A Boolean expression is an expression that evaluates to either:

```text
true
```

or

```text
false
```

Example:

```java
marks >= 35
```

---

### 7. Why can't we write?

```java
if (10)
```

**Answer:**

Unlike C and C++, Java does not automatically convert integers into Boolean values.

The condition must evaluate to a Boolean result.

---

### 8. What is short-circuit evaluation?

**Answer:**

Java avoids evaluating unnecessary conditions.

Example:

```java
if (false && expensiveMethod())
```

Since the first condition is already `false`, Java does not call `expensiveMethod()`.

This optimization is known as **short-circuit evaluation**.

---

### 9. Does an `if` statement create a new memory block?

**Answer:**

No.

The `if` statement only controls program flow.

It does not allocate additional stack or heap memory.

---

### 10. Can an `if` statement contain another `if` statement?

**Answer:**

Yes.

This is called a **Nested `if` Statement**, which will be covered in a later lesson.

---

## Advanced Level

### 11. How does the JVM execute an `if` statement?

**Answer:**

The JVM:

1. Evaluates the Boolean expression.
2. Determines whether it is `true` or `false`.
3. Jumps to the appropriate bytecode instruction.
4. Executes the selected code path.
5. Continues execution after the block.

---

### 12. Is an `if` statement faster than a `switch` statement?

**Answer:**

It depends on the scenario.

* Use `if` for conditions involving ranges, logical operators, or complex expressions.
* Use `switch` when comparing a single value against multiple constant cases.

Modern JVM implementations optimize both effectively.

---

### 13. Why is `equals()` preferred over `==` for `String` comparison?

**Answer:**

* `==` compares object references.
* `equals()` compares the actual contents of the strings.

Example:

```java
name.equals("John")
```

---

### 14. What is the biggest mistake beginners make with `if` statements?

Common mistakes include:

* Using `=` instead of `==`
* Forgetting curly braces
* Comparing strings with `==`
* Writing overly complex conditions
* Ignoring code readability

---

# Summary

Let's recap what you've learned in this lesson.

* The `if` statement is Java's simplest decision-making statement.
* It allows programs to execute code conditionally.
* Every `if` statement depends on a Boolean expression.
* Conditions always evaluate to `true` or `false`.
* The JVM evaluates the condition before deciding whether to execute the block.
* Local variables remain in stack memory, while objects are stored in heap memory.
* The `if` statement itself does not allocate additional memory.
* Relational and logical operators are commonly used to build conditions.
* Short-circuit evaluation improves performance by avoiding unnecessary evaluations.
* Writing clean and readable conditions is just as important as writing correct ones.

Mastering the `if` statement provides the foundation for all other decision-making structures in Java.

---

# Practice Questions

## Beginner

1. Write a program to check whether a number is positive.
2. Write a program to check whether a person is eligible to vote.
3. Write a program to check whether a number is divisible by 5.
4. Write a program to check whether a student has passed using a pass mark of 35.
5. Write a program to display a message if a user's age is greater than or equal to 60.

---

## Intermediate

6. Write a program to check whether a user has entered the correct username.
7. Write a program to display a warning if the temperature exceeds 40°C.
8. Write a program to check whether a bank account balance is sufficient for a withdrawal.
9. Write a program to display a message if a customer qualifies for free shipping.
10. Write a program to verify whether stock is available before placing an order.

---

## Advanced

11. Write a program that grants access only if a user is both logged in and has verified their email.
12. Create a simple security check using multiple logical operators.
13. Build a program that checks whether a student is eligible for a scholarship based on percentage and attendance.
14. Design a login validation system using `String.equals()`.
15. Write a program that validates multiple conditions using logical AND and OR operators.

---

# Mini Project

## Smart Library Entry System

### Problem Statement

A library allows students to enter only if they have a valid library card.

### Requirements

* Create a variable to represent whether the student has a valid library card.
* Use an `if` statement to check the condition.
* If the card is valid, display:

```text
Welcome to the Library!
```

* If the condition is false, no message should be displayed (you will learn how to handle the alternative case in the next lesson using `if-else`).

### Sample Solution

```java
public class LibraryEntry {

    public static void main(String[] args) {

        boolean hasLibraryCard = true;

        if (hasLibraryCard) {
            System.out.println("Welcome to the Library!");
        }
    }
}
```

### Expected Output

```text
Welcome to the Library!
```

---

# What's Next?

Congratulations! You have completed your first lesson on Java decision-making.

In this chapter, you learned how to use the `if` statement to make decisions based on Boolean conditions. You also explored JVM execution, memory behavior, flow of execution, and practical examples.

In the next lesson, you will learn about the **`if-else` Statement**, which allows a program to execute one block of code when a condition is `true` and another block when the condition is `false`.

Understanding the `if` statement thoroughly will make learning `if-else`, `else-if` ladders, nested `if`, and `switch` statements much easier.

Happy Coding!
