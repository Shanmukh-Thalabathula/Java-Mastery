/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 01 - if Statement
 * File        : GreatestNumber.java
 * ============================================================================
 *
 * Description:
 * ------------
 * This program compares two numbers using the 'if' statement.
 *
 * The program checks whether the first number is greater than the second
 * number. If the condition is true, it displays a message.
 *
 * Note:
 * Since we are learning only the 'if' statement in this lesson,
 * the program prints a message only when the first number is greater.
 * Handling the alternative case will be covered in the next lesson
 * using the 'if-else' statement.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Compare two variables.
 * ✔ Understand the '>' (greater than) operator.
 * ✔ Learn how Java evaluates comparison expressions.
 * ✔ Observe program execution when comparing variables.
 */

public class GreatestNumber {

    public static void main(String[] args) {

        // Store two numbers
        int firstNumber = 50;
        int secondNumber = 30;

        // Display the numbers
        System.out.println("First Number  : " + firstNumber);
        System.out.println("Second Number : " + secondNumber);

        /*
         * Compare the two numbers.
         *
         * If firstNumber is greater than secondNumber,
         * the message inside the if block executes.
         */
        if (firstNumber > secondNumber) {
            System.out.println(firstNumber + " is greater than " + secondNumber + ".");
        }

        // Executes regardless of the condition
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

First Number  : 50
Second Number : 30
50 is greater than 30.
Program Finished.

============================================================================
How the Comparison Works
============================================================================

Condition:

firstNumber > secondNumber

↓

50 > 30

↓

true

↓

Execute the if block

============================================================================
Dry Run
============================================================================

Step 1:
firstNumber = 50
secondNumber = 30

Step 2:
Evaluate

50 > 30

↓

true

Step 3:
Enter the if block.

Print:

50 is greater than 30.

Step 4:
Exit the if block.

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
| firstNumber  = 50                    |
| secondNumber = 30                    |
+--------------------------------------+

The JVM retrieves both variable values from the stack
and evaluates the condition:

50 > 30

No additional memory is allocated.

============================================================================
Try It Yourself
============================================================================

Change the values to:

firstNumber = 25
secondNumber = 60

Question:

1. Does the if block execute?

Try another set of values:

firstNumber = 80
secondNumber = 80

Question:

2. Is 80 greater than 80?

Why?

============================================================================
Real-World Applications
============================================================================

Comparing two values is common in:

• Finding the highest score
• Comparing salaries
• Selecting the better offer
• Comparing temperatures
• Choosing the faster vehicle
• Identifying the taller student
• Ranking competitors

============================================================================
Key Takeaway
============================================================================

The '>' operator compares two values.

If the left value is greater than the right value,
the condition evaluates to true.

Otherwise, it evaluates to false.

Since this lesson focuses only on the 'if' statement,
nothing happens when the condition is false.

The alternative path will be handled using
the 'if-else' statement in the next lesson.
*/