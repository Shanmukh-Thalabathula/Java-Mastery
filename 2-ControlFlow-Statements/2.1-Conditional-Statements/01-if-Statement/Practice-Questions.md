# Practice Questions - if Statement

## Introduction

Practice is the key to mastering the `if` statement.

The following questions are organized into different difficulty levels so that you can gradually improve your problem-solving skills.

**Guidelines:**

* Solve the questions without looking at the solutions.
* Write your own test cases.
* Dry run your program before executing it.
* Try different input values.
* Remember that this lesson uses **only the `if` statement**. Do not use `if-else`, `switch`, or loops unless the question specifically asks for them in later chapters.

---

# Beginner Level

### Question 1

Write a Java program to check whether a number is positive.

---

### Question 2

Write a Java program to check whether a person is eligible to vote.

Eligibility age: **18 years or above**.

---

### Question 3

Write a Java program to display a message if a student's marks are greater than or equal to **35**.

---

### Question 4

Write a Java program to check whether a number is even.

---

### Question 5

Write a Java program to check whether a number is divisible by **5**.

---

### Question 6

Write a Java program to display a warning if the temperature is greater than **40°C**.

---

### Question 7

Write a Java program to display a message if a customer's bill amount is greater than **₹5000**.

---

### Question 8

Write a Java program to display **"Perfect Score!"** if the marks are exactly **100**.

---

### Question 9

Write a Java program to display **"Adult"** if a person's age is **21 or above**.

---

### Question 10

Write a Java program to display **"Eligible for Scholarship"** if the percentage is **90 or above**.

---

# Intermediate Level

### Question 11

Write a program to check whether the entered username is **"admin"** using the `equals()` method.

---

### Question 12

Write a program to display **"Stock Available"** if the stock quantity is greater than **0**.

---

### Question 13

Write a program to display **"Withdrawal Allowed"** if the account balance is at least **₹1000**.

---

### Question 14

Write a program to display **"High Speed Warning"** if the vehicle speed exceeds **80 km/h**.

---

### Question 15

Write a program to display **"Access Granted"** if a user has verified their email.

(Hint: Use a `boolean` variable.)

---

### Question 16

Write a program that prints **"Discount Applied"** when the purchase amount is greater than **₹10,000**.

---

### Question 17

Write a program that displays **"Bonus Awarded"** if an employee has completed **5 or more years** in the company.

---

### Question 18

Write a program that displays **"Gold Member"** if a customer has more than **1000 reward points**.

---

### Question 19

Write a program to display **"Battery Low"** if the battery percentage is below **20**.

---

### Question 20

Write a program that displays **"Storage Almost Full"** if available storage is less than **5 GB**.

---

# Challenge Questions

These questions require a little more thinking.

### Question 21

Check whether a number is divisible by both **2** and **5**.

---

### Question 22

Display **"Century"** if a batsman's score reaches **100**.

---

### Question 23

Display **"Topper Candidate"** if marks are greater than or equal to **95**.

---

### Question 24

Write a program that displays **"Emergency Alert"** if the temperature exceeds **50°C**.

---

### Question 25

Display **"Server Overloaded"** if CPU usage exceeds **90%**.

---

### Question 26

Write a program that displays **"Rain Alert"** if rainfall exceeds **150 mm**.

---

### Question 27

Display **"Critical Memory Usage"** if RAM usage exceeds **95%**.

---

### Question 28

Display **"Free Shipping Available"** if the order amount exceeds **₹999**.

---

### Question 29

Write a program to display **"Premium User"** if the subscription is active.

(Hint: Use a `boolean` variable.)

---

### Question 30

Write a program to display **"Eligible for Interview"** if the CGPA is **8.5 or above**.

---

# Output Prediction

Predict the output without executing the program.

---

### Question 31

```java
int age = 20;

if (age >= 18) {
    System.out.println("Adult");
}

System.out.println("Done");
```

---

### Question 32

```java
int number = 15;

if (number % 2 == 0) {
    System.out.println("Even");
}

System.out.println("Finished");
```

---

### Question 33

```java
String username = "admin";

if (username.equals("admin")) {
    System.out.println("Login Successful");
}
```

---

### Question 34

```java
int marks = 30;

if (marks >= 35) {
    System.out.println("Pass");
}

System.out.println("Exam Completed");
```

---

### Question 35

```java
boolean verified = true;

if (verified) {
    System.out.println("Access Granted");
}
```

---

# Debugging Questions

Find and fix the mistakes.

---

### Question 36

```java
if (age = 18) {
    System.out.println("Eligible");
}
```

---

### Question 37

```java
String name = "John";

if (name == "John") {
    System.out.println("Matched");
}
```

---

### Question 38

```java
if (marks > 35)
    System.out.println("Pass");
    System.out.println("Congratulations");
```

---

### Question 39

```java
if (10)
{
    System.out.println("Hello");
}
```

---

### Question 40

```java
int age = 20;

if age >= 18 {
    System.out.println("Adult");
}
```

---

# Mini Projects

## Project 1 - Smart Door Access

Create a program that opens a smart door only if a person has a valid access card.

**Requirements:**

* Use a `boolean` variable.
* Use only an `if` statement.
* Display `"Door Opened"` when access is granted.

---

## Project 2 - Weather Alert System

Create a program that displays a weather warning if the temperature exceeds **45°C**.

---

# Self-Assessment Checklist

After completing this lesson, you should be able to answer **Yes** to the following questions:

* Can I write an `if` statement correctly?
* Do I understand Boolean expressions?
* Can I use relational operators with `if`?
* Can I use logical operators in conditions?
* Do I know the difference between `==` and `equals()`?
* Can I predict the execution flow of an `if` statement?
* Do I understand variable scope inside an `if` block?
* Can I solve beginner-level decision-making problems?
* Can I dry run my program before execution?
* Am I ready to learn the `if-else` statement?

If your answer is **Yes** to most of these questions, you are ready for the next lesson:

**02 - if-else Statement**
