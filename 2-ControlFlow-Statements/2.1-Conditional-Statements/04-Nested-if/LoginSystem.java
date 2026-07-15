
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 04 - Nested if Statement
 * File        : LoginSystem.java
 * Difficulty  : Beginner to Intermediate
 * ============================================================================
 *
 * Description:
 * ------------
 * This program demonstrates a simple login system using
 * Nested if statements.
 *
 * Authentication Steps:
 *
 * 1. Verify the username.
 * 2. If the username is correct, verify the password.
 * 3. If both are correct, grant access.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how Nested if is used in authentication systems.
 * ✔ Practice String comparison using equals().
 * ✔ Understand dependent validation.
 * ✔ Observe real-world login flow.
 */

public class LoginSystem {

    public static void main(String[] args) {

        // User credentials
        String username = "admin";
        String password = "java123";

        System.out.println("========== Login System ==========\n");

        /*
         * Step 1
         * Verify the username.
         */
        if (username.equals("admin")) {

            System.out.println("Username Verified.");

            /*
             * Step 2
             * Verify the password.
             */
            if (password.equals("java123")) {

                System.out.println("Password Verified.");
                System.out.println("Login Successful.");

            } else {

                System.out.println("Invalid Password.");

            }

        } else {

            System.out.println("Invalid Username.");

        }

        System.out.println("\nProgram Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

========== Login System ==========

Username Verified.
Password Verified.
Login Successful.

Program Finished.

============================================================================
How the Program Works
============================================================================

Validation 1

username.equals("admin")

↓

true

↓

Enter Outer Block

------------------------------------------------------------

Validation 2

password.equals("java123")

↓

true

↓

Login Successful

============================================================================
Dry Run
============================================================================

Step 1

username = "admin"

↓

Username Verified

------------------------------------------------------------

Step 2

password = "java123"

↓

Password Verified

------------------------------------------------------------

Step 3

Print

Login Successful.

============================================================================
Memory Representation
============================================================================

Stack Memory                     Heap Memory

+----------------------------+   +----------------------+
|         main()             |   | "admin"             |
|----------------------------|-->| "java123"           |
| username (reference)       |   +----------------------+
| password (reference)       |
+----------------------------+

The variables 'username' and 'password'
store references in Stack Memory.

The actual String objects are stored
in Heap Memory.

The equals() method compares
the contents of the String objects.

============================================================================
Execution Flow
============================================================================

Username Correct?

↓

Yes

↓

Password Correct?

↓

Yes

↓

Login Successful

↓

End

============================================================================
Try It Yourself
============================================================================

Case 1

username = "guest"

Observe:

Password is never checked.

------------------------------------------------------------

Case 2

password = "12345"

Observe:

Username succeeds.

Password fails.

------------------------------------------------------------

Case 3

Change both values.

Observe the execution flow.

============================================================================
Real-World Applications
============================================================================

Nested if statements are used in:

• Website Login Pages
• Mobile Applications
• Internet Banking
• Email Services
• Social Media Platforms
• Enterprise Applications
• Cloud Portals

============================================================================
Important Observation
============================================================================

Notice that the password
is never verified unless
the username is valid.

This prevents unnecessary
processing and reflects
how real authentication
systems work.

============================================================================
Key Takeaway
============================================================================

Nested if statements are perfect
for login systems because
each validation depends
on the previous validation.

Always verify the username
before checking the password.
*/