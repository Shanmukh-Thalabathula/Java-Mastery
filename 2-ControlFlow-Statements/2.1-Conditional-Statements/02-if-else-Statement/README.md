# 02 - if-else Statement

## Introduction

In the previous lesson, you learned how to use the **`if` statement** to execute a block of code only when a condition evaluates to `true`.

The `if` statement is excellent when you want to perform an action only if a condition is satisfied.

However, real-world applications often require handling **both possible outcomes** of a condition.

For example:

* If a student passes, display **"Congratulations!"**

* Otherwise, display **"Better luck next time."**

* If a user enters the correct password, allow login.

* Otherwise, display **"Invalid Password."**

* If a customer is eligible for a discount, apply it.

* Otherwise, continue with the original price.

The standalone `if` statement cannot directly handle the second outcome.

This limitation led to the introduction of the **`if-else` statement**.

The `if-else` statement allows a program to choose **one of two execution paths** based on the result of a Boolean condition.

It is one of the most commonly used decision-making statements in Java and forms the foundation for writing interactive and intelligent applications.

---

# Prerequisites

Before starting this lesson, you should be comfortable with the following topics:

* Java Variables
* Data Types
* Relational Operators
* Logical Operators
* Boolean Expressions
* Basic `if` Statement
* Program Execution Flow

If you have completed the previous lesson (`01-if-Statement`), you are ready to continue.

---

# Learning Outcomes

After completing this lesson, you will be able to:

* Explain why the `if-else` statement exists.
* Differentiate between `if` and `if-else`.
* Write Java programs using the `if-else` statement.
* Understand how the JVM executes `if-else`.
* Trace program execution using dry runs.
* Explain the execution flow using flow diagrams.
* Build real-world decision-making programs.
* Avoid common mistakes while using `if-else`.
* Choose when to use `if` and when to use `if-else`.

---

# Why Does the `if-else` Statement Exist?

Let's revisit the voting eligibility example.

```java
int age = 15;

if (age >= 18) {
    System.out.println("Eligible to vote.");
}
```

### Output

```text
(No output)
```

Why?

Because the condition:

```java
age >= 18
```

evaluates to:

```text
false
```

When the condition is false, the JVM skips the entire `if` block.

The program finishes without informing the user what happened.

This creates a poor user experience.

Imagine using an ATM.

You enter an incorrect PIN.

Would you expect the ATM to remain completely silent?

Of course not.

You would expect a message such as:

```text
Invalid PIN
```

Similarly:

* A login system should display **"Login Failed"**.
* An online exam should display **"Failed"**.
* A shopping website should display **"Coupon Not Applicable"**.
* A banking application should display **"Insufficient Balance"**.

Programs should respond whether the condition is **true** or **false**.

This is exactly what the `if-else` statement provides.

---

# The Problem with Using Only `if`

Consider the following program.

```java
int marks = 25;

if (marks >= 35) {
    System.out.println("Pass");
}
```

### Output

```text
(No output)
```

The student receives no feedback.

Now consider the same logic using `if-else`.

```java
int marks = 25;

if (marks >= 35) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

### Output

```text
Fail
```

This version always produces a meaningful result.

Regardless of whether the condition is true or false, exactly one block executes.

---

# Real-World Analogy

Imagine a security guard checking visitors at the entrance of a company.

Every visitor arrives at the gate.

The guard checks the visitor's ID card.

There are only two possibilities:

* The ID card is valid.
* The ID card is invalid.

If the ID is valid:

```text
Allow Entry
```

Otherwise:

```text
Deny Entry
```

The guard never ignores a visitor.

A decision is always made.

The `if-else` statement behaves in exactly the same way.

```text
Visitor Arrives
        |
        v
Check ID Card
        |
   +----+----+
   |         |
 Valid    Invalid
   |         |
Allow      Deny
Entry      Entry
   |         |
   +----+----+
        |
        v
       End
