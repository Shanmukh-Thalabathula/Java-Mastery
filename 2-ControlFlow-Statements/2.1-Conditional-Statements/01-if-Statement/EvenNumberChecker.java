
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 01 - if Statement
 * File        : EvenNumberChecker.java
 * ============================================================================
 *
 * Description:
 * ------------
 * This program checks whether a number is even using the 'if' statement.
 *
 * A number is even if it is perfectly divisible by 2.
 *
 * The modulus (%) operator returns the remainder after division.
 *
 * If the remainder is 0, the number is even.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to use the modulus (%) operator.
 * ✔ Understand the equality operator (==).
 * ✔ Learn how Boolean expressions work.
 * ✔ Apply the if statement in a practical example.
 */

public class EvenNumberChecker {

    public static void main(String[] args) {

        // Store a number
        int number = 18;

        // Display the entered number
        System.out.println("Number : " + number);

        /*
         * Check whether the number is even.
         *
         * number % 2 gives the remainder.
         *
         * If the remainder is 0,
         * the number is even.
         */
        if (number % 2 == 0) {
            System.out.println(number + " is an Even Number.");
        }

        // Executes regardless of the condition
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Number : 18
18 is an Even Number.
Program Finished.

============================================================================
Understanding the Modulus (%) Operator
============================================================================

18 % 2

↓

18 ÷ 2 = 9

↓

Remainder = 0

↓

0 == 0

↓

true

Since the condition is true,
the if block executes.

============================================================================
Dry Run
============================================================================

Step 1:
number = 18

Step 2:
Evaluate

number % 2 == 0

↓

18 % 2

↓

0

↓

0 == 0

↓

true

Step 3:
Enter the if block.

Print:

18 is an Even Number.

Step 4:
Exit the if block.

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
| number = 18                  |
+------------------------------+

The JVM reads the value of 'number'
from Stack Memory.

It calculates:

18 % 2

Then compares the result with 0.

No new memory is created by the if statement.

============================================================================
Try It Yourself
============================================================================

Change the value of number to:

20
21
35
100
101

Observe the output.

Question:

Which numbers execute the if block?

============================================================================
Real-World Applications
============================================================================

Checking even numbers is useful in:

• Mathematical algorithms
• Array index validation
• Data processing
• Game development
• Cryptography
• Competitive programming
• Interview coding problems

============================================================================
Key Takeaway
============================================================================

The modulus (%) operator returns the remainder
after division.

If a number is perfectly divisible by 2,
its remainder is 0.

The condition:

number % 2 == 0

evaluates to either:

true
or
false

The if statement executes its block only when
the result is true.
*/