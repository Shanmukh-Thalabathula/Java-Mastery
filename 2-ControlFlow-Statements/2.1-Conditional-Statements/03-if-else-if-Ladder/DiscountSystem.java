
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 03 - if-else-if Ladder
 * File        : DiscountSystem.java
 * Difficulty  : Intermediate
 * ============================================================================
 *
 * Description:
 * ------------
 * This program determines the discount level based on the
 * customer's purchase amount using the if-else-if ladder.
 *
 * Discount Levels:
 *
 * ₹20,000 and above -> Platinum Discount (30%)
 * ₹10,000 - ₹19,999 -> Gold Discount (20%)
 * ₹5,000 - ₹9,999   -> Silver Discount (10%)
 * Below ₹5,000      -> No Discount
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how businesses implement multi-level discount rules.
 * ✔ Understand why higher purchase ranges must be checked first.
 * ✔ Apply the if-else-if ladder to a practical business scenario.
 * ✔ Observe that exactly one discount level is selected.
 */

public class DiscountSystem {

    public static void main(String[] args) {

        // Store the customer's purchase amount
        double purchaseAmount = 12500.00;

        // Display the purchase amount
        System.out.println("Purchase Amount : ₹" + purchaseAmount);

        /*
         * Determine the discount level.
         */
        if (purchaseAmount >= 20000) {
            System.out.println("Discount : Platinum (30%)");
        } else if (purchaseAmount >= 10000) {
            System.out.println("Discount : Gold (20%)");
        } else if (purchaseAmount >= 5000) {
            System.out.println("Discount : Silver (10%)");
        } else {
            System.out.println("Discount : No Discount");
        }

        // Executes after the ladder finishes
        System.out.println("Thank you for shopping with us!");
    }
}

/*
============================================================================
Expected Output
============================================================================

Purchase Amount : ₹12500.0
Discount : Gold (20%)
Thank you for shopping with us!

============================================================================
How the Program Works
============================================================================

Condition 1

purchaseAmount >= 20000

↓

12500 >= 20000

↓

false

------------------------------------------------------------

Condition 2

purchaseAmount >= 10000

↓

12500 >= 10000

↓

true

↓

Print

Discount : Gold (20%)

↓

Skip remaining conditions

============================================================================
Dry Run
============================================================================

Step 1:
purchaseAmount = 12500.00

Step 2:
Evaluate

12500 >= 20000

↓

false

Step 3:
Evaluate

12500 >= 10000

↓

true

Step 4:
Print

Discount : Gold (20%)

Step 5:
Skip

purchaseAmount >= 5000

else

Step 6:
Print

Thank you for shopping with us!

============================================================================
Memory Representation
============================================================================

Stack Memory

+--------------------------------------+
|               main()                 |
|--------------------------------------|
| purchaseAmount = 12500.0             |
+--------------------------------------+

The JVM reads the value of 'purchaseAmount'
from Stack Memory.

It checks each condition from top to bottom.

After finding the first matching condition,
the remaining conditions are skipped.

============================================================================
Try It Yourself
============================================================================

Change purchaseAmount to:

3000
5000
10000
20000
35000

Questions:

1. Which discount is applied for ₹5,000?

2. What happens when the amount is exactly ₹20,000?

3. Why is the Platinum discount checked first?

============================================================================
Condition Evaluation Table
============================================================================

| Purchase Amount | First True Condition | Output |
|----------------:|----------------------|--------|
| ₹3000 | else | No Discount |
| ₹7000 | purchaseAmount >= 5000 | Silver (10%) |
| ₹12500 | purchaseAmount >= 10000 | Gold (20%) |
| ₹25000 | purchaseAmount >= 20000 | Platinum (30%) |

============================================================================
Common Beginner Mistake
============================================================================

Incorrect:

if (purchaseAmount >= 5000) {
    System.out.println("Silver Discount");
} else if (purchaseAmount >= 10000) {
    System.out.println("Gold Discount");
} else if (purchaseAmount >= 20000) {
    System.out.println("Platinum Discount");
}

Problem:

A purchase amount of ₹25,000 satisfies
the first condition (>= ₹5,000).

The JVM never reaches the Gold
or Platinum conditions.

Correct:

Always place the highest purchase range first.

============================================================================
Real-World Applications
============================================================================

Multi-level discount systems are used in:

• E-Commerce Websites
• Supermarkets
• Shopping Malls
• Online Food Delivery Apps
• Airline Booking Systems
• Hotel Reservation Platforms
• Customer Loyalty Programs

============================================================================
Key Takeaway
============================================================================

The if-else-if ladder is ideal for
implementing business rules with
multiple levels.

When conditions overlap,

always check the highest threshold first.

The JVM executes only the first
matching branch and skips the rest.
*/
