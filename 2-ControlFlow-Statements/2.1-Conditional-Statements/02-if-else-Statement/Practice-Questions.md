# Practice Questions - if-else Statement

## Introduction

The best way to master the `if-else` statement is by solving problems.

The following exercises are arranged from beginner to advanced so that you can gradually improve your programming and problem-solving skills.

### Guidelines

* Solve each question without looking at any solution.
* Dry run your program before executing it.
* Test your program with multiple input values.
* Use only the concepts learned so far.
* Do **not** use `if-else-if`, `switch`, loops, or methods unless specifically mentioned.

---

# Beginner Level

### Question 1

Write a Java program to check whether a person is eligible to vote.

Display:

* `"Eligible to Vote"` if age is 18 or above.
* `"Not Eligible to Vote"` otherwise.

---

### Question 2

Write a Java program to check whether a number is even or odd.

---

### Question 3

Write a Java program to check whether a student has passed or failed.

Passing marks: **35**

---

### Question 4

Write a Java program to determine whether a number is positive or negative.

For this exercise, treat **0 as Positive**.

---

### Question 5

Write a Java program to compare two numbers and display the greater number.

---

### Question 6

Write a Java program to check whether a customer is eligible for a discount.

Condition:

Purchase amount ≥ ₹10,000

---

### Question 7

Write a Java program to display:

* `"Login Successful"`
* `"Invalid Username"`

using the `equals()` method.

---

### Question 8

Write a Java program that checks whether a bank account has at least ₹1000.

Display:

* `"Withdrawal Approved"`
* `"Insufficient Balance"`

---

### Question 9

Write a Java program that checks whether the temperature is above 40°C.

Display an appropriate message.

---

### Question 10

Write a Java program that checks whether stock is available.

Use an integer variable named `stock`.

---

# Intermediate Level

### Question 11

Write a program that checks whether a customer qualifies for free shipping.

Condition:

Order amount ≥ ₹999

---

### Question 12

Write a program that checks whether an employee is eligible for a yearly bonus.

Condition:

Years of service ≥ 5

---

### Question 13

Write a program that checks whether a user has verified their email.

Use a `boolean` variable.

---

### Question 14

Write a program that displays:

* `"Battery Low"`
* `"Battery Level Normal"`

using a battery percentage.

---

### Question 15

Write a program that checks whether a student is eligible for a scholarship.

Condition:

Percentage ≥ 90

---

### Question 16

Write a Java program that checks whether a vehicle is overspeeding.

Condition:

Speed > 80 km/h

---

### Question 17

Write a Java program to determine whether an exam score qualifies for a certificate.

Condition:

Score ≥ 75

---

### Question 18

Write a Java program that checks whether a movie ticket can be booked.

Condition:

Age ≥ 18

---

### Question 19

Write a Java program that checks whether a mobile phone qualifies for an exchange offer.

Condition:

Phone age ≤ 3 years

---

### Question 20

Write a Java program that checks whether an internet connection is available.

Use a `boolean` variable.

---

# Challenge Questions

### Question 21

Write a program that checks whether a customer is eligible for premium membership.

Condition:

Total purchases ≥ ₹50,000

---

### Question 22

Create a program that determines whether a flight booking can be confirmed.

Condition:

Seats available > 0

---

### Question 23

Write a program that checks whether a cricket player has scored a half-century.

Condition:

Runs ≥ 50

---

### Question 24

Write a program that determines whether a student can attend a laboratory session.

Condition:

Attendance ≥ 75%

---

### Question 25

Write a Java program that determines whether a server is overloaded.

Condition:

CPU usage > 90%

---

### Question 26

Write a program that checks whether rainfall exceeds 150 mm.

---

### Question 27

Write a program that checks whether a customer is eligible for cashback.

Condition:

Purchase amount ≥ ₹5000

---

### Question 28

Write a Java program to determine whether a train ticket can be confirmed.

Condition:

Waiting list = 0

---

### Question 29

Write a Java program that determines whether a smart door should unlock.

Condition:

Fingerprint Verified = true

---

### Question 30

Write a Java program that checks whether a laptop battery should enter power-saving mode.

Condition:

Battery percentage < 20

---

# Output Prediction

Predict the output without executing the program.

---

### Question 31

```java
int age = 16;

if (age >= 18) {
    System.out.println("Eligible");
} else {
    System.out.println("Not Eligible");
}
```

---

### Question 32

```java
int number = 18;

if (number % 2 == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

---

### Question 33

```java
String username = "Admin";

if (username.equals("admin")) {
    System.out.println("Success");
} else {
    System.out.println("Failed");
}
```

---

### Question 34

```java
double amount = 15000;

if (amount >= 10000) {
    System.out.println("Discount");
} else {
    System.out.println("No Discount");
}
```

---

### Question 35

```java
boolean connected = false;

if (connected) {
    System.out.println("Connected");
} else {
    System.out.println("Disconnected");
}
```

---

# Debugging Questions

Find and fix the errors.

---

### Question 36

```java
if (marks = 35) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

---

### Question 37

```java
String username = "admin";

if (username == "admin") {
    System.out.println("Login");
} else {
    System.out.println("Invalid");
}
```

---

### Question 38

```java
if age >= 18 {
    System.out.println("Adult");
} else {
    System.out.println("Minor");
}
```

---

### Question 39

```java
if (10) {
    System.out.println("Hello");
} else {
    System.out.println("World");
}
```

---

### Question 40

```java
if (marks >= 35)
    System.out.println("Pass");
else
    System.out.println("Fail");
System.out.println("Exam Finished");
```

Explain why using braces is still considered a best practice even though this code is valid.

---

# Mini Projects

## Project 1 - ATM Withdrawal System

Create a program that checks whether a customer has enough balance to withdraw money.

### Requirements

* Store account balance in a variable.
* Minimum required balance: ₹1000.
* Display:

  * `"Withdrawal Approved"`
  * `"Insufficient Balance"`

---

## Project 2 - Online Shopping Discount

Create a shopping application.

### Requirements

* Store purchase amount.
* If purchase amount is at least ₹10,000:

  * Display `"Discount Applied"`
* Otherwise:

  * Display `"No Discount"`

---

## Project 3 - Student Result System

Create a program that determines whether a student has passed or failed.

Passing marks: **35**

---

# Self-Assessment Checklist

After completing this lesson, you should be able to answer **Yes** to the following questions:

* Can I write an `if-else` statement correctly?
* Do I understand the difference between `if` and `if-else`?
* Can I explain why exactly one block executes?
* Can I compare numbers using relational operators?
* Can I compare strings using `equals()`?
* Can I dry run an `if-else` program?
* Can I predict program output before execution?
* Can I debug common `if-else` mistakes?
* Can I solve real-world decision-making problems?
* Am I ready to learn the `if-else-if` ladder?

If your answer is **Yes** to most of these questions, you are ready for the next lesson:

**03 - if-else-if Ladder**