```

---

# What is an `if-else` Statement?

An **`if-else` statement** is a decision-making statement that executes **one of two blocks of code** depending on whether a Boolean condition evaluates to `true` or `false`.

* If the condition is `true`, the `if` block executes.
* If the condition is `false`, the `else` block executes.

Exactly **one** of these blocks will execute.

This guarantees that the program always chooses one execution path.

---

# Key Difference Between `if` and `if-else`

| `if` Statement                                       | `if-else` Statement                                        |
| ---------------------------------------------------- | ---------------------------------------------------------- |
| Executes only when the condition is `true`.          | Executes one of two possible blocks.                       |
| May produce no output when the condition is `false`. | Always executes either the `if` block or the `else` block. |
| Suitable for optional actions.                       | Suitable when every condition requires a response.         |

---

# Key Takeaways

* The `if` statement handles only the `true` path.
* The `if-else` statement handles both the `true` and `false` paths.
* Exactly one block executes in an `if-else` statement.
* `if-else` improves user experience by ensuring the program always provides an appropriate response.
* Most real-world applications rely heavily on `if-else` because decisions typically have two possible outcomes.

---

# Syntax of the `if-else` Statement

The general syntax of an `if-else` statement in Java is:

```java
if (condition) {
    // Code executed when the condition is true
} else {
    // Code executed when the condition is false
}
```

Let's understand each part of this syntax.

| Part         | Description                                               |
| ------------ | --------------------------------------------------------- |
| `if`         | Java keyword that starts the decision-making statement.   |
| `condition`  | A Boolean expression that evaluates to `true` or `false`. |
| `if` Block   | Executes only when the condition is `true`.               |
| `else`       | Java keyword that defines the alternative execution path. |
| `else` Block | Executes only when the condition is `false`.              |

---

# Understanding the Syntax Step by Step

Consider the following program:

```java
int age = 20;

if (age >= 18) {
    System.out.println("Eligible to Vote");
} else {
    System.out.println("Not Eligible to Vote");
}

System.out.println("Program Finished");
```

### Step 1

The variable is created.

```text
age = 20
```

---

### Step 2

The JVM evaluates the condition.

```java
age >= 18
```

becomes

```java
20 >= 18
```

Result:

```text
true
```

---

### Step 3

Since the condition is **true**, the JVM enters the `if` block.

```java
System.out.println("Eligible to Vote");
```

Output:

```text
Eligible to Vote
```

---

### Step 4

The `else` block is skipped completely.

---

### Step 5

Execution continues after the entire `if-else` statement.

```java
System.out.println("Program Finished");
```

Output:

```text
Program Finished
```

---

# What Happens When the Condition is False?

Now change the value.

```java
int age = 15;

if (age >= 18) {
    System.out.println("Eligible to Vote");
} else {
    System.out.println("Not Eligible to Vote");
}
```

Evaluation:

```text
15 >= 18

↓

false
```

Since the condition is false:

* The `if` block is skipped.
* The `else` block executes.

Output:

```text
Not Eligible to Vote
```

---

# Execution Flow

The execution of an `if-else` statement can be represented as:

```text
                Start
                  |
                  v
        Evaluate Condition
                  |
          +-------+-------+
          |               |
        True            False
          |               |
          v               v
 Execute if Block   Execute else Block
          |               |
          +-------+-------+
                  |
                  v
          Continue Program
                  |
                  v
                 End
```

Unlike the `if` statement, exactly **one branch** is always executed.

---

# Flowchart

```text
              +----------------------+
              |        Start         |
              +----------+-----------+
                         |
                         v
              +----------------------+
              | Evaluate Condition   |
              +----------+-----------+
                         |
              +----------+----------+
              |                     |
            True                  False
              |                     |
              v                     v
      +---------------+     +----------------+
      | Execute if    |     | Execute else   |
      | Block         |     | Block          |
      +-------+-------+     +--------+-------+
              |                      |
              +----------+-----------+
                         |
                         v
                +------------------+
                | Next Statement   |
                +--------+---------+
                         |
                         v
                       +------+
                       | End  |
                       +------+
```

---

# Rules of the `if-else` Statement

## Rule 1: The Condition Must Be Boolean

Correct:

```java
if (marks >= 35)
```

Incorrect:

```java
if (marks)
```

Java requires every condition to evaluate to either `true` or `false`.

---

## Rule 2: The `else` Block Cannot Exist Without an `if`

Correct:

```java
if (age >= 18) {
    System.out.println("Adult");
} else {
    System.out.println("Minor");
}
```

Incorrect:

```java
else {
    System.out.println("Minor");
}
```

An `else` block must always belong to an `if` statement.

---

## Rule 3: Exactly One Block Executes

If the condition is:

```text
true
```

Only the `if` block executes.

If the condition is:

```text
false
```

Only the `else` block executes.

Both blocks **never execute together**.

---

## Rule 4: Curly Braces Are Recommended

Although Java allows a single statement without braces:

```java
if (age >= 18)
    System.out.println("Adult");
