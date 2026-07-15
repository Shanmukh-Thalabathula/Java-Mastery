# 04 - Nested if Statement

## Introduction

In the previous lessons, you learned three important decision-making statements in Java:

* `if`
* `if-else`
* `if-else-if`

Each of these statements helps a program make decisions.

However, some real-world problems require **multiple levels of decision-making**.

Sometimes, a second condition should be checked **only after** the first condition is satisfied.

For example:

* A user must first enter a valid username before the password is verified.
* An ATM must first verify the PIN before checking the account balance.
* A student must first pass the entrance examination before admission eligibility is checked.
* An employee must first authenticate before role-based access is granted.

In these situations, checking every condition independently is inefficient and may even produce incorrect results.

Java provides the **Nested `if` Statement** to solve these problems.

A nested `if` statement is simply an `if` statement placed inside another `if` statement.

The inner `if` executes **only when the outer `if` condition is true**.

This creates a hierarchy of decisions, where each step depends on the success of the previous step.

Nested `if` statements are widely used in authentication systems, banking software, security applications, online payments, and many other enterprise systems.

---

# Prerequisites

Before studying this lesson, you should understand:

* Variables
* Data Types
* Relational Operators
* Logical Operators
* Boolean Expressions
* `if` Statement
* `if-else` Statement
* `if-else-if` Ladder
* Program Execution Flow

---

# Learning Outcomes

After completing this lesson, you will be able to:

* Explain what a nested `if` statement is.
* Understand why nested `if` statements exist.
* Differentiate between nested `if` and `if-else-if`.
* Write Java programs with multiple levels of validation.
* Explain how the JVM executes nested `if` statements.
* Understand stack and heap memory during nested execution.
* Build authentication and verification systems.
* Avoid common beginner mistakes.

---

# Why Do Nested `if` Statements Exist?

Consider a simple ATM system.

Suppose a customer wants to withdraw money.

Before allowing the withdrawal, the ATM must verify several conditions.

1. Is the ATM card inserted?
2. Is the PIN correct?
3. Does the account have sufficient balance?

Notice something important.

The ATM should **not** check the PIN unless the card has been inserted.

Similarly, it should **not** check the balance unless the PIN is correct.

These decisions depend on each other.

This dependency makes nested `if` statements the ideal solution.

---

# The Problem with Independent `if` Statements

Consider this code.

```java
boolean cardInserted = false;
boolean pinVerified = true;

if (cardInserted) {
    System.out.println("Card Accepted");
}

if (pinVerified) {
    System.out.println("PIN Verified");
}
```

Output:

```text
PIN Verified
```

This output is incorrect.

Why?

The ATM verified the PIN even though no card was inserted.

The second condition should never have been checked.

---

# Solving the Problem with Nested `if`

```java
if (cardInserted) {

    System.out.println("Card Accepted");

    if (pinVerified) {
        System.out.println("PIN Verified");
    }

}
```

Now the second condition is evaluated **only** if the first condition succeeds.

This reflects how real ATM systems behave.

---

# Real-World Analogy

Imagine entering a secure office building.

Before entering the server room, several checks occur.

```text
Arrive at Office
        |
        v
Security ID Valid?
        |
   Yes  |  No
        |
        v
Enter Building
        |
        v
Fingerprint Verified?
        |
   Yes  |  No
        |
        v
Access Server Room
```

Notice that the fingerprint scanner is never used unless the security ID has already been verified.

This is exactly how nested `if` statements work.

---

# What is a Nested `if` Statement?

A **Nested `if` Statement** is an `if` statement placed inside another `if` statement.

The inner `if` executes **only if the outer `if` condition evaluates to `true`.**

This creates a sequence of dependent decisions.

Unlike the `if-else-if` ladder, which selects **one option from many**, nested `if` statements validate **one condition after another**.

---

# Nested `if` vs `if-else-if`

| Nested `if`                                                    | `if-else-if`                                           |
| -------------------------------------------------------------- | ------------------------------------------------------ |
| Decisions depend on previous decisions.                        | Chooses one option from many possibilities.            |
| Multiple validations.                                          | Multiple categories.                                   |
| Common in authentication systems.                              | Common in classification systems.                      |
| Inner condition executes only if the outer condition succeeds. | Conditions are checked sequentially until one matches. |

