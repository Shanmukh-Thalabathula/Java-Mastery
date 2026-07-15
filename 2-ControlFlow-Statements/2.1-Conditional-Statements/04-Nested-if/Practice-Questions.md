# Practice Questions - Nested `if` Statement

## Introduction

Nested `if` statements are used when one decision depends on another.

Unlike an `if-else-if` ladder, which selects one option from multiple possibilities, nested `if` statements perform **step-by-step validation**.

The exercises below progress from simple authentication programs to real-world multi-level validation systems.

### Guidelines

* Solve every problem without copying previous examples.
* Perform a dry run before executing the program.
* Test different combinations of input values.
* Use meaningful variable names.
* Properly indent nested blocks.
* Think carefully about whether each validation depends on the previous one.

---

# Beginner Level

### Question 1

Create an ATM authentication program.

Requirements:

* Check whether the ATM card is inserted.
* If inserted, verify the PIN.
* Display an appropriate message.

---

### Question 2

Create a login system.

Requirements:

* Verify the username.
* If the username is correct, verify the password.
* Display whether login is successful.

---

### Question 3

Create an employee verification system.

Requirements:

* Verify employee identity.
* If verified, check whether the employee is a manager.
* Display the appropriate access level.

---

### Question 4

Create a college admission program.

Requirements:

* Verify entrance exam qualification.
* If qualified, check whether the percentage is at least 75%.
* Display the admission result.

---

### Question 5

Create an online payment verification system.

Requirements:

* Verify whether the account is active.
* If active, check available balance.
* Display payment status.

---

### Question 6

Create a library membership system.

Requirements:

* Verify membership.
* If membership is valid, check book availability.
* Display borrowing status.

---

### Question 7

Create a hospital appointment system.

Requirements:

* Verify patient registration.
* If registered, verify doctor availability.
* Display appointment status.

---

### Question 8

Create a cinema booking system.

Requirements:

* Verify ticket availability.
* If available, verify payment.
* Display booking status.

---

### Question 9

Create an online course enrollment system.

Requirements:

* Verify account login.
* If logged in, verify course eligibility.
* Display enrollment status.

---

### Question 10

Create a digital wallet transaction program.

Requirements:

* Verify wallet activation.
* If active, verify sufficient balance.
* Display transaction result.

---

# Intermediate Level

### Question 11

Create a secure file access system.

Steps:

* Authenticate user.
* Verify permission.
* Open the file.

---

### Question 12

Create a company network login system.

Requirements:

* Verify employee credentials.
* If valid, verify VPN connection.
* Grant network access.

---

### Question 13

Create a passport verification system.

Requirements:

* Verify passport validity.
* If valid, verify visa status.
* Allow travel.

---

### Question 14

Create a warehouse inventory system.

Requirements:

* Verify product availability.
* If available, verify payment confirmation.
* Dispatch the product.

---

### Question 15

Create a scholarship approval system.

Requirements:

* Verify entrance qualification.
* If qualified, verify minimum percentage.
* Approve the scholarship.

---

### Question 16

Create an airport security system.

Requirements:

* Verify boarding pass.
* If valid, verify identity.
* Allow boarding.

---

### Question 17

Create a smart home access system.

Requirements:

* Verify fingerprint.
* If matched, verify security PIN.
* Unlock the door.

---

### Question 18

Create a cloud storage access system.

Requirements:

* Verify user login.
* If logged in, verify subscription.
* Allow access.

---

### Question 19

Create a medical insurance approval system.

Requirements:

* Verify policy.
* If active, verify claim eligibility.
* Approve the claim.

---

### Question 20

Create a university course registration system.

Requirements:

* Verify student registration.
* If registered, verify prerequisite completion.
* Enroll the student.

---

# Challenge Questions

### Question 21

Create a bank locker security system with three levels of verification.

---

### Question 22

Create a multi-factor authentication (MFA) system.

Use:

* Username
* Password
* OTP

---

### Question 23

Create an online shopping checkout system.

Use:

