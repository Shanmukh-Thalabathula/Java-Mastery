
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 01 - if Statement
 * File        : LoginValidation.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program demonstrates how to compare strings correctly using
 * the equals() method inside an if statement.
 *
 * In Java, Strings are objects.
 *
 * Therefore:
 *      ==        compares object references.
 *      equals()  compares the actual text (content).
 *
 * This example checks whether the entered username matches
 * the expected username.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to compare String values.
 * ✔ Understand why equals() is preferred over ==.
 * ✔ Use the if statement with object methods.
 * ✔ Apply conditional statements in login systems.
 */

public class LoginValidation {

    public static void main(String[] args) {

        // Expected username
        String username = "admin";

        // Display the entered username
        System.out.println("Username : " + username);

        /*
         * Compare the entered username
         * with the expected username.
         */
        if (username.equals("admin")) {
            System.out.println("Login Successful!");
        }

        // Executes regardless of the condition
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Username : admin
Login Successful!
Program Finished.

============================================================================
How equals() Works
============================================================================

Condition:

username.equals("admin")

↓

Compare

"admin"

with

"admin"

↓

Both contents are identical.

↓

Result:

true

↓

Execute the if block.

============================================================================
Dry Run
============================================================================

Step 1:
username = "admin"

Step 2:
Evaluate

username.equals("admin")

↓

true

Step 3:
Enter the if block.

Print:

Login Successful!

Step 4:
Exit the if block.

Step 5:
Print:

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory                     Heap Memory

+------------------------+      +----------------------+
|        main()          |      |      "admin"        |
|------------------------|----->|                      |
| username (reference)   |      +----------------------+
+------------------------+

The variable 'username' stores a reference
to the String object in Heap Memory.

The equals() method compares the contents
of the String object, not the reference.

============================================================================
Try It Yourself
============================================================================

Change the username to:

"Admin"

"ADMIN"

"user"

"administrator"

Questions:

1. Which values produce "Login Successful!"?

2. Why does "Admin" fail?

(Hint: String comparison is case-sensitive.)

============================================================================
Common Beginner Mistake
============================================================================

Incorrect:

if (username == "admin")

Although this may appear to work in some situations,
it compares object references rather than the actual text.

Correct:

if (username.equals("admin"))

Always use equals() when comparing String contents.

============================================================================
Real-World Applications
============================================================================

String comparison is used in:

• Login Systems
• User Authentication
• Password Verification
• Search Features
• Form Validation
• Command Processing
• Menu Selection
• Chat Applications

============================================================================
Key Takeaway
============================================================================

Strings are objects in Java.

To compare the contents of two strings,
always use the equals() method.

The equals() method returns:

true

or

false

making it perfect for use inside an if statement.
*/