---

# Key Takeaways

* Nested `if` statements are used for **dependent decisions**.
* The inner `if` executes only when the outer `if` is true.
* They model real-world validation processes.
* They are commonly used in banking, security, authentication, and enterprise applications.
* They differ from `if-else-if`, which is designed for choosing among multiple categories.

---

# Syntax of a Nested `if` Statement

The general syntax of a nested `if` statement is:

```java
if (condition1) {

    // Executes when condition1 is true

    if (condition2) {

        // Executes only when both
        // condition1 and condition2 are true

    }

}
```

A nested `if` statement can contain:

* One inner `if`
* Multiple nested `if` statements
* Nested `if-else`
* Nested `if-else-if` ladders

There is no fixed limit to the nesting depth, although deep nesting should generally be avoided because it reduces readability.

---

# Understanding the Syntax

Let's understand each part.

```java
if (cardInserted) {

    if (pinVerified) {

        System.out.println("Access Granted");

    }

}
```

The execution process is:

1. Check whether the card is inserted.
2. If the card is not inserted, stop immediately.
3. If the card is inserted, continue to the next validation.
4. Check whether the PIN is correct.
5. If both conditions are true, grant access.

Notice that the second condition **depends entirely on the first one**.

---

# Step-by-Step Execution

Consider the following program.

```java
boolean cardInserted = true;
boolean pinVerified = true;

if (cardInserted) {

    System.out.println("Card Accepted");

    if (pinVerified) {

        System.out.println("PIN Verified");
        System.out.println("Transaction Allowed");

    }

}

System.out.println("Program Finished.");
```

---

## Step 1

Variables are created.

```text
cardInserted = true

pinVerified = true
```

---

## Step 2

The JVM evaluates the outer `if`.

```java
cardInserted
```

becomes

```text
true
```

Therefore,

```text
Enter Outer if Block
```

---

## Step 3

The JVM now reaches the inner `if`.

```java
pinVerified
```

becomes

```text
true
```

Therefore,

```text
Enter Inner if Block
```

---

## Step 4

Execute

```text
PIN Verified

Transaction Allowed
```

---

## Step 5

Continue execution.

```text
Program Finished.
```

---

# Execution Flow

```text
             Start
               |
               v
     cardInserted == true ?
          /            \
       No              Yes
       |                |
       |                v
       |         pinVerified == true ?
       |             /            \
       |          No              Yes
       |          |                |
       |          |                v
       |          |       Transaction Allowed
       |          |                |
       +----------+----------------+
                  |
                  v
                 End
```

Notice that the inner condition is reached **only** if the outer condition succeeds.

---

# Flowchart

```text
              +----------------------+
              |        Start         |
              +----------+-----------+
                         |
                         v
             +-------------------------+
             | Check Outer Condition   |
             +-----------+-------------+
                         |
                 +-------+-------+
                 |               |
               False           True
                 |               |
                 |               v
                 |      +----------------------+
                 |      | Check Inner Condition|
                 |      +----------+-----------+
                 |                 |
                 |         +-------+-------+
                 |         |               |
                 |       False           True
                 |         |               |
                 |         |               v
                 |         |      Execute Inner Block
                 |         |               |
                 +---------+---------------+
                           |
                           v
                          End
```

---

# Rules of Nested `if`

## Rule 1: The Outer `if` Executes First

The JVM **always** evaluates the outer `if` before reaching the inner `if`.

Example:

```java
if (cardInserted) {

    if (pinVerified) {

    }

}
```

The inner `if` cannot execute before the outer one.

---

## Rule 2: The Inner `if` Depends on the Outer `if`

If the outer condition is false,

the JVM skips the entire nested block.

Example:

```java
if (false) {

    if (true) {

        // Never Executes

    }

}
```

---

## Rule 3: Inner Conditions May Have Their Own `else`

Example:

