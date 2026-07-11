
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 02 - if-else Statement
 * File        : PassFailChecker.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program checks whether a student has passed or failed
 * using the if-else statement.
 *
 * In this example, the passing mark is 35.
 *
 * If the student's marks are 35 or above,
 * the student passes.
 *
 * Otherwise,
 * the student fails.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to compare values using the >= operator.
 * ✔ Understand two-way decision making.
 * ✔ Observe how only one block executes.
 * ✔ Learn a real-world application of the if-else statement.
 */

public class PassFailChecker {

    public static void main(String[] args) {

        // Store the student's marks
        int marks = 28;

        // Display the marks
        System.out.println("Marks : " + marks);

        /*
         * Check whether the student has passed.
         *
         * If marks are greater than or equal to 35,
         * display "Pass".
         *
         * Otherwise,
         * display "Fail".
         */
        if (marks >= 35) {
            System.out.println("Result : Pass");
        } else {
            System.out.println("Result : Fail");
        }

        // Executes after either the if or else block
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Marks : 28
Result : Fail
Program Finished.

============================================================================
How the Condition Works
============================================================================

Condition:

marks >= 35

↓

28 >= 35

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
marks = 28

Step 2:
Evaluate

28 >= 35

↓

false

Step 3:
Skip the if block.

Step 4:
Enter the else block.

Print:

Result : Fail

Step 5:
Print:

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+-----------------------------+
|          main()             |
|-----------------------------|
| marks = 28                  |
+-----------------------------+

The JVM reads the value of 'marks'
from Stack Memory.

It evaluates:

28 >= 35

Since the result is false,
the else block executes.

============================================================================
Try It Yourself
============================================================================

Change the value of marks to:

20
35
50
100

Questions:

1. What happens when marks are exactly 35?

2. Which block executes when marks are 20?

3. Does the program always display a result?

============================================================================
Real-World Applications
============================================================================

Pass/fail decisions are commonly used in:

• School Examination Systems
• University Result Portals
• Online Certification Platforms
• Training Assessment Software
• Recruitment Screening Tests
• Employee Evaluation Systems

============================================================================
Key Takeaway
============================================================================

The if-else statement is ideal when there are
only two possible outcomes.

For this example:

If marks are 35 or above,
the student passes.

Otherwise,
the student fails.

Exactly one result is displayed for every input.
*/
