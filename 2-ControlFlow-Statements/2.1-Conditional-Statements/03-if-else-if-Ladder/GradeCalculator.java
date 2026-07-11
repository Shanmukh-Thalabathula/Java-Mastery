
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 03 - if-else-if Ladder
 * File        : GradeCalculator.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program calculates a student's grade using the if-else-if ladder.
 *
 * Grade Criteria:
 *
 * 90 - 100  -> Grade A
 * 75 - 89   -> Grade B
 * 60 - 74   -> Grade C
 * 35 - 59   -> Grade D
 * Below 35  -> Fail
 *
 * The JVM evaluates each condition from top to bottom.
 * As soon as one condition becomes true, its block executes
 * and the remaining conditions are skipped.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to classify values into multiple categories.
 * ✔ Understand why condition order is important.
 * ✔ Observe sequential condition evaluation.
 * ✔ Apply the if-else-if ladder to a real-world problem.
 */

public class GradeCalculator {

    public static void main(String[] args) {

        // Store the student's marks
        int marks = 88;

        // Display the marks
        System.out.println("Marks : " + marks);

        /*
         * Determine the student's grade.
         */
        if (marks >= 90) {
            System.out.println("Grade : A");
        } else if (marks >= 75) {
            System.out.println("Grade : B");
        } else if (marks >= 60) {
            System.out.println("Grade : C");
        } else if (marks >= 35) {
            System.out.println("Grade : D");
        } else {
            System.out.println("Result : Fail");
        }

        // Executes after the ladder finishes
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Marks : 88
Grade : B
Program Finished.

============================================================================
How the Program Works
============================================================================

Condition 1

marks >= 90

↓

88 >= 90

↓

false

------------------------------------------------------------

Condition 2

marks >= 75

↓

88 >= 75

↓

true

↓

Print

Grade : B

↓

Skip remaining conditions

============================================================================
Dry Run
============================================================================

Step 1:
marks = 88

Step 2:
Evaluate

88 >= 90

↓

false

Step 3:
Evaluate

88 >= 75

↓

true

Step 4:
Print

Grade : B

Step 5:
Skip

marks >= 60

marks >= 35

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
| marks = 88                   |
+------------------------------+

The JVM reads the value of 'marks'
from Stack Memory.

Each condition is checked sequentially.

After finding the first true condition,
the remaining conditions are ignored.

============================================================================
Try It Yourself
============================================================================

Change marks to:

95
76
65
45
20

Questions:

1. Which grade is assigned to 95?

2. What happens when marks are exactly 75?

3. Why is the 90+ condition checked before 75+?

============================================================================
Condition Evaluation Table
============================================================================

| Marks | First True Condition | Output |
|-------:|----------------------|--------|
| 95 | marks >= 90 | Grade A |
| 88 | marks >= 75 | Grade B |
| 70 | marks >= 60 | Grade C |
| 45 | marks >= 35 | Grade D |
| 20 | else | Fail |

============================================================================
Common Beginner Mistake
============================================================================

Incorrect:

if (marks >= 35) {
    System.out.println("Grade D");
}
else if (marks >= 60) {
    System.out.println("Grade C");
}
else if (marks >= 75) {
    System.out.println("Grade B");
}
else if (marks >= 90) {
    System.out.println("Grade A");
}

Problem:

A student scoring 95 marks satisfies
the first condition (marks >= 35).

Therefore,

the JVM never checks the remaining conditions.

Correct:

Always write the highest range first.

============================================================================
Real-World Applications
============================================================================

Grade classification is used in:

• Schools
• Colleges
• Universities
• Online Learning Platforms
• Certification Systems
• Competitive Examination Portals
• Student Management Software

============================================================================
Key Takeaway
============================================================================

The if-else-if ladder is perfect
for classifying values into multiple categories.

Always arrange overlapping conditions
from the highest (most specific)
to the lowest (least specific).

The JVM stops checking conditions
after finding the first true condition.
*/