```java
if (cardInserted) {

    if (pinVerified) {

        System.out.println("Access Granted");

    } else {

        System.out.println("Invalid PIN");

    }

}
```

Nested structures can contain complete decision-making statements.

---

## Rule 4: Nesting Can Continue

Example:

```java
if (condition1) {

    if (condition2) {

        if (condition3) {

        }

    }

}
```

Although valid, excessive nesting makes code difficult to read.

---

# How the JVM Executes Nested `if`

Internally, the JVM performs the following steps:

1. Evaluate the outer condition.
2. If the outer condition is false, skip the entire nested block.
3. If the outer condition is true, enter the outer block.
4. Evaluate the inner condition.
5. If the inner condition is true, execute its block.
6. Continue execution after the nested structure.

Unlike an `if-else-if` ladder, nested `if` statements do **not** search for one matching branch.

Instead, they follow a hierarchy of dependent validations.

---

# Internal Execution Example

```java
boolean loggedIn = true;
boolean isAdmin = false;

if (loggedIn) {

    if (isAdmin) {

        System.out.println("Administrator Access");

    }

}
```

Internal execution:

```text
loggedIn

↓

true

↓

Enter Outer Block

↓

isAdmin

↓

false

↓

Skip Inner Block

↓

Program Continues
```

The program entered the outer block because the user was logged in.

However, administrator access was denied because the second condition was false.

---

# Stack Memory During Execution

Example:

```java
boolean loggedIn = true;
boolean isAdmin = false;
```

Stack Memory

```text
+-------------------------------+
|            main()             |
|-------------------------------|
| loggedIn = true               |
| isAdmin = false               |
+-------------------------------+
```

The JVM reads these values from the stack while evaluating each condition.

Nested `if` statements themselves do not allocate additional memory.

---

# Heap Memory During Execution

If objects are involved:

```java
String username = "admin";
```

Memory representation:

```text
Stack Memory                  Heap Memory

+----------------------+      +----------------------+
| username ----------+ |----->| "admin"             |
+----------------------+      +----------------------+
```

The variable stores a reference in the stack.

The actual `String` object resides in heap memory.

The nested `if` only evaluates conditions—it does not create heap objects.

---

# Important Observation

Think of nested `if` statements as **security checkpoints**.

Each checkpoint must be cleared before moving to the next.

```text
Checkpoint 1

↓

Passed?

↓

Yes

↓

Checkpoint 2

↓

Passed?

↓

Yes

↓

Checkpoint 3
```

If any checkpoint fails,

the remaining checkpoints are never reached.

This is the defining characteristic of nested `if` statements.

---

# Key Takeaways

* The JVM always evaluates the outer `if` first.
* The inner `if` executes only when the outer condition is true.
* Nested `if` statements model dependent decisions.
* The structure does not allocate additional stack or heap memory.
* Excessive nesting can reduce readability.
* Nested `if` is best suited for authentication, authorization, banking, payment processing, and multi-step validation systems.

---

# Your First Nested `if` Program

Let's begin with a simple authentication example.

```java
public class BasicNestedIfExample {

    public static void main(String[] args) {

        boolean cardInserted = true;
        boolean pinVerified = true;

        if (cardInserted) {

            System.out.println("Card Accepted");

            if (pinVerified) {
                System.out.println("PIN Verified");
                System.out.println("Transaction Allowed");
            }

        }

        System.out.println("Program Finished.");
    }
}
```

### Output

```text
Card Accepted
PIN Verified
Transaction Allowed
Program Finished.
```

---

# Understanding the Program

The program performs two validations.

1. Is the card inserted?
2. Is the PIN correct?

The second validation happens **only if** the first validation succeeds.

This dependency is the key idea behind nested `if` statements.

---

# Step-by-Step Execution

## Step 1

Variables are created.

```text
cardInserted = true

pinVerified = true
```

---

## Step 2

The JVM evaluates the outer condition.

```java
cardInserted
```

↓

```text
true
```

The program enters the outer block.

---

## Step 3

The JVM reaches the inner condition.

```java
pinVerified
```

↓

```text
true
```

The program enters the inner block.

---

## Step 4

