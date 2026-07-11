
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 01 - if Statement
 * File        : VotingEligibility.java
 * ============================================================================
 *
 * Description:
 * ------------
 * This program checks whether a person is eligible to vote.
 *
 * According to the voting rules used in this example,
 * a person must be at least 18 years old to vote.
 *
 * The program uses the '>=' (greater than or equal to)
 * operator inside an if statement.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn to use the '>=' operator.
 * ✔ Understand real-world use of the if statement.
 * ✔ Observe how Java evaluates a Boolean condition.
 * ✔ Learn how conditional statements are used in practical applications.
 */

public class VotingEligibility {

    public static void main(String[] args) {

        // Store the person's age
        int age = 21;

        // Display the entered age
        System.out.println("Age : " + age);

        /*
         * Check whether the person is eligible to vote.
         *
         * The condition becomes true if age is
         * greater than or equal to 18.
         */
        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        }

        // This statement executes regardless of the condition.
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Age : 21
You are eligible to vote.
Program Finished.

============================================================================
Dry Run
============================================================================

Step 1:
age = 21

Step 2:
Evaluate condition

21 >= 18

Result:
true

Step 3:
Enter the if block.

Print:
You are eligible to vote.

Step 4:
Exit the if block.

Step 5:
Print:
Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+----------------------------+
|         main()             |
|----------------------------|
| age = 21                   |
+----------------------------+

The JVM reads the value of 'age'
from Stack Memory and evaluates:

age >= 18

No additional memory is allocated.

============================================================================
Try It Yourself
============================================================================

Change the age to:

16

18

25

Observe the output for each value.

Questions to Think About:

1. What happens when age is exactly 18?
2. Why do we use >= instead of > ?
3. What happens when the condition becomes false?

============================================================================
Real-World Applications
============================================================================

The same logic is used in:

• Online Voting Systems
• Government Portals
• Age Verification Systems
• Driving License Applications
• Passport Registration
• Movie Ticket Booking (Age Restrictions)

============================================================================
Key Takeaway
============================================================================

The '>=' operator checks whether one value is
greater than or equal to another value.

If the condition evaluates to true,
the code inside the if block executes.

Otherwise, the JVM skips the block and
continues with the next statement.
*/