else
    System.out.println("Minor");
```

The recommended style is:

```java
if (age >= 18) {
    System.out.println("Adult");
} else {
    System.out.println("Minor");
}
```

Using braces improves readability and reduces bugs.

---

# How the JVM Executes an `if-else` Statement

When the JVM reaches an `if-else` statement, it follows these steps:

1. Read the condition.
2. Evaluate the Boolean expression.
3. If the result is `true`, jump to the `if` block.
4. Skip the `else` block.
5. Continue execution after the `if-else`.

If the result is `false`:

1. Skip the `if` block.
2. Jump to the `else` block.
3. Execute the statements inside the `else` block.
4. Continue execution after the `if-else`.

The JVM always executes **one and only one** branch.

---

# Internal Execution Process

Example:

```java
int marks = 80;

if (marks >= 35) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}

System.out.println("Exam Completed");
```

Internal execution:

```text
Create variable

↓

marks = 80

↓

Evaluate

80 >= 35

↓

true

↓

Execute if block

↓

Skip else block

↓

Print

Exam Completed

↓

Program Ends
```

---

# Stack Memory During Execution

Example:

```java
int marks = 80;
```

Stack Memory:

```text
+---------------------------+
|         main()            |
|---------------------------|
| marks = 80                |
+---------------------------+
```

When the JVM evaluates:

```java
marks >= 35
```

it simply reads the existing value from the stack.

The `if-else` statement does **not** create additional stack variables by itself.

---

# Heap Memory During Execution

Example:

```java
String result = "Pass";
```

Memory:

```text
Stack Memory                 Heap Memory

+------------------+        +----------------------+
| result --------+ |------->| "Pass"               |
+------------------+        +----------------------+
```

If the condition uses:

```java
result.equals("Pass")
```

the JVM reads the reference from the stack and accesses the actual `String` object in heap memory.

Again, the `if-else` statement itself does **not** allocate heap memory.

---

# Important Observation

The responsibility of an `if-else` statement is **not** to create objects or variables.

Its responsibility is to choose **exactly one execution path** based on the result of a Boolean condition.

Think of it as a railway junction.

```text
             Train
               |
               v
        Check Signal
          /       \
         /         \
      Green       Red
       |            |
       v            v
 Route A        Route B
```

Only one route is selected.

The train never travels on both routes simultaneously.

The JVM behaves in the same way when executing an `if-else` statement.

---

# Key Takeaways

* The `if-else` statement provides two execution paths.
* The condition must evaluate to a Boolean value.
* Exactly one block executes.
* The JVM skips the unused block automatically.
* Stack and heap memory are not created by the `if-else` statement itself.
* Understanding the execution flow makes it easier to debug decision-making programs.

---

# Your First `if-else` Program

Now that you understand the syntax and execution flow, let's write your first Java program using the `if-else` statement.

```java
public class BasicIfElseExample {

    public static void main(String[] args) {

        int age = 20;

        if (age >= 18) {
            System.out.println("Eligible to Vote");
        } else {
            System.out.println("Not Eligible to Vote");
        }

        System.out.println("Program Finished");
    }
}
```

### Output

```text
Eligible to Vote
Program Finished
```

---

# Understanding the Program

Let's execute this program exactly as the JVM does.

---

## Step 1: Program Starts

The JVM starts execution from the `main()` method.

---

## Step 2: Variable Creation

```java
int age = 20;
```

A local variable named `age` is created inside the stack frame of the `main()` method.

### Stack Memory

```text
+---------------------------+
|         main()            |
|---------------------------|
| age = 20                  |
+---------------------------+
```

---

## Step 3: Evaluate the Condition

The JVM evaluates:

```java
age >= 18
```

Internally it becomes:

```text
20 >= 18

↓

