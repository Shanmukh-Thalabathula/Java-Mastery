
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 02 - if-else Statement
 * File        : VotingEligibility.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program checks whether a person is eligible to vote using the
 * if-else statement.
 *
 * According to the voting rules used in this example,
 * a person must be at least 18 years old to vote.
 *
 * Unlike the standalone if statement, this program always displays
 * an appropriate message whether the person is eligible or not.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to use the if-else statement.
 * ✔ Understand the '>=' (greater than or equal to) operator.
 * ✔ Observe how Java chooses one of two execution paths.
 * ✔ Learn a real-world use of conditional statements.
 */

public class VotingEligibility {

    public static void main(String[] args) {

        // Store the person's age
        int age = 16;

        // Display the entered age
        System.out.println("Age : " + age);

        /*
         * Check whether the person is eligible to vote.
         *
         * If age is 18 or above,
         * the person can vote.
         *
         * Otherwise,
         * the person is not eligible.
         */
        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are not eligible to vote.");
        }

        // Executes after either the if or else block
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Age : 16
You are not eligible to vote.
Program Finished.

============================================================================
How the Condition Works
============================================================================

Condition:

age >= 18

↓

16 >= 18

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
age = 16

Step 2:
Evaluate

16 >= 18

↓

false

Step 3:
Skip the if block.

Step 4:
Enter the else block.

Print:

You are not eligible to vote.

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
| age = 16                    |
+-----------------------------+

The JVM reads the value of 'age'
from Stack Memory.

It evaluates:

16 >= 18

Since the result is false,
the else block executes.

============================================================================
Try It Yourself
============================================================================

Change the value of age to:

17
18
21
60

Questions:

1. What happens when age is exactly 18?

2. Which block executes when age is 17?

3. Does the program always display a message?

============================================================================
Real-World Applications
============================================================================

Age verification is commonly used in:

• Online Voting Systems
• Driving License Applications
• Passport Verification
• Online Gaming Platforms
• Movie Ticket Booking
• Age-Restricted Product Purchases
• Government Portals

============================================================================
Key Takeaway
============================================================================

The if-else statement ensures that the user
always receives feedback.

If the condition is true,
the if block executes.

If the condition is false,
the else block executes.

Exactly one of these blocks runs during program execution.
*/