* Cart validation
* Payment verification
* Delivery confirmation

---

### Question 24

Create a government portal login.

Use:

* Aadhaar verification
* OTP verification
* Service approval

---

### Question 25

Create a cloud server deployment system.

Use:

* Authentication
* Authorization
* Resource availability

---

### Question 26

Create a hospital emergency admission system.

Use three levels of validation.

---

### Question 27

Create a secure research laboratory access system.

Use multiple security checkpoints.

---

### Question 28

Create a military base entry system.

Use three nested security checks.

---

### Question 29

Create a software license verification system.

Verify:

* License key
* Subscription
* Activation

---

### Question 30

Create a hotel reservation confirmation system.

Verify:

* Room availability
* Payment
* Customer identity

---

# Output Prediction

Predict the output before running the program.

---

### Question 31

```java
boolean cardInserted = true;
boolean pinVerified = false;

if (cardInserted) {

    if (pinVerified) {
        System.out.println("Transaction Allowed");
    }

}
```

---

### Question 32

```java
boolean loggedIn = false;
boolean isAdmin = true;

if (loggedIn) {

    if (isAdmin) {
        System.out.println("Admin Panel");
    }

}
```

---

### Question 33

```java
boolean examPassed = true;
int percentage = 72;

if (examPassed) {

    if (percentage >= 75) {
        System.out.println("Admission Granted");
    }

}
```

---

### Question 34

```java
boolean accountActive = true;
boolean balanceAvailable = true;

if (accountActive) {

    if (balanceAvailable) {
        System.out.println("Payment Successful");
    }

}
```

---

### Question 35

```java
boolean customerVerified = true;
boolean biometricVerified = false;

if (customerVerified) {

    if (biometricVerified) {
        System.out.println("Locker Opened");
    }

}
```

---

# Debugging Questions

Find and fix the errors.

---

### Question 36

```java
if (username.equals("admin"))

    if (password.equals("java123"))
        System.out.println("Login Successful");
```

Improve the formatting using braces for better readability.

---

### Question 37

```java
if (cardInserted) {

}

if (pinVerified) {

    System.out.println("Transaction Allowed");

}
```

Explain why these should be written as nested `if` statements.

---

### Question 38

```java
if (employeeVerified) {

    if (isManager) {

        if (departmentApproved) {

            if (securityClearance) {

                System.out.println("Access Granted");

            }

        }

    }

}
```

Suggest ways to improve readability if the nesting grows further.

---

### Question 39

```java
String username = "admin";

if (username == "admin") {

    System.out.println("Valid User");

}
```

Correct the String comparison.

---

### Question 40

```java
boolean accountActive = false;
boolean sufficientBalance = true;

if (accountActive) {

    if (sufficientBalance) {
        System.out.println("Payment Successful");
    }

}
```

Explain why the balance check is never executed.

---

# Mini Projects

## Project 1 - ATM Authentication

Create a complete ATM simulation.

Validation steps:

* Card inserted
* PIN verified
* Sufficient balance

Display appropriate messages at every stage.

---

## Project 2 - Secure Login System

Create a login application.

Requirements:

* Verify username
* Verify password
* Display login result

---

## Project 3 - Bank Locker Security

Design a secure bank locker access system.

Validation:

* Customer verification
* Biometric verification
* Locker ownership verification

Open the locker only after all validations succeed.

---

# Self-Assessment Checklist

After completing this lesson, you should be able to answer **Yes** to the following questions:

* Can I explain what a nested `if` statement is?
* Do I understand the difference between nested `if` and `if-else-if`?
* Can I identify situations that require dependent validation?
* Can I correctly write multi-level `if` statements?
* Can I explain how the JVM executes nested `if` statements?
* Can I predict the execution flow of nested conditions?
* Can I debug incorrectly structured nested logic?
* Can I build authentication and authorization systems?
* Can I decide when nested `if` is the appropriate solution?
* Am I ready to learn the `switch` statement?

If your answer is **Yes** to most of these questions, you are ready for the next lesson:

**05 - Switch Statement**