true
```

---

## Step 4: Execute the `if` Block

Since the condition is `true`, the JVM enters the `if` block.

```java
System.out.println("Eligible to Vote");
```

Output

```text
Eligible to Vote
```

---

## Step 5: Skip the `else` Block

The JVM completely ignores the `else` block because one branch has already been selected.

---

## Step 6: Continue Execution

Execution continues after the `if-else`.

```java
System.out.println("Program Finished");
```

Output

```text
Program Finished
```

---

# Dry Run

| Step | Execution                  | Result   |
| ---- | -------------------------- | -------- |
| 1    | Create `age`               | `20`     |
| 2    | Evaluate `20 >= 18`        | `true`   |
| 3    | Execute `if` block         | Yes      |
| 4    | Skip `else` block          | Yes      |
| 5    | Print `"Program Finished"` | Executed |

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
             /          \
          true         false
            |             |
            v             v
     Eligible to Vote  Not Eligible
            |             |
            +------+------+
                   |
                   v
          Program Finished
                   |
                   v
                  End
```

---

# Example 2: Condition is False

Let's change the value.

```java
public class BasicIfElseExample {

    public static void main(String[] args) {

        int age = 15;

        if (age >= 18) {
            System.out.println("Eligible to Vote");
        } else {
            System.out.println("Not Eligible to Vote");
        }
    }
}
```

### Output

```text
Not Eligible to Vote
```

---

# Dry Run

```text
age = 15

↓

15 >= 18

↓

false

↓

Skip if block

↓

Execute else block

↓

Print

Not Eligible to Vote
```

Notice something important.

Unlike the standalone `if` statement, this program always displays a meaningful message.

---

# Example 3: Pass or Fail

```java
int marks = 72;

if (marks >= 35) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

Output

```text
Pass
```

If marks become:

```text
20
```

Output

```text
Fail
```

This is one of the most common real-world uses of `if-else`.

---

# Example 4: Even or Odd

```java
int number = 18;

