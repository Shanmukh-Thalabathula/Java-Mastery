# Arithmetic Operators

## What are Arithmetic Operators?

Arithmetic operators are symbols that allow Java to perform mathematical calculations on numbers.

Imagine you have two numbers:

```
10 and 5
```

Without operators, Java wouldn't know whether you want to add them, subtract them, multiply them, or divide them.

Operators tell Java exactly what action to perform.

---

## Why do we need them?

Suppose you're creating a banking application.

A customer deposits ₹5000.

Current Balance = ₹10000

Without the `+` operator, Java cannot calculate:

```
10000 + 5000
```

Every calculation in Java relies on arithmetic operators.

Examples include:

- Banking software
- Shopping carts
- Games (score calculation)
- Scientific calculators
- Physics simulations
- AI and Machine Learning

---

## How Java Executes `a + b`

```java
int a = 10;
int b = 20;

int sum = a + b;
```

### Step 1

JVM creates memory.

```
Stack Memory

a  → 10
b  → 20
sum → ?
```

### Step 2

The CPU loads both values.

```
10
20
```

### Step 3

The CPU performs addition.

```
10 + 20 = 30
```

### Step 4

The result is stored.

```
Stack Memory

a → 10
b → 20
sum → 30
```

Notice that **`a` and `b` are unchanged**. Java creates a new value and stores it in `sum`.

---

## Addition Operator (+)

### Syntax

```java
result = a + b;
```

### Example

```java
int x = 15;
int y = 5;

System.out.println(x + y);
```

Output

```
20
```

---

## Integer Division

Many beginners expect:

```
5 / 2 = 2.5
```

But Java prints:

```
2
```

Why?

Because both operands are integers.

Java removes the decimal part.

Example:

```java
System.out.println(5 / 2);
```

Output

```
2
```

To get the decimal result:

```java
System.out.println(5.0 / 2);
```

Output

```
2.5
```

This happens because Java performs **type promotion**, converting the integer to a `double`.