The JVM executes:

```text
PIN Verified

Transaction Allowed
```

---

## Step 5

Continue execution.

```text
Program Finished.
```

---

# Dry Run

| Step | Condition           | Result |
| ---- | ------------------- | ------ |
| 1    | `cardInserted`      | True   |
| 2    | Enter outer block   | Yes    |
| 3    | `pinVerified`       | True   |
| 4    | Enter inner block   | Yes    |
| 5    | Transaction Allowed | Yes    |

---

# Visual Execution

```text
          Card Inserted?
              |
        +-----+------+
        |            |
      No            Yes
        |            |
        |       PIN Verified?
        |        +----+----+
        |        |         |
        |      No         Yes
        |        |         |
        |        |   Transaction Allowed
        |        |         |
        +--------+---------+
                 |
                 v
                End
```

---

# Example 2: Login System

```java
String username = "admin";
String password = "java123";

if (username.equals("admin")) {

    System.out.println("Username Verified");

    if (password.equals("java123")) {
        System.out.println("Login Successful");
    }

}
```

### Output

```text
Username Verified
Login Successful
```

### Why use nested `if`?

There is no point checking the password if the username itself is incorrect.

The password validation depends on successful username validation.

---

# Example 3: Employee Access Control

```java
boolean employeeVerified = true;
boolean isManager = true;

if (employeeVerified) {

    System.out.println("Employee Verified");

    if (isManager) {
        System.out.println("Manager Access Granted");
    }

}
```

### Output

```text
Employee Verified
Manager Access Granted
```

This models a common enterprise authorization system.

---

# Example 4: College Admission

```java
boolean entranceExamPassed = true;
int percentage = 88;

if (entranceExamPassed) {

    if (percentage >= 75) {
        System.out.println("Admission Granted");
    }

}
```

### Output

```text
Admission Granted
```

The student's percentage is checked **only after** confirming they passed the entrance exam.

---

# Example 5: Online Payment Verification

```java
boolean accountVerified = true;
boolean sufficientBalance = true;

if (accountVerified) {

    if (sufficientBalance) {
        System.out.println("Payment Successful");
    }

}
```

### Output

```text
Payment Successful
```

This is similar to how online banking and payment gateways validate transactions.

---

# Nested `if` vs `if-else-if`

Many beginners confuse these two concepts.

## Nested `if`

Used when decisions **depend on each other**.

Example:

```text
Card Inserted?

↓

PIN Verified?

↓

Balance Available?

↓

Withdraw Money
```

Every step depends on the previous one.

---

## `if-else-if`

Used when selecting **one option from many**.

Example:

```text
Marks

↓

90+

↓

Grade A

Otherwise

↓

75+

↓

Grade B

Otherwise

↓

60+

↓

Grade C
```

Only one category is selected.

---

# Common Execution Pattern

Every nested `if` follows this structure.

```text
Outer Condition

↓

True?

↓

Yes

↓

Inner Condition

↓

True?

↓

Execute Inner Block

↓

Continue Program
```

If the outer condition is false,

the inner condition is never evaluated.

---

# Why Nested `if` is Important

Imagine a bank locker.

To open it:

1. Verify customer identity.
2. Verify biometric authentication.
3. Verify locker ownership.
4. Open the locker.

Checking locker ownership before confirming the customer's identity would be incorrect.

Each validation depends on the previous validation.

Nested `if` statements naturally model this type of workflow.

---

# Common Mistake

Incorrect approach:

```java
if (cardInserted) {
    System.out.println("Card Accepted");
}

if (pinVerified) {
    System.out.println("PIN Verified");
}
```

Problem:

If `cardInserted` is `false` but `pinVerified` is `true`, the PIN is still verified.

This produces an unrealistic workflow.

Correct approach:

```java
if (cardInserted) {

    if (pinVerified) {
        System.out.println("Transaction Allowed");
    }

}
```

The second validation occurs only when the first validation succeeds.

---

# Key Takeaways

