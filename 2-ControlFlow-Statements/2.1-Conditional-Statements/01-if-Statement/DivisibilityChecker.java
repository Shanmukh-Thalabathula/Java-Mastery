
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 01 - if Statement
 * File        : DivisibilityChecker.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program checks whether a number is divisible by 5.
 *
 * A number is divisible by 5 if the remainder after dividing by 5 is 0.
 *
 * The modulus (%) operator is used to calculate the remainder.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand the modulus (%) operator.
 * ✔ Learn how to check divisibility.
 * ✔ Use the equality operator (==) inside an if statement.
 * ✔ Understand Boolean evaluation in arithmetic expressions.
 */

public class DivisibilityChecker {

    public static void main(String[] args) {

        // Store a number
        int number = 40;

        // Display the number
        System.out.println("Number : " + number);

        /*
         * Check whether the number is divisible by 5.
         *
         * If the remainder is 0,
         * the number is divisible by 5.
         */
        if (number % 5 == 0) {
            System.out.println(number + " is divisible by 5.");
        }

        // Executes regardless of the condition
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Number : 40
40 is divisible by 5.
Program Finished.

============================================================================
How the Condition Works
============================================================================

Condition:

number % 5 == 0

↓

40 % 5

↓

0

↓

0 == 0

↓

true

↓

Execute the if block

============================================================================
Dry Run
============================================================================

Step 1:
number = 40

Step 2:
Evaluate

40 % 5

↓

0

↓

0 == 0

↓

true

Step 3:
Enter the if block.

Print:

40 is divisible by 5.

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
| number = 40                  |
+------------------------------+

The JVM reads the value of 'number'
from Stack Memory.

It performs:

40 % 5

↓

0

Then compares:

0 == 0

↓

true

============================================================================
Try It Yourself
============================================================================

Change the value of number to:

25
30
42
53
100

Questions:

1. Which numbers are divisible by 5?
2. Which numbers skip the if block?
3. What remainder is produced by 42 % 5?

============================================================================
Real-World Applications
============================================================================

Divisibility checks are commonly used in:

• Mathematical calculations
• Billing systems
• Number validation
• Competitive programming
• Data processing
• Interview coding problems
• Algorithm design

============================================================================
Key Takeaway
============================================================================

The modulus (%) operator returns the remainder after division.

If the remainder is 0, the number is perfectly divisible
by the divisor.

The condition:

number % 5 == 0

returns either:

true
or
false

The if statement executes its block only when
the condition is true.
*/

