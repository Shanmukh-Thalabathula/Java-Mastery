
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 02 - if-else Statement
 * File        : PositiveNegativeChecker.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program checks whether a number is positive or negative
 * using the if-else statement.
 *
 * For simplicity:
 * - Numbers greater than or equal to 0 are treated as Positive.
 * - Numbers less than 0 are treated as Negative.
 *
 * Note:
 * A separate check for zero will be covered in the
 * "if-else-if Ladder" lesson.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to compare numbers with zero.
 * ✔ Understand two-way decision making.
 * ✔ Observe how only one block executes.
 * ✔ Learn another practical application of the if-else statement.
 */

public class PositiveNegativeChecker {

    public static void main(String[] args) {

        // Store a number
        int number = -15;

        // Display the number
        System.out.println("Number : " + number);

        /*
         * Check whether the number is positive.
         *
         * If the number is greater than or equal to 0,
         * it is considered positive.
         *
         * Otherwise,
         * it is negative.
         */
        if (number >= 0) {
            System.out.println(number + " is a Positive Number.");
        } else {
            System.out.println(number + " is a Negative Number.");
        }

        // Executes after either the if or else block
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Number : -15
-15 is a Negative Number.
Program Finished.

============================================================================
How the Condition Works
============================================================================

Condition:

number >= 0

↓

-15 >= 0

↓

false

↓

Skip the if block

↓

Execute the else block

============================================================================
Dry Run
============================================================================

Step 1:
number = -15

Step 2:
Evaluate

-15 >= 0

↓

false

Step 3:
Skip the if block.

Step 4:
Enter the else block.

Print:

-15 is a Negative Number.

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
| number = -15                 |
+------------------------------+

The JVM reads the value of 'number'
from Stack Memory.

It evaluates:

-15 >= 0

Since the result is false,
the else block executes.

============================================================================
Try It Yourself
============================================================================

Change the value of number to:

25
0
-50
100
-1

Questions:

1. What happens when the number is 0?

2. Why is 0 treated as Positive in this example?

3. Which lesson will classify Positive, Negative, and Zero separately?

============================================================================
Real-World Applications
============================================================================

Positive and negative number checks are useful in:

• Banking Applications (Credit/Debit)
• Profit and Loss Analysis
• Temperature Monitoring
• Financial Reporting
• Sensor Data Processing
• Scientific Calculations
• Data Analytics

============================================================================
Key Takeaway
============================================================================

The if-else statement is useful when a value
can belong to one of two categories.

In this example:

If the number is greater than or equal to 0,
it is treated as Positive.

Otherwise,
it is Negative.

A three-way classification
(Positive, Negative, Zero)
will be introduced in the next lesson
using the if-else-if ladder.
*/
