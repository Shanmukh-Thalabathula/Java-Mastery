
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 01 - if Statement
 * File        : PositiveNumber.java
 * ============================================================================
 *
 * Description:
 * ------------
 * This program checks whether a number is positive using the 'if' statement.
 *
 * A positive number is any number greater than zero.
 *
 * The program evaluates the condition:
 *
 *      number > 0
 *
 * If the condition is true, the message is displayed.
 * Otherwise, the program simply ends because there is no else block.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to compare numbers using the '>' operator.
 * ✔ Understand Boolean expressions.
 * ✔ Observe program flow when the condition is true.
 * ✔ Understand that the if block executes only for true conditions.
 */

public class PositiveNumber {

    public static void main(String[] args) {

        // Store a number
        int number = 25;

        // Display the number
        System.out.println("Number : " + number);

        /*
         * Check whether the number is greater than zero.
         *
         * If true, the message inside the if block will execute.
         */
        if (number > 0) {
            System.out.println(number + " is a Positive Number.");
        }

        // Executes regardless of the condition
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Number : 25
25 is a Positive Number.
Program Finished.

============================================================================
Dry Run
============================================================================

Step 1:
number = 25

Step 2:
Evaluate condition

25 > 0

Result:
true

Step 3:
Enter the if block

Print:
25 is a Positive Number.

Step 4:
Exit the if block

Step 5:
Print:
Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+-----------------------------+
|         main()              |
|-----------------------------|
| number = 25                 |
+-----------------------------+

The JVM reads the value stored in the variable 'number'
and evaluates the condition.

No additional memory is created by the if statement.

============================================================================
Try It Yourself
============================================================================

Change the value of number to:

0

-5

100

Observe how the output changes.

============================================================================
Key Takeaway
============================================================================

The if statement checks whether the condition is true.

If the condition is false, the entire block is skipped,
and the program continues executing the remaining statements.
*/
