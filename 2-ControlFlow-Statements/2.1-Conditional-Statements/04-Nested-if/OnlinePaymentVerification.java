
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 04 - Nested if Statement
 * File        : OnlinePaymentVerification.java
 * Difficulty  : Beginner to Intermediate
 * ============================================================================
 *
 * Description:
 * ------------
 * This program simulates an online payment verification system
 * using Nested if statements.
 *
 * Payment Verification Steps:
 *
 * 1. Verify whether the account is active.
 * 2. If the account is active, check the available balance.
 * 3. If sufficient balance exists, process the payment.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand payment verification workflows.
 * ✔ Learn dependent validation using Nested if.
 * ✔ Observe how real payment gateways work.
 * ✔ Apply Nested if to financial applications.
 */

public class OnlinePaymentVerification {

    public static void main(String[] args) {

        // Account information
        boolean accountActive = true;
        boolean sufficientBalance = true;

        System.out.println("========== Online Payment Verification ==========\n");

        /*
         * Step 1
         * Verify whether the account is active.
         */
        if (accountActive) {

            System.out.println("Account Verified.");

            /*
             * Step 2
             * Check available balance.
             */
            if (sufficientBalance) {

                System.out.println("Sufficient Balance Available.");
                System.out.println("Payment Successful.");

            } else {

                System.out.println("Insufficient Balance.");
                System.out.println("Payment Failed.");

            }

        } else {

            System.out.println("Account is Inactive.");
            System.out.println("Payment Failed.");

        }

        System.out.println("\nTransaction Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

========== Online Payment Verification ==========

Account Verified.
Sufficient Balance Available.
Payment Successful.

Transaction Finished.

============================================================================
How the Program Works
============================================================================

Validation 1

Account Active?

↓

true

↓

Enter Outer Block

------------------------------------------------------------

Validation 2

Sufficient Balance?

↓

true

↓

Payment Successful

============================================================================
Dry Run
============================================================================

Step 1

accountActive = true

↓

Outer if executes

------------------------------------------------------------

Step 2

sufficientBalance = true

↓

Inner if executes

------------------------------------------------------------

Step 3

Print

Payment Successful.

============================================================================
Memory Representation
============================================================================

Stack Memory

+--------------------------------------+
|               main()                 |
|--------------------------------------|
| accountActive = true                 |
| sufficientBalance = true             |
+--------------------------------------+

The JVM first verifies
whether the account is active.

Only after successful verification
does it check the available balance.

============================================================================
Execution Flow
============================================================================

Account Active?

↓

Yes

↓

Sufficient Balance?

↓

Yes

↓

Payment Successful

↓

End

============================================================================
Try It Yourself
============================================================================

Case 1

accountActive = false

Observe:

Balance verification is skipped.

------------------------------------------------------------

Case 2

accountActive = true

sufficientBalance = false

Observe:

Payment is rejected.

------------------------------------------------------------

Case 3

Try different combinations.

Observe the execution order.

============================================================================
Real-World Applications
============================================================================

Nested if statements are used in:

• UPI Applications
• Digital Wallets
• Credit Card Processing
• Online Banking
• Payment Gateways
• Subscription Services
• E-Commerce Platforms

============================================================================
Important Observation
============================================================================

A payment gateway never checks
the account balance unless
the account itself is valid.

Each verification step depends
on the successful completion
of the previous step.

This dependency makes
Nested if the ideal solution.

============================================================================
Key Takeaway
============================================================================

Nested if statements are ideal
for payment processing systems.

They perform validations
one step at a time.

Each validation depends on
the previous validation,
ensuring secure and logical execution.
*/