* Nested `if` statements perform **dependent validations**.
* The outer condition is always evaluated first.
* The inner condition executes only if the outer condition is true.
* Nested `if` statements accurately model real-world authentication and verification systems.
* They are commonly used in banking, login systems, access control, online payments, and enterprise software.
* If your logic depends on the success of a previous check, a nested `if` is often the right choice.

---

# Intermediate Examples

Now let's explore more practical examples where nested `if` statements are the most suitable choice.

These examples involve **multiple dependent validations**, where one check should happen only after another succeeds.

---

# Example 6: Bank Locker Access

```java
boolean customerVerified = true;
boolean biometricVerified = true;

if (customerVerified) {

    System.out.println("Customer Verified");

    if (biometricVerified) {
        System.out.println("Locker Access Granted");
    }

}
```

### Output

```text
Customer Verified
Locker Access Granted
```

The biometric scan is performed only after customer verification.

---

# Example 7: Online Examination Portal

```java
boolean loggedIn = true;
boolean examStarted = true;

if (loggedIn) {

    if (examStarted) {
        System.out.println("Exam Screen Opened");
    }

}
```

### Output

```text
Exam Screen Opened
```

A student cannot access the exam unless they are logged in.

---

# Example 8: Employee Attendance System

```java
boolean employeePresent = true;
boolean biometricMatched = true;

if (employeePresent) {

    if (biometricMatched) {
        System.out.println("Attendance Recorded");
    }

}
```

### Output

```text
Attendance Recorded
```

Attendance is recorded only after identity verification.

---

# Example 9: Online Shopping Checkout

```java
boolean cartNotEmpty = true;
boolean paymentSuccessful = true;

if (cartNotEmpty) {

    if (paymentSuccessful) {
        System.out.println("Order Placed Successfully");
    }

}
```

### Output

```text
Order Placed Successfully
```

Payment processing depends on the shopping cart containing items.

---

# Example 10: Secure File Access

```java
boolean userAuthenticated = true;
boolean hasPermission = true;

if (userAuthenticated) {

    if (hasPermission) {
        System.out.println("File Opened");
    }

}
```

### Output

```text
File Opened
```

Authorization is checked only after authentication.

---

# Real-World Applications

Nested `if` statements are commonly used whenever software performs **multi-step validation**.

## Banking Systems

* ATM authentication
* PIN verification
* Fund transfer approval
* Loan processing

---

## Authentication Systems

* Username verification
* Password validation
* Multi-factor authentication (MFA)
* OTP verification

---

## Enterprise Applications

* Employee authentication
* Role-based access control
* Resource authorization
* Security clearance

---

## E-Commerce Platforms

* Shopping cart validation
* Payment verification
* Coupon validation
* Order confirmation

---

## Hospital Management Systems

* Patient registration
* Insurance verification
* Doctor availability
* Appointment confirmation

---

## Government Portals

* Identity verification
* Document validation
* Eligibility checking
* Service approval

---

## Education Systems

* Entrance exam verification
* Percentage validation
* Admission approval
* Course enrollment

---

## Cybersecurity

* Login authentication
* Permission checking
* Session validation
* Secure resource access

---

# Performance Considerations

Nested `if` statements are generally efficient because the JVM avoids unnecessary work.

Example:

```java
if (userAuthenticated) {

    if (hasPermission) {
        // Secure operation
    }

}
```

If `userAuthenticated` is `false`, the JVM never evaluates `hasPermission`.

This saves unnecessary processing.

However, performance improvements should never come at the cost of code clarity.

Readable and maintainable code is more valuable than tiny performance gains.

---

# Common Beginner Mistakes

## Mistake 1: Using Independent `if` Statements

Incorrect:

```java
if (loggedIn) {
    System.out.println("Logged In");
}

if (isAdmin) {
    System.out.println("Admin Access");
}
```

Problem:

The second condition executes even when the first one fails.

Correct:

```java
if (loggedIn) {

    if (isAdmin) {
        System.out.println("Admin Access");
    }

}
```

---

## Mistake 2: Excessive Nesting

Poor example:

```java
if (condition1) {

    if (condition2) {

        if (condition3) {

            if (condition4) {

                // Deep nesting

            }

        }

    }

}
```

