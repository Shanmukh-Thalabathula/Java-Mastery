
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 03 - if-else-if Ladder
 * File        : IncomeTaxCalculator.java
 * Difficulty  : Intermediate
 * ============================================================================
 *
 * Description:
 * ------------
 * This program classifies a person's income into different
 * tax slabs using the if-else-if ladder.
 *
 * Tax Slabs (Example Only):
 *
 * ₹15,00,000 and above -> 30% Tax
 * ₹10,00,000 - ₹14,99,999 -> 20% Tax
 * ₹5,00,000 - ₹9,99,999 -> 10% Tax
 * Below ₹5,00,000 -> No Tax
 *
 * Note:
 * These slabs are for learning purposes only and do not represent
 * any country's actual tax rules.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to classify values into multiple ranges.
 * ✔ Understand why overlapping conditions must be ordered correctly.
 * ✔ Apply the if-else-if ladder to a real-world financial problem.
 * ✔ Observe that only one tax slab is selected.
 */

public class IncomeTaxCalculator {

    public static void main(String[] args) {

        // Annual income in Indian Rupees
        double annualIncome = 850000;

        // Display the income
        System.out.println("Annual Income : ₹" + annualIncome);

        /*
         * Determine the applicable tax slab.
         */
        if (annualIncome >= 1500000) {
            System.out.println("Tax Slab : 30%");
        } else if (annualIncome >= 1000000) {
            System.out.println("Tax Slab : 20%");
        } else if (annualIncome >= 500000) {
            System.out.println("Tax Slab : 10%");
        } else {
            System.out.println("Tax Slab : No Tax");
        }

        // Executes after the ladder finishes
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Annual Income : ₹850000.0
Tax Slab : 10%
Program Finished.

============================================================================
How the Program Works
============================================================================

Condition 1

annualIncome >= 1500000

↓

850000 >= 1500000

↓

false

------------------------------------------------------------

Condition 2

annualIncome >= 1000000

↓

850000 >= 1000000

↓

false

------------------------------------------------------------

Condition 3

annualIncome >= 500000

↓

850000 >= 500000

↓

true

↓

Print

Tax Slab : 10%

↓

Skip remaining conditions

============================================================================
Dry Run
============================================================================

Step 1:
annualIncome = 850000

Step 2:
Evaluate

850000 >= 1500000

↓

false

Step 3:
Evaluate

850000 >= 1000000

↓

false

Step 4:
Evaluate

850000 >= 500000

↓

true

Step 5:
Print

Tax Slab : 10%

Step 6:
Skip

else

Step 7:
Print

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+--------------------------------------+
|               main()                 |
|--------------------------------------|
| annualIncome = 850000.0              |
+--------------------------------------+

The JVM reads the value of 'annualIncome'
from Stack Memory.

It evaluates each condition from top to bottom.

Once the first true condition is found,
the remaining conditions are skipped.

============================================================================
Try It Yourself
============================================================================

Change annualIncome to:

300000
500000
1000000
1500000
2000000

Questions:

1. Which tax slab applies to ₹300000?

2. What happens when the income is exactly ₹1000000?

3. Why is the highest tax slab checked first?

============================================================================
Condition Evaluation Table
============================================================================

| Annual Income | First True Condition | Output |
|--------------:|----------------------|--------|
| ₹300000 | else | No Tax |
| ₹650000 | annualIncome >= 500000 | 10% Tax |
| ₹1200000 | annualIncome >= 1000000 | 20% Tax |
| ₹1800000 | annualIncome >= 1500000 | 30% Tax |

============================================================================
Common Beginner Mistake
============================================================================

Incorrect:

if (annualIncome >= 500000) {
    System.out.println("10% Tax");
} else if (annualIncome >= 1000000) {
    System.out.println("20% Tax");
} else if (annualIncome >= 1500000) {
    System.out.println("30% Tax");
}

Problem:

An income of ₹18,00,000 satisfies
the first condition (>= ₹5,00,000).

Therefore, the JVM never checks
the higher tax slabs.

Correct:

Always check the highest income range first.

============================================================================
Real-World Applications
============================================================================

Income classification is used in:

• Tax Calculation Systems
• Payroll Software
• Banking Applications
• Financial Planning Tools
• Government Portals
• Salary Management Systems
• Accounting Software

============================================================================
Key Takeaway
============================================================================

The if-else-if ladder is ideal for
range-based financial calculations.

When ranges overlap,

always place the highest range first.

The JVM selects the first matching
condition and skips the rest of the ladder.
*/
