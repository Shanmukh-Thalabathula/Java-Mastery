
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 04 - Nested if Statement
 * File        : EmployeeAccessControl.java
 * Difficulty  : Beginner to Intermediate
 * ============================================================================
 *
 * Description:
 * ------------
 * This program demonstrates a simple employee access control
 * system using Nested if statements.
 *
 * Validation Steps:
 *
 * 1. Verify the employee.
 * 2. If verified, check whether the employee is a manager.
 * 3. Grant the appropriate access level.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand authentication and authorization.
 * ✔ Learn role-based access control using Nested if.
 * ✔ Observe dependent validation.
 * ✔ Apply Nested if to enterprise applications.
 */

public class EmployeeAccessControl {

    public static void main(String[] args) {

        // Employee information
        boolean employeeVerified = true;
        boolean isManager = true;

        System.out.println("========== Employee Access Control ==========\n");

        /*
         * Step 1
         * Verify employee identity.
         */
        if (employeeVerified) {

            System.out.println("Employee Verified.");

            /*
             * Step 2
             * Check employee role.
             */
            if (isManager) {

                System.out.println("Role : Manager");
                System.out.println("Manager Access Granted.");

            } else {

                System.out.println("Role : Employee");
                System.out.println("Standard Employee Access Granted.");

            }

        } else {

            System.out.println("Employee Verification Failed.");
            System.out.println("Access Denied.");

        }

        System.out.println("\nProgram Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

========== Employee Access Control ==========

Employee Verified.
Role : Manager
Manager Access Granted.

Program Finished.

============================================================================
How the Program Works
============================================================================

Validation 1

employeeVerified

↓

true

↓

Enter Outer Block

------------------------------------------------------------

Validation 2

isManager

↓

true

↓

Grant Manager Access

============================================================================
Dry Run
============================================================================

Step 1

employeeVerified = true

↓

Employee Verified

------------------------------------------------------------

Step 2

isManager = true

↓

Role : Manager

↓

Manager Access Granted

============================================================================
Memory Representation
============================================================================

Stack Memory

+--------------------------------------+
|               main()                 |
|--------------------------------------|
| employeeVerified = true              |
| isManager = true                     |
+--------------------------------------+

The JVM first verifies
the employee's identity.

Only after successful verification
does it evaluate the employee's role.

============================================================================
Execution Flow
============================================================================

Employee Verified?

↓

Yes

↓

Manager?

↓

Yes

↓

Manager Access Granted

↓

End

============================================================================
Try It Yourself
============================================================================

Case 1

employeeVerified = false

Observe:

Role checking is skipped.

------------------------------------------------------------

Case 2

employeeVerified = true

isManager = false

Observe:

Standard employee access is granted.

------------------------------------------------------------

Case 3

Try different combinations.

Observe the execution order.

============================================================================
Real-World Applications
============================================================================

Role-based access control is used in:

• Enterprise Applications
• Human Resource Systems
• Banking Software
• Hospital Management Systems
• University Portals
• Cloud Platforms
• Administrative Dashboards

============================================================================
Important Observation
============================================================================

Authentication always happens
before authorization.

The program first confirms
that the employee is genuine.

Only then does it determine
which permissions should be granted.

This layered validation is a
perfect use case for Nested if.

============================================================================
Key Takeaway
============================================================================

Nested if statements are ideal
for role-based access control.

First verify identity.

Then verify permissions.

Each decision depends on
the successful completion
of the previous validation.
*/