Deep nesting makes code difficult to understand.

If nesting becomes excessive, consider breaking the logic into methods or redesigning the program.

---

## Mistake 3: Forgetting the Dependency

Ask yourself:

> "Should this condition be checked only after the previous one succeeds?"

If the answer is **Yes**, nested `if` is probably appropriate.

If the answer is **No**, another control structure may be a better choice.

---

## Mistake 4: Confusing Nested `if` with `if-else-if`

Remember:

Nested `if`

```text
Step 1

↓

Step 2

↓

Step 3
```

Dependent validation.

`if-else-if`

```text
Option A

or

Option B

or

Option C
```

Multiple categories.

---

# Best Practices

## Keep Nesting Shallow

One or two levels of nesting are usually easy to understand.

Avoid deeply nested structures whenever possible.

---

## Use Meaningful Variable Names

Good:

```java
boolean accountVerified;
```

Poor:

```java
boolean a;
```

Clear names make nested logic easier to follow.

---

## Add Comments for Each Validation

Example:

```java
// Verify customer identity
if (customerVerified) {

    // Verify biometric scan
    if (biometricVerified) {

        System.out.println("Access Granted");

    }

}
```

This improves readability.

---

## Keep Each Condition Focused

Each `if` should verify one logical requirement.

Avoid combining unrelated validations into a single condition.

---

## Reduce Duplication

If multiple nested branches perform the same action, move common code outside the nested structure when appropriate.

---

# Choosing the Right Decision-Making Statement

| Situation                                         | Recommended Statement |
| ------------------------------------------------- | --------------------- |
| Execute code only when a condition is true        | `if`                  |
| Choose between two outcomes                       | `if-else`             |
| Choose one option from many                       | `if-else-if`          |
| Perform dependent validations                     | Nested `if`           |
| Compare one variable against many constant values | `switch`              |

Selecting the appropriate control structure makes programs easier to understand and maintain.

---

# Code Readability Matters

Professional developers value readable code.

When writing nested `if` statements, another developer should quickly understand:

* What is being validated first?
* Why does the second check depend on the first?
* Can the validation order be changed?
* Does each level have a clear purpose?

If those questions are easy to answer, your nested `if` structure is likely well designed.

---

# Interview Questions

The following questions are commonly asked in Java interviews to evaluate your understanding of nested `if` statements.

---

## Beginner Level

### 1. What is a nested `if` statement?

**Answer:**

A nested `if` statement is an `if` statement placed inside another `if` statement.

The inner `if` executes only when the outer `if` condition evaluates to `true`.

---

### 2. Why do nested `if` statements exist?

**Answer:**

Nested `if` statements are used when one decision depends on another.

Examples include:

* ATM authentication
* Login systems
* Payment verification
* Access control

---

### 3. How does a nested `if` differ from an `if-else-if` ladder?

**Answer:**

| Nested `if`                                    | `if-else-if`                            |
| ---------------------------------------------- | --------------------------------------- |
| Used for dependent decisions                   | Used for selecting one option from many |
| Inner condition depends on the outer condition | Conditions are checked sequentially     |
| Common in authentication                       | Common in classification                |

---

### 4. Does the inner `if` execute when the outer `if` is false?

**Answer:**

No.

If the outer condition evaluates to `false`, the JVM skips the entire nested block.

---

### 5. Can a nested `if` contain another nested `if`?

**Answer:**

Yes.

Java allows multiple levels of nesting, although excessive nesting should be avoided because it reduces readability.

---

## Intermediate Level

### 6. Does a nested `if` create additional memory?

**Answer:**

No.

A nested `if` controls execution flow but does not allocate additional stack or heap memory by itself.

---

### 7. Can the inner `if` contain an `else` block?

**Answer:**

Yes.

Example:

```java
if (loggedIn) {

    if (isAdmin) {
        System.out.println("Admin Access");
    } else {
        System.out.println("Standard User");
    }

}
```

---

### 8. What happens if the outer condition is false?

**Answer:**

The JVM skips the inner `if` completely and continues execution after the nested structure.

---

