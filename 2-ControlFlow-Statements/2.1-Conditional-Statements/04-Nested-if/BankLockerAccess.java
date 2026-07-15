
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 04 - Nested if Statement
 * File        : BankLockerAccess.java
 * Difficulty  : Intermediate
 * ============================================================================
 *
 * Description:
 * ------------
 * This program simulates a bank locker access system
 * using Nested if statements.
 *
 * Security Verification Steps:
 *
 * 1. Verify the customer's identity.
 * 2. Verify biometric authentication.
 * 3. Verify locker ownership.
 *
 * The locker opens only if all three
 * security checks are successful.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand multi-level security verification.
 * ✔ Learn how Nested if models high-security systems.
 * ✔ Observe dependent validation.
 * ✔ Apply Nested if to real-world banking software.
 */

public class BankLockerAccess {

    public static void main(String[] args) {

        // Security verification status
        boolean customerVerified = true;
        boolean biometricVerified = true;
        boolean lockerOwnershipVerified = true;

        System.out.println("========== Bank Locker Access ==========\n");

        /*
         * Step 1
         * Verify customer identity.
         */
        if (customerVerified) {

            System.out.println("Customer Identity Verified.");

            /*
             * Step 2
             * Verify biometric authentication.
             */
            if (biometricVerified) {

                System.out.println("Biometric Authentication Successful.");

                /*
                 * Step 3
                 * Verify locker ownership.
                 */
                if (lockerOwnershipVerified) {

                    System.out.println("Locker Ownership Verified.");
                    System.out.println("Locker Opened Successfully.");

                } else {

                    System.out.println("Locker Ownership Verification Failed.");
                    System.out.println("Access Denied.");

                }

            } else {

                System.out.println("Biometric Verification Failed.");
                System.out.println("Access Denied.");

            }

        } else {

            System.out.println("Customer Verification Failed.");
            System.out.println("Access Denied.");

        }

        System.out.println("\nVerification Process Completed.");
    }
}

/*
============================================================================
Expected Output
============================================================================

========== Bank Locker Access ==========

Customer Identity Verified.
Biometric Authentication Successful.
Locker Ownership Verified.
Locker Opened Successfully.

Verification Process Completed.

============================================================================
How the Program Works
============================================================================

Validation 1

Customer Verified?

↓

true

↓

Enter First Block

------------------------------------------------------------

Validation 2

Biometric Verified?

↓

true

↓

Enter Second Block

------------------------------------------------------------

Validation 3

Locker Ownership Verified?

↓

true

↓

Locker Opened Successfully

============================================================================
Dry Run
============================================================================

Step 1

customerVerified = true

↓

Outer if executes

------------------------------------------------------------

Step 2

biometricVerified = true

↓

Second if executes

------------------------------------------------------------

Step 3

lockerOwnershipVerified = true

↓

Third if executes

------------------------------------------------------------

Step 4

Print

Locker Opened Successfully.

============================================================================
Memory Representation
============================================================================

Stack Memory

+------------------------------------------------+
|                    main()                      |
|------------------------------------------------|
| customerVerified = true                        |
| biometricVerified = true                       |
| lockerOwnershipVerified = true                 |
+------------------------------------------------+

The JVM evaluates one verification
step at a time.

If any validation fails,

the remaining validations
are skipped.

============================================================================
Execution Flow
============================================================================

Customer Verified?

↓

Yes

↓

Biometric Verified?

↓

Yes

↓

Locker Ownership Verified?

↓

Yes

↓

Locker Opened

↓

End

============================================================================
Try It Yourself
============================================================================

Case 1

customerVerified = false

Observe:

All remaining validations are skipped.

------------------------------------------------------------

Case 2

biometricVerified = false

Observe:

Locker ownership is never checked.

------------------------------------------------------------

Case 3

lockerOwnershipVerified = false

Observe:

Locker remains locked.

------------------------------------------------------------

Case 4

Try every possible combination
of true and false values.

Observe the execution flow.

============================================================================
Real-World Applications
============================================================================

Nested if statements are used in:

• Bank Locker Systems
• High-Security Vaults
• Biometric Access Systems
• Data Centers
• Military Security Systems
• Government Security Facilities
• Research Laboratories

============================================================================
Important Observation
============================================================================

Each verification depends
on the previous verification.

There is no reason to verify
locker ownership if the customer's
identity cannot be confirmed.

Likewise, biometric verification
must succeed before checking
locker ownership.

This layered approach provides
better security and avoids
unnecessary processing.

============================================================================
Key Takeaway
============================================================================

Nested if statements are ideal
for multi-level security systems.

Each validation depends on
the successful completion
of the previous validation.

This makes Nested if a natural
choice for authentication,
authorization, and secure
access control workflows.
*/
