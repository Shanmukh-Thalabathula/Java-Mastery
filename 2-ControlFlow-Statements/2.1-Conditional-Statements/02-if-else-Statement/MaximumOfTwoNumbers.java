
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 02 - if-else Statement
 * File        : MaximumOfTwoNumbers.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program compares two numbers and displays the greater number
 * using the if-else statement.
 *
 * Since there are only two possible outcomes:
 * - The first number is greater.
 * - The second number is greater or both are equal.
 *
 * Note:
 * A separate check for equal numbers will be covered later
 * using the if-else-if ladder.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to compare two variables.
 * ✔ Understand the '>' (greater than) operator.
 * ✔ Observe how the if-else statement selects one execution path.
 * ✔ Learn a common interview programming problem.
 */

public class MaximumOfTwoNumbers {

    public static void main(String[] args) {

        // Store two numbers
        int firstNumber = 45;
        int secondNumber = 72;

        // Display both numbers
        System.out.println("First Number  : " + firstNumber);
        System.out.println("Second Number : " + secondNumber);

        /*
         * Compare the two numbers.
         *
         * If the first number is greater,
         * display the first number.
         *
         * Otherwise,
         * display the second number.
         */
        if (firstNumber > secondNumber) {
            System.out.println(firstNumber + " is the Greater Number.");
        } else {
            System.out.println(secondNumber + " is the Greater Number.");
        }

        // Executes after either the if or else block
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

First Number  : 45
Second Number : 72
72 is the Greater Number.
Program Finished.

============================================================================
How the Condition Works
============================================================================

Condition:

firstNumber > secondNumber

↓

45 > 72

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
firstNumber = 45
secondNumber = 72

Step 2:
Evaluate

45 > 72

↓

false

Step 3:
Skip the if block.

Step 4:
Enter the else block.

Print:

72 is the Greater Number.

Step 5:
Print:

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+--------------------------------------+
|               main()                 |
|--------------------------------------|
| firstNumber  = 45                    |
| secondNumber = 72                    |
+--------------------------------------+

The JVM reads the values of both variables
from Stack Memory.

It evaluates:

45 > 72

Since the result is false,
the else block executes.

============================================================================
Try It Yourself
============================================================================

Change the values to:

firstNumber = 90
secondNumber = 25

firstNumber = 60
secondNumber = 60

Questions:

1. Which number is displayed when the first number is larger?

2. What happens when both numbers are equal?

3. Why does this lesson not handle the equality case separately?

============================================================================
Real-World Applications
============================================================================

Comparing two values is useful in:

• Finding the highest score
• Comparing salaries
• Selecting the fastest vehicle
• Comparing product prices
• Identifying the larger file size
• Choosing the better offer
• Performance analysis

============================================================================
Key Takeaway
============================================================================

The if-else statement is ideal when comparing
two values.

If the first number is greater,
the if block executes.

Otherwise,
the else block executes.

Handling three possible outcomes
(first greater, second greater, equal)
requires an if-else-if ladder,
which will be covered in the next lesson.
*/
