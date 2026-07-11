
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 01 - if Statement
 * File        : BasicIfExample.java
 * ============================================================================
 *
 * Description:
 * ------------
 * This program demonstrates the basic usage of the 'if' statement in Java.
 *
 * The 'if' statement executes a block of code only when the specified
 * condition evaluates to true.
 *
 * In this example:
 * - A person's age is stored in a variable.
 * - The program checks whether the person is eligible to vote.
 * - If the age is 18 or above, a message is displayed.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand the syntax of the if statement.
 * ✔ Learn how Java evaluates a condition.
 * ✔ Observe that the if block executes only when the condition is true.
 * ✔ Understand the normal flow of program execution.
 */

public class BasicIfExample {

    public static void main(String[] args) {

        // Store the person's age.
        int age = 20;

        // Display the entered age.
        System.out.println("Age : " + age);

        /*
         * The condition below is evaluated by the JVM.
         *
         * If the condition is true,
         * the code inside the braces executes.
         *
         * If the condition is false,
         * the JVM skips this block.
         */
        if (age >= 18) {
            System.out.println("Eligible to vote.");
        }

        // This statement executes regardless of the if condition.
        System.out.println("Program Finished.");
    }
}

/*
=========================================
Expected Output
=========================================

Age : 20
Eligible to vote.
Program Finished.

=========================================
Dry Run
=========================================

Step 1:
age = 20

Step 2:
Evaluate condition

20 >= 18

Result:
true

Step 3:
Enter the if block.

Print:
Eligible to vote.

Step 4:
Exit the if block.

Step 5:
Print:
Program Finished.

=========================================
Memory Representation
=========================================

Stack Memory

+---------------------------+
|         main()            |
|---------------------------|
| age = 20                  |
+---------------------------+

The if statement does not create any new memory.

It simply evaluates the condition and decides
whether the enclosed statements should execute.

=========================================
Key Takeaway
=========================================

The if statement executes its block ONLY when
the specified condition evaluates to true.

If the condition is false,
the block is skipped and execution continues
with the next statement.
*/
