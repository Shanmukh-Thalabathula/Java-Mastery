
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 02 - if-else Statement
 * File        : BasicIfElseExample.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program demonstrates the basic usage of the if-else statement.
 *
 * Unlike the standalone if statement, an if-else statement always executes
 * exactly one block of code.
 *
 * - If the condition is true, the if block executes.
 * - If the condition is false, the else block executes.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand the syntax of the if-else statement.
 * ✔ Learn how Java chooses between two execution paths.
 * ✔ Observe that only one block executes.
 * ✔ Understand the normal flow of program execution.
 */

public class BasicIfElseExample {

    public static void main(String[] args) {

        // Store the person's age
        int age = 20;

        // Display the entered age
        System.out.println("Age : " + age);

        /*
         * Check whether the person is eligible to vote.
         *
         * If age is 18 or above,
         * execute the if block.
         *
         * Otherwise,
         * execute the else block.
         */
        if (age >= 18) {
            System.out.println("Eligible to Vote.");
        } else {
            System.out.println("Not Eligible to Vote.");
        }

        // Executes after either the if or else block
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Age : 20
Eligible to Vote.
Program Finished.

============================================================================
How the if-else Statement Works
============================================================================

Condition:

age >= 18

↓

20 >= 18

↓

true

↓

Execute the if block

↓

Skip the else block

↓

Continue program execution

============================================================================
Dry Run
============================================================================

Step 1:
age = 20

Step 2:
Evaluate condition

20 >= 18

↓

true

Step 3:
Enter the if block.

Print:

Eligible to Vote.

Step 4:
Skip the else block.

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
| age = 20                    |
+-----------------------------+

The JVM reads the value of 'age'
from Stack Memory.

It evaluates:

20 >= 18

Since the result is true,
the if block executes.

The else block is skipped.

============================================================================
Try It Yourself
============================================================================

Change the value of age to:

15

18

25

Questions:

1. Which block executes when age is 15?

2. What happens when age is exactly 18?

3. Can both the if block and else block execute together?

============================================================================
Real-World Applications
============================================================================

The if-else statement is commonly used in:

• Voting Eligibility Systems
• Login Validation
• Banking Applications
• Student Result Systems
• Online Registration Forms
• Age Verification Systems
• Access Control Systems

============================================================================
Key Takeaway
============================================================================

The if-else statement always chooses exactly one
execution path.

If the condition is true,
the if block executes.

If the condition is false,
the else block executes.

Both blocks can never execute during the same program run.
*/

