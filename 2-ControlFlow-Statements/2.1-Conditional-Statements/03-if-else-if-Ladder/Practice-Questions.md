# Practice Questions - if-else-if Ladder

## Introduction

The `if-else-if` ladder is one of the most important decision-making structures in Java.

It is used whenever a program must choose **one option from multiple possible outcomes**.

The exercises below are arranged from beginner to advanced to help you build confidence step by step.

### Guidelines

* Solve every problem without looking at previous examples.
* Dry run the program before executing it.
* Test your solution with multiple input values.
* Use meaningful variable names.
* Arrange overlapping conditions in the correct order.
* Use only the concepts learned so far.

---

# Beginner Level

### Question 1

Create a grade calculator.

|    Marks | Grade   |
| -------: | :------ |
|   90–100 | Grade A |
|    75–89 | Grade B |
|    60–74 | Grade C |
|    35–59 | Grade D |
| Below 35 | Fail    |

---

### Question 2

Classify a person's age.

* Below 13 → Child
* 13–19 → Teenager
* 20–59 → Adult
* 60 and above → Senior Citizen

---

### Question 3

Classify temperature.

* Below 15°C → Cold
* 15–25°C → Pleasant
* 26–35°C → Warm
* Above 35°C → Very Hot

---

### Question 4

Create a traffic signal simulator.

* Red → Stop
* Yellow → Get Ready
* Green → Go
* Otherwise → Invalid Signal

---

### Question 5

Create an internet signal strength classifier.

* Excellent
* Good
* Weak
* No Signal

---

### Question 6

Create a battery level indicator.

* Above 80% → Excellent
* 51–80% → Good
* 21–50% → Low
* 20% or below → Critical

---

### Question 7

Create a customer membership classifier.

* Platinum
* Gold
* Silver
* Regular

---

### Question 8

Create a movie ticket category system.

* Child
* Adult
* Senior Citizen

---

### Question 9

Create a rainfall classification program.

* Light
* Moderate
* Heavy
* Very Heavy

---

### Question 10

Create an employee performance rating system.

* Excellent
* Good
* Average
* Needs Improvement

---

# Intermediate Level

### Question 11

Create an income tax slab calculator.

Use four tax slabs.

---

### Question 12

Create a shopping discount system.

Provide four discount levels.

---

### Question 13

Create a shipping charge calculator.

Different shipping charges should apply for different order amounts.

---

### Question 14

Create a fuel efficiency rating system.

Classify mileage into four categories.

---

### Question 15

Create a hospital patient priority classifier.

Categories:

* Critical
* High
* Medium
* Low

---

### Question 16

Create a weather alert system.

Possible alerts:

* Normal
* Warning
* Severe
* Emergency

---

### Question 17

Create a salary bonus classifier.

Provide four bonus levels.

---

### Question 18

Create a university scholarship system.

Classify students according to percentage.

---

### Question 19

Create a hotel room pricing category.

Different room prices should belong to different categories.

---

### Question 20

Create a customer loyalty reward system.

Reward customers based on yearly purchases.

---

# Challenge Questions

### Question 21

Create a smart irrigation controller.

Classify soil moisture into multiple levels.

---

### Question 22

Create a CPU temperature monitor.

Display:

* Cool
* Normal
* Hot
* Critical

---

### Question 23

Create a stock market recommendation.

Possible outputs:

* Strong Buy
* Buy
* Hold
* Sell

---

### Question 24

Create a loan eligibility classifier.

Use four income ranges.

---

### Question 25

Create a credit score evaluator.

Possible categories:

* Excellent
* Good
* Fair
* Poor

---

### Question 26

Create a cloud storage plan selector.

Plans:

* Free
* Basic
* Premium
* Enterprise

---

### Question 27

Create a smart parking fee calculator.

Use multiple parking duration ranges.

---

### Question 28

Create a marathon timing classifier.

Categories:

* Elite
* Professional
* Amateur
* Beginner