if (number % 2 == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

Output

```text
Even
```

Execution

```text
18 % 2

↓

0

↓

0 == 0

↓

true

↓

Print

Even
```

---

# Example 5: Positive or Negative

```java
int number = -10;

if (number >= 0) {
    System.out.println("Positive Number");
} else {
    System.out.println("Negative Number");
}
```

Output

```text
Negative Number
```

---

# Example 6: Login Validation

```java
String username = "admin";

if (username.equals("admin")) {
    System.out.println("Login Successful");
} else {
    System.out.println("Invalid Username");
}
```

Output

```text
Login Successful
```

Notice that the program now responds in **both situations**.

---

# Example 7: Discount Eligibility

```java
double purchaseAmount = 12000;

if (purchaseAmount >= 10000) {
    System.out.println("Discount Applied");
} else {
    System.out.println("No Discount");
}
```

Output

```text
Discount Applied
```

---

# Example 8: Maximum of Two Numbers

```java
int first = 50;
int second = 30;

if (first > second) {
    System.out.println(first + " is greater.");
} else {
    System.out.println(second + " is greater.");
}
```

Output

```text
50 is greater.
```

---

# What All These Examples Teach

Every example follows exactly the same execution model.

```text
Create Variables

↓

Evaluate Condition

↓

Condition becomes

true

or

false

↓

Choose ONE branch

↓

Execute selected block

↓

Skip the other block

↓

Continue Program
```

Regardless of whether you're building a banking application, a login system, or a game, the JVM always follows this same sequence.

---

# Common Pattern of an `if-else` Statement

```java
if (condition) {

    // Executes when condition is true

} else {

    // Executes when condition is false

}
```

Every `if-else` program follows this structure.

Only the condition and the actions inside the blocks change.

---

# Important Difference Between `if` and `if-else`

| `if` Statement                                     | `if-else` Statement                          |
| -------------------------------------------------- | -------------------------------------------- |
| May execute zero blocks if the condition is false. | Always executes exactly one block.           |
| Suitable for optional actions.                     | Suitable when both outcomes must be handled. |
| Can produce no output.                             | Always produces one decision path.           |

---

# Key Takeaways

* The JVM evaluates the condition only once.
* Exactly one block executes.
* The other block is skipped automatically.
* Program execution continues after the `if-else`.
* The `if-else` statement is ideal when every decision requires a response.
* Most real-world applications use `if-else` because users expect feedback for both successful and unsuccessful outcomes.

---

# Intermediate Examples

The following examples demonstrate how the `if-else` statement is used in practical applications.

These examples are closer to the type of logic used in real software systems.

---

# Example 9: Scholarship Eligibility

Suppose a university offers scholarships only to students who score **90% or above**.

```java id="n1f2ab"
int percentage = 94;

if (percentage >= 90) {
    System.out.println("Eligible for Scholarship");
} else {
    System.out.println("Not Eligible for Scholarship");
}
```

### Output

```text id="xj7u4k"
Eligible for Scholarship
```

If the percentage is **85**:

```text id="d9y3pt"
Not Eligible for Scholarship
```

---

# Example 10: Bank Withdrawal

Banks should allow withdrawals only when sufficient balance is available.

```java id="j4s6kd"
double balance = 25000;

if (balance >= 1000) {
    System.out.println("Withdrawal Approved");
} else {
    System.out.println("Insufficient Balance");
}
```

This type of decision-making is used millions of times every day in banking software.

---

# Example 11: Email Verification

```java id="v8t5cw"
boolean emailVerified = true;

if (emailVerified) {
    System.out.println("Access Granted");
} else {
    System.out.println("Please Verify Your Email");
}
```

Output

```text id="5v8n0r"
Access Granted
```

---

# Example 12: Product Availability

```java id="y2m7hf"
int stock = 15;

if (stock > 0) {
    System.out.println("Product Available");
} else {
    System.out.println("Out of Stock");
}
```

---

# Example 13: Speed Monitoring

```java id="p6l9xa"
int speed = 95;

if (speed > 80) {
    System.out.println("Overspeed Warning");
} else {
    System.out.println("Speed is Within Limit");
}
```

---

# Example 14: Electricity Bill Discount

```java id="b4r1qn"
double billAmount = 6500;

if (billAmount >= 5000) {
    System.out.println("Discount Applied");
} else {
    System.out.println("No Discount");
}
```

---

# Real-World Applications

The `if-else` statement is used whenever software needs to make one of two possible decisions.

Some common examples include:

## ATM Machine

```text id="r8w2my"
If PIN is correct

↓

Allow Transaction

Else

↓

Display Invalid PIN
```

---

## Online Banking

```text id="c7p9le"
If balance is sufficient

↓

Transfer Money

Else

↓

Show Insufficient Balance
```

---

## E-Commerce Website

```text id="g5n2vu"
If coupon is valid

↓

Apply Discount

Else

↓

Continue with Original Price
```

---

## Login System

```text id="f1x7kd"
If credentials are correct

↓

Login Successful

Else

↓

Login Failed
```

---

## Hospital Management

```text id="m3q8yt"
If appointment is available

↓

Book Appointment

Else

↓

Display Next Available Slot
```

---

## College Management

```text id="h9v4pc"
If attendance >= 75%

↓

Allow Examination

Else

↓

Not Eligible
```

---

## Flight Reservation

```text id="k2z6rf"
If seats are available

↓

Book Ticket

Else

↓

Booking Failed
```

---

## Smart Home System

```text id="s4n8ja"
If motion detected

↓

Turn On Lights

Else

↓

Keep Lights Off
```

---

# Performance Considerations

A common question among beginners is:

> **Does using an `if-else` statement affect performance?**

For simple conditions, the answer is **No**.

The JVM evaluates the Boolean expression very efficiently.

For example:

```java id="u3j8cm"
if (age >= 18)
```

takes an insignificant amount of processing time.

However, performance can be affected when the condition performs expensive operations such as:

* Database queries
* File operations
* Network requests
* Complex method calls

Example:

```java id="q7k1wp"
if (isDatabaseConnected() && validateUser()) {
    // ...
} else {
    // ...
}
```

Here, the performance depends more on the methods being called than on the `if-else` statement itself.

---

# Common Beginner Mistakes

## Mistake 1: Using `=` Instead of `==`

Incorrect:

```java id="a6m4zn"
if (marks = 35)
```

Correct:

```java id="b9r7xt"
if (marks == 35)
```

Remember:

* `=` assigns a value.
* `==` compares two values.

---

## Mistake 2: Comparing Strings with `==`

Incorrect:

```java id="e2w5fk"
if (username == "admin")
```

Correct:

```java id="t5y8qn"
if (username.equals("admin"))
```

Always use `equals()` when comparing the contents of strings.

---

## Mistake 3: Forgetting Curly Braces

Incorrect:

```java id="n8x3lf"
if (marks >= 35)
    System.out.println("Pass");
else
    System.out.println("Fail");
```

Although valid for a single statement, this style becomes error-prone as the code grows.

Preferred:

```java id="j1v6dr"
if (marks >= 35) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

---

## Mistake 4: Writing Complex Conditions

Avoid writing conditions that are difficult to understand.

Instead of:

```java id="w4p9mq"
if ((age >= 18 && marks >= 35) || admin)
```

consider:

```java id="l8k2th"
boolean eligibleStudent = age >= 18 && marks >= 35;

if (eligibleStudent || admin) {
    // ...
}
```

Breaking complex logic into meaningful variables improves readability.

---

# Best Practices

## Keep Conditions Simple

A short, clear condition is easier to understand and maintain.

---

## Use Meaningful Variable Names

Prefer:

```java id="p7c4sv"
boolean isEligible
```

instead of:

```java id="g2f9xn"
boolean x
```

---

## Always Use Curly Braces

Even if there is only one statement, always include braces.

This prevents bugs when additional statements are added later.

---

## Avoid Duplicate Code

If the same code appears in both the `if` and `else` blocks, move it outside the `if-else` statement.

Example:

Instead of:

```java id="v5m8kd"
if (condition) {
    System.out.println("Processing...");
} else {
    System.out.println("Processing...");
}
```

Write:

```java id="k3r7fq"
System.out.println("Processing...");

if (condition) {
    // True branch
} else {
    // False branch
}
```

This makes the code cleaner and avoids unnecessary repetition.

---

## Write Readable Conditions

Instead of:

```java id="y6n2cp"
if (loggedIn == true)
```

prefer:

```java id="n4t8zm"
if (loggedIn)
```

The second version is shorter and more readable.

---

# Code Readability Matters

Professional developers spend much more time reading code than writing it.

Well-structured `if-else` statements make programs easier to:

* Understand
* Debug
* Test
* Maintain
* Extend

Before writing an `if-else` statement, ask yourself:

* Can this condition be simplified?
* Are the variable names meaningful?
* Will another developer understand this after six months?

If the answer is **Yes**, your code is likely well designed.

---

# Interview Questions

The following questions are commonly asked in Java interviews to test your understanding of the `if-else` statement.

---

## Beginner Level

### 1. What is an `if-else` statement?

**Answer:**

An `if-else` statement is a decision-making statement in Java that executes one of two blocks of code based on whether a Boolean condition evaluates to `true` or `false`.

---

### 2. What is the difference between `if` and `if-else`?

**Answer:**

| `if`                                              | `if-else`                                           |
| ------------------------------------------------- | --------------------------------------------------- |
| Executes only when the condition is true.         | Executes either the `if` block or the `else` block. |
| May execute no block when the condition is false. | Always executes exactly one block.                  |

---

### 3. Can an `else` block exist without an `if` block?

**Answer:**

No.

An `else` block must always be associated with an `if` statement.

---

### 4. How many blocks execute in an `if-else` statement?

**Answer:**

Exactly **one** block executes.

* If the condition is `true`, the `if` block executes.
* If the condition is `false`, the `else` block executes.

---

### 5. What type of value must the condition return?

**Answer:**

The condition must always evaluate to a **Boolean** value:

* `true`
* `false`

---

## Intermediate Level

### 6. What happens internally when the JVM encounters an `if-else` statement?

**Answer:**

The JVM:

1. Evaluates the Boolean condition.
2. Determines whether the result is `true` or `false`.
3. Executes only the selected block.
4. Skips the other block.
5. Continues execution after the `if-else`.

---

### 7. Does the `if-else` statement create new memory?

**Answer:**

No.

The `if-else` statement controls the flow of execution but does not allocate additional stack or heap memory by itself.

---

### 8. Why should `equals()` be used instead of `==` for `String` comparison?

**Answer:**

* `==` compares object references.
* `equals()` compares the actual contents of the strings.

Example:

```java id="l2w6fq"
username.equals("admin")
```

---

### 9. Can we omit curly braces in an `if-else` statement?

**Answer:**

Yes, if there is only one statement in each block.

However, using braces is considered a best practice because it improves readability and helps prevent bugs.

---

### 10. What is the biggest advantage of using an `if-else` statement?

**Answer:**

It guarantees that one of the two possible execution paths is always chosen, making programs more interactive and user-friendly.

---

## Advanced Level

### 11. Is `if-else` faster than `switch`?

**Answer:**

It depends on the problem.

* Use `if-else` for conditions involving ranges, logical operators, or complex expressions.
* Use `switch` when comparing a single variable against multiple constant values.

Modern JVM implementations optimize both effectively.

---

### 12. Can `if-else` statements be nested?

**Answer:**

Yes.

An `if-else` statement can contain another `if-else` statement.

This is known as a **Nested `if` Statement**, which will be covered in a later lesson.

---

### 13. What happens if both branches contain the same code?

**Answer:**

Move the common code outside the `if-else` block to avoid duplication and improve readability.

---

### 14. What are the most common beginner mistakes with `if-else`?

Some common mistakes include:

* Using `=` instead of `==`
* Forgetting curly braces
* Comparing strings using `==`
* Writing unnecessarily complex conditions
* Duplicating code in both branches

---

# Summary

Let's summarize what you've learned in this lesson.

* The `if-else` statement extends the capabilities of the `if` statement by handling both possible outcomes of a condition.
* A Boolean condition always evaluates to `true` or `false`.
* The JVM evaluates the condition only once.
* Exactly one block executes.
* The unused block is skipped automatically.
* Local variables remain in stack memory, while objects are stored in heap memory.
* The `if-else` statement itself does not allocate memory.
* Writing clear and readable conditions is an important software development skill.
* `if-else` is widely used in authentication systems, banking software, e-commerce platforms, games, and many other real-world applications.

Understanding the `if-else` statement prepares you for more advanced decision-making structures such as the `if-else-if` ladder, nested `if`, and `switch`.

---

# Practice Questions

## Beginner

1. Write a program to check whether a person is eligible to vote. Display an appropriate message in both cases.
2. Write a program to determine whether a number is even or odd.
3. Write a program to check whether a student has passed or failed using a pass mark of 35.
4. Write a program to determine whether a number is positive or negative.
5. Write a program to compare two numbers and display the greater one.

---

## Intermediate

6. Write a login validation program using `String.equals()`.
7. Create a program that checks whether a customer is eligible for a discount.
8. Write a program to determine whether stock is available before placing an order.
9. Create a program that displays a high-speed warning if the speed exceeds 80 km/h; otherwise, display that the speed is within the limit.
10. Write a program that checks whether a bank account has sufficient balance for withdrawal.

---

## Advanced

11. Build a simple ATM withdrawal validation program.
12. Create an electricity bill discount checker.
13. Design a student scholarship eligibility program.
14. Create a weather warning system.
15. Develop a smart door access program using a `boolean` variable.

---

# Mini Project

## Smart Movie Ticket Booking System

### Problem Statement

A movie theater allows entry only to people who are **18 years or older**.

Write a Java program that:

* Stores the user's age in a variable.
* Uses an `if-else` statement.
* Displays:

```text id="zw1xya"
Ticket Booked Successfully
```

if the age is **18 or above**.

Otherwise, display:

```text id="8adksw"
Booking Denied
Age Restriction Applies
```

### Sample Solution

```java id="pr2t4j"
public class MovieTicketBooking {

    public static void main(String[] args) {

        int age = 16;

        if (age >= 18) {
            System.out.println("Ticket Booked Successfully");
        } else {
            System.out.println("Booking Denied");
            System.out.println("Age Restriction Applies");
        }
    }
}
```

### Expected Output

```text id="v66kqo"
Booking Denied
Age Restriction Applies
```

---

# What's Next?

Congratulations!

You have successfully learned how to make decisions using the **`if-else` statement**.

You now understand:

* Why `if-else` exists
* How it differs from the `if` statement
* How the JVM executes it
* How to use it in real-world programs
* Common mistakes and best practices
* Practical applications of two-way decision making

In the next lesson, you will learn the **`if-else-if` Ladder**, which allows a program to choose from **multiple conditions** instead of just two possible outcomes.

This is useful for:

* Grade Calculation
* Income Tax Slabs
* Age Categories
* Menu Selection
* Reward Systems
* Multi-level Business Rules

By mastering the `if-else-if` ladder, you'll be able to build more sophisticated decision-making applications.

Happy Coding!
