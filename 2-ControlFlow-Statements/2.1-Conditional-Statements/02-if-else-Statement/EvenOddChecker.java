
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 02 - if-else Statement
 * File        : EvenOddChecker.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program checks whether a number is even or odd using the
 * if-else statement.
 *
 * A number is:
 * - Even if it is perfectly divisible by 2.
 * - Odd if it is not perfectly divisible by 2.
 *
 * The modulus (%) operator returns the remainder after division.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to use the modulus (%) operator.
 * ✔ Understand the equality operator (==).
 * ✔ Learn how if-else handles both possible outcomes.
 * ✔ Observe the execution flow of a two-way decision.
 */

public class EvenOddChecker {

    public static void main(String[] args) {

        // Store a number
        int number = 27;

        // Display the entered number
        System.out.println("Number : " + number);

        /*
         * Check whether the number is even.
         *
         * If the remainder after dividing by 2 is 0,
         * the number is even.
         *
         * Otherwise,
         * the number is odd.
         */
        if (number % 2 == 0) {
            System.out.println(number + " is an Even Number.");
        } else {
            System.out.println(number + " is an Odd Number.");
        }

        // Executes after either the if or else block
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Number : 27
27 is an Odd Number.
Program Finished.

============================================================================
How the Condition Works
============================================================================

Condition:

number % 2 == 0

↓

27 % 2

↓

1

↓

1 == 0

↓

false

↓

Execute the else block

============================================================================
Dry Run
============================================================================

Step 1:
number = 27

Step 2:
Evaluate

27 % 2

↓

1

↓

1 == 0

↓

false

Step 3:
Skip the if block.

Step 4:
Enter the else block.

Print:

27 is an Odd Number.

Step 5:
Print:

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+------------------------------+
|          main()              |
|------------------------------|
| number = 27                  |
+------------------------------+

The JVM reads the value of 'number'
from Stack Memory.

It performs:

27 % 2

↓

1

Then compares:

1 == 0

↓

false

Since the condition is false,
the else block executes.

============================================================================
Try It Yourself
============================================================================

Change the value of number to:

18
20
35
100
101

Questions:

1. Which values produce "Even Number"?

2. Which values produce "Odd Number"?

3. What is the remainder of 35 % 2?

============================================================================
Real-World Applications
============================================================================

Even and odd number checks are useful in:

• Mathematical algorithms
• Array index processing
• Data validation
• Game development
• Cryptography
• Competitive programming
• Coding interviews

============================================================================
Key Takeaway
============================================================================

The modulus (%) operator returns the remainder
after division.

If the remainder is 0,
the number is even.

Otherwise,
the number is odd.

The if-else statement ensures that exactly one
message is displayed for every number.
*/