### 9. When should you avoid deep nesting?

**Answer:**

When nested levels become difficult to read or maintain.

In such cases, consider:

* Extracting logic into methods
* Using guard clauses
* Simplifying the program design

---

### 10. Can nested `if` statements be combined with other control structures?

**Answer:**

Yes.

Nested `if` statements can contain:

* `if-else`
* `if-else-if`
* `switch`
* loops
* method calls

---

## Advanced Level

### 11. Why are nested `if` statements common in security systems?

**Answer:**

Security systems typically perform validations in stages.

For example:

1. Verify username.
2. Verify password.
3. Verify OTP.
4. Grant access.

Each validation depends on the previous one.

---

### 12. Is nested `if` always the best solution?

**Answer:**

No.

Choose the control structure based on the problem:

* Independent conditions → `if`
* Two outcomes → `if-else`
* Multiple categories → `if-else-if`
* Dependent validations → Nested `if`
* Many constant values → `switch`

---

### 13. What is the biggest disadvantage of excessive nesting?

**Answer:**

Deep nesting reduces readability and makes programs harder to debug and maintain.

---

### 14. What are common beginner mistakes?

Common mistakes include:

* Using independent `if` statements instead of nesting
* Excessive nesting
* Confusing nested `if` with `if-else-if`
* Poor indentation
* Unclear variable names
* Forgetting that the inner `if` depends on the outer `if`

---

# Summary

Let's summarize what you've learned.

* A nested `if` statement places one `if` statement inside another.
* The inner `if` executes only if the outer condition is `true`.
* Nested `if` statements are designed for dependent validations.
* The JVM evaluates the outer condition before the inner condition.
* They are widely used in authentication, authorization, banking, online payments, and enterprise software.
* Good indentation and meaningful variable names make nested code easier to understand.
* Excessive nesting should be avoided when possible.

You now understand four major Java decision-making structures:

* `if`
* `if-else`
* `if-else-if`
* Nested `if`

---

# Practice Questions

## Beginner

1. Create an ATM authentication program that checks whether a card is inserted before verifying the PIN.
2. Create a login system that validates the username before checking the password.
3. Build an employee access system that verifies employee identity before checking managerial privileges.
4. Create a college admission program that verifies entrance exam qualification before checking minimum percentage.
5. Create an online payment system that verifies account status before checking available balance.

---

## Intermediate

6. Build a bank locker access system using two levels of verification.
7. Create a hospital patient verification system.
8. Develop an online examination login system.
9. Create a secure file access program with authentication and permission checks.
10. Build a library borrowing system that verifies membership before checking book availability.

---

## Advanced

11. Design a multi-step authentication system using three levels of nested `if`.
12. Create a company network access program with multiple security checks.
13. Build a digital wallet transaction verification system.
14. Create a university course registration system with prerequisite validation.
15. Design an airport security clearance simulation.

---

# Mini Project

## Secure ATM Transaction System

### Problem Statement

Create a Java program that performs the following validations:

1. Check whether the ATM card is inserted.
2. If the card is inserted, verify the PIN.
3. If the PIN is correct, check whether sufficient balance is available.
4. If all validations succeed, display:

```text
Cash Withdrawn Successfully
```

Otherwise, display an appropriate message at the point where validation fails.

### Requirements

* Use nested `if` statements.
* Store all values in variables.
* Display meaningful messages at every step.
* Test different combinations of inputs.

---

# What's Next?

Congratulations!

You have successfully learned how to perform **dependent decision-making** using nested `if` statements.

You now understand:

* Why nested `if` statements exist.
* How the JVM executes nested conditions.
* The difference between nested `if` and `if-else-if`.
* Real-world authentication and validation workflows.
* Common mistakes and best practices.

In the next lesson, you will learn the **Switch Statement**.

The `switch` statement is useful when comparing a **single variable** against many constant values.

It is commonly used for:

* Menu-driven applications
* Calculator programs
* Day and month selection
* Command processing
* Game menu systems

You will also learn why `switch` is often cleaner and more readable than long `if-else-if` ladders when comparing discrete constant values.

Happy Coding!
