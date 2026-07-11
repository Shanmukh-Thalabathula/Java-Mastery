
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 02 - if-else Statement
 * File        : LoginSystem.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program demonstrates a simple login validation system
 * using the if-else statement.
 *
 * The program compares the entered username with the expected
 * username using the equals() method.
 *
 * If both strings match,
 * the login is successful.
 *
 * Otherwise,
 * the login fails.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to compare String objects correctly.
 * ✔ Understand why equals() is used instead of ==.
 * ✔ Learn a real-world use of the if-else statement.
 * ✔ Observe how Java executes one of two possible branches.
 */

public class LoginSystem {

    public static void main(String[] args) {

        // Store the entered username
        String username = "admin";

        // Display the entered username
        System.out.println("Username : " + username);

        /*
         * Compare the entered username
         * with the expected username.
         */
        if (username.equals("admin")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Username");
        }

        // Executes after either the if or else block
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Username : admin
Login Successful
Program Finished.

============================================================================
How the Condition Works
============================================================================

Condition:

username.equals("admin")

↓

Compare

"admin"

with

"admin"

↓

Contents Match

↓

true

↓

Execute the if block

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

Login Successful

Step 4:
Skip the else block.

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
to a String object in Heap Memory.

The equals() method compares the contents
of the String object.

============================================================================
Try It Yourself
============================================================================

Change the username to:

"user"

"Admin"

"ADMIN"

"administrator"

Questions:

1. Which values produce "Login Successful"?

2. Why does "Admin" fail?

3. Why is String comparison case-sensitive?

============================================================================
Common Beginner Mistake
============================================================================

Incorrect:

if (username == "admin") {
    System.out.println("Login Successful");
}

Although this may appear to work in some situations,
it compares object references rather than the
actual text.

Correct:

if (username.equals("admin")) {
    System.out.println("Login Successful");
}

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

The equals() method returns either:

true

or

false

making it ideal for use inside an if-else statement.
*/
