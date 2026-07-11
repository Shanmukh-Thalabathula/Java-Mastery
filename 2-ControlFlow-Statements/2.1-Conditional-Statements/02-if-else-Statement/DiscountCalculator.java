
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 02 - if-else Statement
 * File        : DiscountCalculator.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program determines whether a customer is eligible for a discount
 * using the if-else statement.
 *
 * Business Rule:
 * - Customers who spend ₹10,000 or more receive a discount.
 * - Otherwise, no discount is applied.
 *
 * This is a simplified example used to demonstrate decision-making.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how businesses use if-else statements.
 * ✔ Understand threshold-based decision making.
 * ✔ Observe how exactly one execution path is selected.
 * ✔ Apply conditional logic in a real-world scenario.
 */

public class DiscountCalculator {

    public static void main(String[] args) {

        // Total purchase amount
        double purchaseAmount = 8500.00;

        // Display the purchase amount
        System.out.println("Purchase Amount : ₹" + purchaseAmount);

        /*
         * Check whether the customer qualifies
         * for a discount.
         */
        if (purchaseAmount >= 10000) {
            System.out.println("Congratulations!");
            System.out.println("Discount Applied.");
        } else {
            System.out.println("Sorry!");
            System.out.println("You are not eligible for a discount.");
        }

        // Executes after either the if or else block
        System.out.println("Thank you for shopping with us!");
    }
}

/*
============================================================================
Expected Output
============================================================================

Purchase Amount : ₹8500.0
Sorry!
You are not eligible for a discount.
Thank you for shopping with us!

============================================================================
How the Condition Works
============================================================================

Condition:

purchaseAmount >= 10000

↓

8500.00 >= 10000

↓

false

↓

Skip the if block

↓

Execute the else block

============================================================================
Dry Run
============================================================================

Step 1:
purchaseAmount = 8500.00

Step 2:
Evaluate

8500.00 >= 10000

↓

false

Step 3:
Skip the if block.

Step 4:
Enter the else block.

Print:

Sorry!
You are not eligible for a discount.

Step 5:
Print:

Thank you for shopping with us!

============================================================================
Memory Representation
============================================================================

Stack Memory

+--------------------------------------+
|               main()                 |
|--------------------------------------|
| purchaseAmount = 8500.00             |
+--------------------------------------+

The JVM reads the value of 'purchaseAmount'
from Stack Memory.

It evaluates:

8500.00 >= 10000

Since the result is false,
the else block executes.

============================================================================
Try It Yourself
============================================================================

Change the purchase amount to:

9999.99
10000.00
12000.50
25000.00

Questions:

1. What happens when the purchase amount is exactly ₹10,000?

2. Which block executes when the amount is ₹25,000?

3. Why do businesses often use threshold values?

============================================================================
Real-World Applications
============================================================================

Discount calculations are commonly used in:

• E-Commerce Websites
• Shopping Cart Applications
• Supermarkets
• Retail Billing Systems
• Online Food Delivery Apps
• Hotel Booking Platforms
• Airline Ticket Booking Systems

============================================================================
Key Takeaway
============================================================================

The if-else statement is widely used to implement
business rules.

When a condition is satisfied,
the appropriate action is performed.

Otherwise,
an alternative action is executed.

Exactly one branch runs for every transaction,
making if-else ideal for real-world decision-making.
*/
