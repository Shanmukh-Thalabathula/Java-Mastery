
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 03 - if-else-if Ladder
 * File        : MenuDrivenExample.java
 * Difficulty  : Intermediate
 * ============================================================================
 *
 * Description:
 * ------------
 * This program simulates a simple ATM menu using the if-else-if ladder.
 *
 * Menu:
 * 1 -> Check Balance
 * 2 -> Deposit Money
 * 3 -> Withdraw Money
 * 4 -> Exit
 *
 * Any other number is treated as an invalid choice.
 *
 * This example demonstrates how the if-else-if ladder can be
 * used to build menu-driven programs.
 *
 * Note:
 * In a later lesson, you'll learn that the Switch Statement
 * provides a cleaner solution for this type of problem.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to build a menu-driven application.
 * ✔ Understand how multiple numeric choices are evaluated.
 * ✔ Observe sequential condition checking.
 * ✔ Prepare for the upcoming Switch Statement lesson.
 */

public class MenuDrivenExample {

    public static void main(String[] args) {

        // Store the user's menu choice
        int choice = 2;

        // Display the menu
        System.out.println("========== ATM MENU ==========");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.println("==============================");

        System.out.println("Selected Option : " + choice);

        /*
         * Perform the selected operation.
         */
        if (choice == 1) {
            System.out.println("Your current balance is ₹25,000.");
        } else if (choice == 2) {
            System.out.println("Deposit option selected.");
        } else if (choice == 3) {
            System.out.println("Withdraw option selected.");
        } else if (choice == 4) {
            System.out.println("Thank you for using our ATM.");
        } else {
            System.out.println("Invalid Menu Choice.");
        }

        // Executes after the ladder finishes
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

========== ATM MENU ==========
1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Exit
==============================
Selected Option : 2
Deposit option selected.
Program Finished.

============================================================================
How the Program Works
============================================================================

Condition 1

choice == 1

↓

2 == 1

↓

false

------------------------------------------------------------

Condition 2

choice == 2

↓

2 == 2

↓

true

↓

Print

Deposit option selected.

↓

Skip remaining conditions

============================================================================
Dry Run
============================================================================

Step 1:
choice = 2

Step 2:
Evaluate

choice == 1

↓

false

Step 3:
Evaluate

choice == 2

↓

true

Step 4:
Print

Deposit option selected.

Step 5:
Skip

choice == 3

choice == 4

else

Step 6:
Print

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+------------------------------+
|          main()              |
|------------------------------|
| choice = 2                   |
+------------------------------+

The JVM reads the value of 'choice'
from Stack Memory.

It compares the value with each menu option.

Once a matching option is found,
the remaining conditions are skipped.

============================================================================
Try It Yourself
============================================================================

Change choice to:

1
3
4
10

Questions:

1. Which message is displayed for choice 1?

2. What happens when choice is 10?

3. Why is the else block useful in menu-driven programs?

============================================================================
Condition Evaluation Table
============================================================================

| Choice | First True Condition | Output |
|-------:|----------------------|--------|
| 1 | choice == 1 | Check Balance |
| 2 | choice == 2 | Deposit Money |
| 3 | choice == 3 | Withdraw Money |
| 4 | choice == 4 | Exit |
| 10 | else | Invalid Menu Choice |

============================================================================
Real-World Applications
============================================================================

Menu-driven programs are commonly used in:

• ATM Software
• Banking Applications
• Restaurant Billing Systems
• Library Management Systems
• Student Management Systems
• Console-Based Utilities
• Administrative Tools

============================================================================
Preparing for the Next Lesson
============================================================================

This program works well using an if-else-if ladder.

However, when comparing a single variable
against many constant values, the code
can become long and difficult to maintain.

The Switch Statement provides a cleaner
and more readable solution for such cases.

============================================================================
Key Takeaway
============================================================================

The if-else-if ladder can be used to
implement menu-driven applications.

It compares the user's choice against
multiple possible values.

Although it works correctly,

the Switch Statement is usually a better
choice for menu-based programs because
it is simpler and easier to read.
*/