---

### Question 29

Create a mobile data usage classifier.

Display:

* Low Usage
* Medium Usage
* High Usage
* Excessive Usage

---

### Question 30

Create a delivery priority system.

Classify deliveries based on urgency.

---

# Output Prediction

Predict the output without executing the program.

---

### Question 31

```java
int marks = 92;

if (marks >= 90) {
    System.out.println("Grade A");
} else if (marks >= 75) {
    System.out.println("Grade B");
} else {
    System.out.println("Fail");
}
```

---

### Question 32

```java
int age = 65;

if (age < 13) {
    System.out.println("Child");
} else if (age < 20) {
    System.out.println("Teenager");
} else if (age < 60) {
    System.out.println("Adult");
} else {
    System.out.println("Senior Citizen");
}
```

---

### Question 33

```java
String signal = "Green";

if (signal.equals("Red")) {
    System.out.println("Stop");
} else if (signal.equals("Yellow")) {
    System.out.println("Ready");
} else if (signal.equals("Green")) {
    System.out.println("Go");
} else {
    System.out.println("Invalid");
}
```

---

### Question 34

```java
double amount = 22000;

if (amount >= 20000) {
    System.out.println("30%");
} else if (amount >= 10000) {
    System.out.println("20%");
} else {
    System.out.println("No Discount");
}
```

---

### Question 35

```java
int temperature = 12;

if (temperature < 15) {
    System.out.println("Cold");
} else if (temperature <= 25) {
    System.out.println("Pleasant");
} else {
    System.out.println("Hot");
}
```

---

# Debugging Questions

Find and fix the errors.

---

### Question 36

```java
if (marks >= 35) {
    System.out.println("Pass");
} else if (marks >= 90) {
    System.out.println("Distinction");
}
```

Explain why the order of conditions is incorrect.

---

### Question 37

```java
String signal = "Red";

if (signal == "Red") {
    System.out.println("Stop");
}
```

Correct the String comparison.

---

### Question 38

```java
if (age < 18)
    System.out.println("Minor");
else if
    (age < 60)
    System.out.println("Adult");
```

Improve the formatting and readability.

---

### Question 39

```java
if (score >= 50) {
    System.out.println("Pass");
}
else if (score >= 80) {
    System.out.println("Excellent");
}
```

Explain why the second condition is unreachable for scores of 80 or more.

---

### Question 40

```java
if (choice == 1) {
    System.out.println("Deposit");
} else if (choice == 2) {
    System.out.println("Withdraw");
} else if (choice == 3) {
    System.out.println("Balance");
}
```

What improvement can be made to handle unexpected menu choices?

---

# Mini Projects

## Project 1 - Student Report Card

Create a complete grade classification system.

Requirements:

* Accept marks.
* Display Grade A, B, C, D, or Fail.
* Test with multiple values.

---

## Project 2 - Smart ATM Menu

Create a menu-driven ATM application.

Menu:

* Check Balance
* Deposit
* Withdraw
* Exit
* Invalid Choice

Use an `if-else-if` ladder.

---

## Project 3 - Online Shopping Rewards

Create a shopping application.

Different purchase amounts should receive:

* Platinum Discount
* Gold Discount
* Silver Discount
* No Discount

---

# Self-Assessment Checklist

After completing this lesson, you should be able to answer **Yes** to the following questions:

* Can I write an `if-else-if` ladder correctly?
* Do I understand why condition order matters?
* Can I classify values into multiple ranges?
* Can I compare both numbers and strings?
* Can I predict which branch the JVM will execute?
* Can I explain why only one branch executes?
* Can I debug incorrectly ordered conditions?
* Can I solve real-world classification problems?
* Can I decide when to use `if`, `if-else`, or `if-else-if`?
* Am I ready to learn Nested `if` statements?

If your answer is **Yes** to most of these questions, you are ready for the next lesson:

**04 - Nested if Statement**
