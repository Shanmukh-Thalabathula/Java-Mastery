/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 04 - Nested if Statement
 * File        : BasicNestedIfExample.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program demonstrates the basic concept of a Nested if statement.
 *
 * A Nested if is an if statement placed inside another if statement.
 *
 * The inner if executes only when the outer if condition is true.
 *
 * Scenario:
 *
 * 1. Check whether the ATM card is inserted.
 * 2. If yes, verify the PIN.
 * 3. If both conditions are true, allow the transaction.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand the syntax of Nested if.
 * ✔ Learn dependent decision-making.
 * ✔ Observe how the JVM executes nested conditions.
 * ✔ Differentiate Nested if from if-else-if.
 */

public class BasicNestedIfExample {

    public static void main(String[] args) {

        // ATM status
        boolean cardInserted = true;
        boolean pinVerified = true;

        System.out.println("Starting ATM Verification...\n");

        /*
         * First Validation:
         * Check whether the ATM card is inserted.
         */
        if (cardInserted) {

            System.out.println("Card Accepted.");

            /*
             * Second Validation:
             * Verify the PIN only after
             * the card has been accepted.
             */
            if (pinVerified) {

                System.out.println("PIN Verified.");
                System.out.println("Transaction Allowed.");

            }

        }

        // Executes after the nested if finishes
        System.out.println("\nProgram Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Starting ATM Verification...

Card Accepted.
PIN Verified.
Transaction Allowed.

Program Finished.

============================================================================
How the Program Works
============================================================================

Step 1

cardInserted = true

↓

Outer if evaluates

↓

true

↓

Enter Outer Block

------------------------------------------------------------

Step 2

pinVerified = true

↓

Inner if evaluates

↓

true

↓

Enter Inner Block

↓

Print:

PIN Verified.

Transaction Allowed.

============================================================================
Dry Run
============================================================================

Step 1:
Create

cardInserted = true

pinVerified = true

Step 2:
Evaluate

if(cardInserted)

↓

true

↓

Enter outer block

Step 3:
Evaluate

if(pinVerified)

↓

true

↓

Enter inner block

Step 4:
Print

Transaction Allowed.

Step 5:
Continue execution

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+--------------------------------+
|           main()               |
|--------------------------------|
| cardInserted = true            |
| pinVerified = true             |
+--------------------------------+

The JVM first reads:

cardInserted

If true,

it then reads:

pinVerified

Notice that the second variable
is evaluated only after the first
condition succeeds.

============================================================================
Execution Flow
============================================================================

Card Inserted?

↓

true

↓

PIN Verified?

↓

true

↓

Transaction Allowed

↓

End

============================================================================
Try It Yourself
============================================================================

Change:

cardInserted = false

What happens?

------------------------------------------------------------

Change:

pinVerified = false

What happens?

------------------------------------------------------------

Change:

Both values to false.

Observe the output.

============================================================================
Real-World Applications
============================================================================

Nested if statements are used in:

• ATM Machines
• Login Systems
• Online Banking
• Employee Authentication
• Payment Gateways
• Security Systems
• Access Control Software

============================================================================
Key Takeaway
============================================================================

Nested if statements perform
dependent validations.

The inner if executes only when
the outer if evaluates to true.

This makes Nested if ideal for
authentication, authorization,
and multi-step verification systems.
*/