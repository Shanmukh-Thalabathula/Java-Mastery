
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 04 - Nested if Statement
 * File        : ATMAuthentication.java
 * Difficulty  : Beginner to Intermediate
 * ============================================================================
 *
 * Description:
 * ------------
 * This program simulates a simple ATM authentication process
 * using Nested if statements.
 *
 * Validation Steps:
 *
 * 1. Is the ATM card inserted?
 * 2. Is the PIN correct?
 * 3. Does the account have sufficient balance?
 *
 * Cash is withdrawn only when all three validations succeed.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand multi-level validation.
 * ✔ Learn how Nested if models real ATM workflows.
 * ✔ Observe dependent execution.
 * ✔ Understand why every validation depends on the previous one.
 */

public class ATMAuthentication {

    public static void main(String[] args) {

        // ATM information
        boolean cardInserted = true;
        boolean pinVerified = true;
        boolean sufficientBalance = true;

        System.out.println("========== ATM Authentication ==========\n");

        /*
         * Step 1
         * Verify whether the card is inserted.
         */
        if (cardInserted) {

            System.out.println("Card Accepted.");

            /*
             * Step 2
             * Verify the PIN.
             */
            if (pinVerified) {

                System.out.println("PIN Verified.");

                /*
                 * Step 3
                 * Check account balance.
                 */
                if (sufficientBalance) {

                    System.out.println("Sufficient Balance Available.");
                    System.out.println("Cash Withdrawn Successfully.");

                } else {

                    System.out.println("Insufficient Balance.");

                }

            } else {

                System.out.println("Invalid PIN.");

            }

        } else {

            System.out.println("Please Insert Your ATM Card.");

        }

        System.out.println("\nTransaction Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

========== ATM Authentication ==========

Card Accepted.
PIN Verified.
Sufficient Balance Available.
Cash Withdrawn Successfully.

Transaction Finished.

============================================================================
How the Program Works
============================================================================

Validation 1

Card Inserted?

↓

true

↓

Enter Outer Block

------------------------------------------------------------

Validation 2

PIN Verified?

↓

true

↓

Enter Second Block

------------------------------------------------------------

Validation 3

Balance Available?

↓

true

↓

Cash Withdrawn Successfully

============================================================================
Dry Run
============================================================================

Step 1

cardInserted = true

↓

Outer if executes

------------------------------------------------------------

Step 2

pinVerified = true

↓

Second if executes

------------------------------------------------------------

Step 3

sufficientBalance = true

↓

Third if executes

------------------------------------------------------------

Step 4

Print

Cash Withdrawn Successfully.

============================================================================
Memory Representation
============================================================================

Stack Memory

+------------------------------------------+
|                 main()                   |
|------------------------------------------|
| cardInserted = true                      |
| pinVerified = true                       |
| sufficientBalance = true                 |
+------------------------------------------+

The JVM evaluates the variables
one after another.

If any validation fails,

the remaining validations are skipped.

============================================================================
Execution Flow
============================================================================

Card Inserted?

↓

Yes

↓

PIN Verified?

↓

Yes

↓

Sufficient Balance?

↓

Yes

↓

Withdraw Cash

↓

End

============================================================================
Try It Yourself
============================================================================

Case 1

cardInserted = false

Observe:

Only the first message is displayed.

------------------------------------------------------------

Case 2

pinVerified = false

Observe:

Balance is never checked.

------------------------------------------------------------

Case 3

sufficientBalance = false

Observe:

Withdrawal is denied.

------------------------------------------------------------

Case 4

Try all possible combinations.

============================================================================
Real-World Applications
============================================================================

Nested if statements like this are used in:

• ATM Machines
• Online Banking
• Digital Wallets
• Internet Banking
• Banking APIs
• Financial Security Systems
• Credit Card Processing

============================================================================
Important Observation
============================================================================

Each validation depends on
the previous validation.

If the card is missing,

there is no reason to verify the PIN.

If the PIN is incorrect,

there is no reason to check
the account balance.

This dependency is exactly
what Nested if statements are
designed to model.

============================================================================
Key Takeaway
============================================================================

Nested if statements execute
validations one level at a time.

Each level depends on the success
of the previous level.

This makes Nested if ideal for
multi-step authentication systems.
*/
