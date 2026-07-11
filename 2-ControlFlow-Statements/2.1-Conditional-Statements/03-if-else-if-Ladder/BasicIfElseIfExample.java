
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 03 - if-else-if Ladder
 * File        : BasicIfElseIfExample.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program demonstrates the basic usage of the if-else-if ladder.
 *
 * The if-else-if ladder is used when a program needs to choose
 * one option from multiple possible conditions.
 *
 * In this example, a student's marks are classified into:
 *
 * • Distinction
 * • First Class
 * • Pass
 * • Fail
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand the syntax of the if-else-if ladder.
 * ✔ Learn how the JVM evaluates conditions sequentially.
 * ✔ Observe that exactly one block executes.
 * ✔ Understand why the order of conditions is important.
 */

public class BasicIfElseIfExample {

    public static void main(String[] args) {

        // Store the student's marks
        int marks = 82;

        // Display the marks
        System.out.println("Marks : " + marks);

        /*
         * Check the student's result.
         *
         * The JVM evaluates conditions
         * from top to bottom.
         *
         * As soon as one condition becomes true,
         * its block executes and the remaining
         * conditions are skipped.
         */
        if (marks >= 90) {
            System.out.println("Result : Distinction");
        } else if (marks >= 75) {
            System.out.println("Result : First Class");
        } else if (marks >= 35) {
            System.out.println("Result : Pass");
        } else {
            System.out.println("Result : Fail");
        }

        // Executes after the ladder finishes
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Marks : 82
Result : First Class
Program Finished.

============================================================================
How the if-else-if Ladder Works
============================================================================

Condition 1:

marks >= 90

↓

82 >= 90

↓

false

↓

Move to next condition

------------------------------------------------------------

Condition 2:

marks >= 75

↓

82 >= 75

↓

true

↓

Execute:

Result : First Class

↓

Skip remaining conditions

============================================================================
Dry Run
============================================================================

Step 1:
marks = 82

Step 2:
Evaluate

82 >= 90

↓

false

Step 3:
Evaluate

82 >= 75

↓

true

Step 4:
Print:

Result : First Class

Step 5:
Skip:

marks >= 35

else

Step 6:
Print:

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+------------------------------+
|          main()              |
|------------------------------|
| marks = 82                   |
+------------------------------+

The JVM reads 'marks' from Stack Memory.

It checks each condition one by one
until it finds the first true condition.

No additional memory is created
by the if-else-if ladder itself.

============================================================================
Try It Yourself
============================================================================

Change marks to:

95
76
50
20

Questions:

1. Which category is displayed for 95?

2. What happens when marks are exactly 75?

3. Why are higher ranges checked first?

============================================================================
Real-World Applications
============================================================================

The if-else-if ladder is commonly used in:

• Grade Calculation
• Tax Slab Calculation
• Membership Levels
• Salary Classification
• Temperature Categories
• Traffic Signal Systems
• Reward Programs

============================================================================
Key Takeaway
============================================================================

The if-else-if ladder is used when
a program must choose one option
from multiple possible outcomes.

The JVM evaluates conditions
from top to bottom.

The first condition that evaluates
to true is selected.

The remaining conditions are skipped.
*/