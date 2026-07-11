
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 03 - if-else-if Ladder
 * File        : AgeClassifier.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program classifies a person's age using the if-else-if ladder.
 *
 * Age Categories:
 *
 * Below 13     -> Child
 * 13 - 19      -> Teenager
 * 20 - 59      -> Adult
 * 60 and above -> Senior Citizen
 *
 * The JVM evaluates each condition from top to bottom.
 * Once a condition becomes true, its block executes
 * and the remaining conditions are skipped.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to classify values into ranges.
 * ✔ Understand sequential condition checking.
 * ✔ Observe that exactly one category is selected.
 * ✔ Apply the if-else-if ladder to real-world classification.
 */

public class AgeClassifier {

    public static void main(String[] args) {

        // Store the person's age
        int age = 16;

        // Display the age
        System.out.println("Age : " + age);

        /*
         * Classify the person's age.
         */
        if (age < 13) {
            System.out.println("Category : Child");
        } else if (age < 20) {
            System.out.println("Category : Teenager");
        } else if (age < 60) {
            System.out.println("Category : Adult");
        } else {
            System.out.println("Category : Senior Citizen");
        }

        // Executes after the ladder finishes
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Age : 16
Category : Teenager
Program Finished.

============================================================================
How the Program Works
============================================================================

Condition 1

age < 13

↓

16 < 13

↓

false

------------------------------------------------------------

Condition 2

age < 20

↓

16 < 20

↓

true

↓

Print

Category : Teenager

↓

Skip remaining conditions

============================================================================
Dry Run
============================================================================

Step 1:
age = 16

Step 2:
Evaluate

16 < 13

↓

false

Step 3:
Evaluate

16 < 20

↓

true

Step 4:
Print

Category : Teenager

Step 5:
Skip

age < 60

else

Step 6:
Print

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+------------------------------+
|          main()              |
|------------------------------|
| age = 16                     |
+------------------------------+

The JVM reads the value of 'age'
from Stack Memory.

Each condition is checked in order.

After finding the first true condition,
the remaining conditions are skipped.

============================================================================
Try It Yourself
============================================================================

Change age to:

8
13
19
20
45
60
75

Questions:

1. Which category is displayed for age 13?

2. Why is age 60 classified as Senior Citizen?

3. Why are the conditions written in ascending order?

============================================================================
Condition Evaluation Table
============================================================================

| Age | First True Condition | Output |
|----:|----------------------|--------|
| 8 | age < 13 | Child |
| 16 | age < 20 | Teenager |
| 35 | age < 60 | Adult |
| 65 | else | Senior Citizen |

============================================================================
Real-World Applications
============================================================================

Age classification is used in:

• School Admission Systems
• Hospital Management Systems
• Movie Ticket Booking
• Insurance Applications
• Government Welfare Schemes
• Sports Competitions
• Travel Booking Systems

============================================================================
Key Takeaway
============================================================================

The if-else-if ladder is ideal for
classifying values into multiple ranges.

The JVM checks conditions
from top to bottom.

The first condition that becomes true
is selected.

Exactly one category is assigned
to every age.
*/
