
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 04 - Nested if Statement
 * File        : CollegeAdmission.java
 * Difficulty  : Beginner to Intermediate
 * ============================================================================
 *
 * Description:
 * ------------
 * This program simulates a college admission process
 * using Nested if statements.
 *
 * Admission Process:
 *
 * 1. Verify whether the student passed the entrance exam.
 * 2. If the student passed, check the percentage.
 * 3. Grant admission if both conditions are satisfied.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand multi-level validation.
 * ✔ Learn how Nested if models admission systems.
 * ✔ Observe dependent execution.
 * ✔ Apply Nested if to educational software.
 */

public class CollegeAdmission {

    public static void main(String[] args) {

        // Student information
        boolean entranceExamPassed = true;
        int percentage = 88;

        System.out.println("========== College Admission ==========\n");

        /*
         * Step 1
         * Verify entrance examination result.
         */
        if (entranceExamPassed) {

            System.out.println("Entrance Exam : Passed");

            /*
             * Step 2
             * Check academic percentage.
             */
            if (percentage >= 75) {

                System.out.println("Percentage : " + percentage + "%");
                System.out.println("Admission Granted.");

            } else {

                System.out.println("Percentage : " + percentage + "%");
                System.out.println("Admission Denied (Minimum 75% Required).");

            }

        } else {

            System.out.println("Entrance Exam : Failed");
            System.out.println("Admission Denied.");

        }

        System.out.println("\nProgram Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

========== College Admission ==========

Entrance Exam : Passed
Percentage : 88%
Admission Granted.

Program Finished.

============================================================================
How the Program Works
============================================================================

Validation 1

Entrance Exam Passed?

↓

true

↓

Enter Outer Block

------------------------------------------------------------

Validation 2

percentage >= 75

↓

88 >= 75

↓

true

↓

Admission Granted

============================================================================
Dry Run
============================================================================

Step 1

entranceExamPassed = true

↓

Outer if executes

------------------------------------------------------------

Step 2

percentage = 88

↓

88 >= 75

↓

true

------------------------------------------------------------

Step 3

Print

Admission Granted.

============================================================================
Memory Representation
============================================================================

Stack Memory

+--------------------------------------+
|               main()                 |
|--------------------------------------|
| entranceExamPassed = true            |
| percentage = 88                      |
+--------------------------------------+

The JVM first checks whether
the entrance exam was passed.

Only then does it evaluate
the percentage requirement.

============================================================================
Execution Flow
============================================================================

Entrance Exam Passed?

↓

Yes

↓

Percentage ≥ 75?

↓

Yes

↓

Admission Granted

↓

End

============================================================================
Try It Yourself
============================================================================

Case 1

entranceExamPassed = false

Observe:

Percentage is never checked.

------------------------------------------------------------

Case 2

percentage = 70

Observe:

Entrance exam passes,
but admission is denied.

------------------------------------------------------------

Case 3

Try different percentages:

75
80
95
60

Observe the results.

============================================================================
Real-World Applications
============================================================================

Nested if statements are used in:

• University Admission Systems
• Scholarship Portals
• Competitive Examination Platforms
• Student Registration Systems
• Educational ERP Software
• Online Admission Portals
• Course Enrollment Systems

============================================================================
Important Observation
============================================================================

The percentage is evaluated
only after confirming that
the student passed the
entrance examination.

Checking the percentage
without qualifying the exam
would be unnecessary.

This dependency makes
Nested if the ideal solution.

============================================================================
Key Takeaway
============================================================================

Nested if statements model
step-by-step eligibility checks.

Each requirement is verified
only after the previous
requirement has been satisfied.

This mirrors the workflow
used by real admission systems.
*/
