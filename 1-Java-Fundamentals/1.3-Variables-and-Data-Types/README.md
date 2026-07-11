# 1.3 Variables and Data Types

## What are Variables?

Imagine you have a box.

You can put something inside it.

You can remove it.

You can replace it.

A **variable** works exactly like that box.

It is a named memory location used to store data.

Example:

```java
int age = 21;
```

Here,

- age → Variable name
- int → Data type
- 21 → Value

---

# Why Do Variables Exist?

Programs work with data.

Examples:

- User name
- Password
- Marks
- Bank balance
- Temperature
- Product price

Instead of writing values everywhere, we store them in variables.

Without variables:

```java
System.out.println(21);
```

With variables:

```java
int age = 21;
System.out.println(age);
```

Much easier to understand.

---

# How Variables Work Internally

When JVM executes

```java
int age = 21;
```

It performs these steps.

1. Reads the data type.
2. Allocates memory.
3. Stores value.
4. Associates memory with variable name.

Example

```
Stack Memory

age
 │
 ▼
21
```

Primitive variables directly store their values.

Objects work differently.

```
Stack

person
 │
 ▼

Heap

Person Object
```

Primitive types store actual values.

Reference types store addresses.

---

# Variable Declaration

Only declaring

```java
int age;
```

Memory is reserved.

No value assigned.

---

# Variable Initialization

```java
int age = 21;
```

Now variable contains data.

---

# Variable Assignment

```java
age = 25;
```

Old value is replaced.

---

# Variable Naming Rules

Allowed

```java
studentName
_marks
salary2
$price
```

Not allowed

```java
2age
student-name
class
```

---

# Java Naming Conventions

Variables use camelCase.

Good

```java
firstName
studentAge
totalMarks
```

Bad

```java
firstname
FIRSTNAME
First_Name
```

---

# Data Types

Every variable has a type.

The type decides

- memory size
- range
- operations
- default value

Java has two categories.

## Primitive Types

- byte
- short
- int
- long
- float
- double
- char
- boolean

## Non-Primitive Types

- String
- Arrays
- Classes
- Interfaces
- Enums
- Records

---

# Primitive Data Types

| Type | Size | Example |
|------|------|----------|
| byte | 1 byte | 100 |
| short | 2 bytes | 20000 |
| int | 4 bytes | 100000 |
| long | 8 bytes | 999999999L |
| float | 4 bytes | 12.5F |
| double | 8 bytes | 12.567 |
| char | 2 bytes | 'A' |
| boolean | JVM dependent | true |

---

# Memory Representation

Example

```java
int number = 25;
```

Memory

```
number

25
```

Primitive variables directly contain values.

---

# Non Primitive Types

Example

```java
String name = "John";
```

Memory

```
Stack

name
 │
 ▼

Heap

"John"
```

---

# Primitive vs Non Primitive

| Primitive | Non Primitive |
|------------|---------------|
| Stores value | Stores address |
| Fixed size | Variable size |
| Faster | Slightly slower |
| Cannot call methods | Can call methods |

---

# Literals

Literal means fixed value.

Examples

```java
100
'A'
true
12.5
"Hello"
```

---

# Numeric Literals

```java
100
100L
15.5F
15.5
```

---

# Character Literal

```java
'A'
'B'
```

---

# Boolean Literal

```java
true
false
```

---

# String Literal

```java
"Java"
```

---

# Type Casting

Converting one data type into another.

## Implicit Casting

Smaller to larger.

```java
int number = 10;
double d = number;
```

Automatic.

---

## Explicit Casting

Larger to smaller.

```java
double value = 19.8;
int number = (int)value;
```

Output

```
19
```

Fraction is removed.

---

# Type Promotion

When different data types participate in an expression, Java automatically promotes smaller types.

Example

```java
byte a = 10;
byte b = 20;

int result = a + b;
```

Result becomes int.

Why?

JVM performs arithmetic using int.

---

# var Keyword (Java 10)

Instead of

```java
String name = "John";
```

You can write

```java
var name = "John";
```

Compiler automatically detects the type.

Limitations

- Only local variables
- Must initialize immediately

---

# final Keyword

Makes variable constant.

```java
final double PI = 3.14159;
```

Cannot change later.

---

# Variable Scope

## Local Variable

Inside method.

```java
void show(){
    int age = 20;
}
```

---

## Instance Variable

Belongs to object.

```java
class Student{
    int age;
}
```

---

## Static Variable

Shared by all objects.

```java
class Student{
    static int count;
}
```

Only one copy exists.

---

# Common Mistakes

Using variables before initialization

```java
int x;
System.out.println(x);
```

Compilation error.

---

Wrong data type

```java
int price = 19.5;
```

Should use

```java
double
```

---

Using reserved keywords

```java
int class;
```

Invalid.

---

# Best Practices

✔ Use meaningful names

✔ Use camelCase

✔ Initialize variables

✔ Use final whenever possible

✔ Choose smallest suitable data type

---

# Interview Questions

### What is a variable?

### Difference between declaration and initialization?

### Primitive vs Non Primitive?

### Why is String non-primitive?

### Why is byte + byte = int?

### Difference between float and double?

### What is implicit casting?

### What is explicit casting?

### What is type promotion?

### What is variable scope?

### Difference between local, instance and static variables?

### Why should constants use final?

---

# Summary

In this chapter you learned

- Variables
- Memory allocation
- Primitive types
- Non primitive types
- Literals
- Type casting
- Type promotion
- var keyword
- final keyword
- Variable scope

These concepts are the foundation of every Java program.