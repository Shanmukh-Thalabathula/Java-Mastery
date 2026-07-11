
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 01 - if Statement
 * File        : NestedScopeExample.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program demonstrates the concept of variable scope inside an
 * if statement.
 *
 * Variables declared inside an if block are called local block variables.
 *
 * They are accessible only within that block and cannot be accessed
 * outside of it.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Understand variable scope.
 * ✔ Learn block-level scope in Java.
 * ✔ Observe the lifetime of local variables.
 * ✔ Understand how the Stack Memory changes during execution.
 */

public class NestedScopeExample {

    public static void main(String[] args) {

        // Variable declared inside the main() method.
        int age = 20;

        System.out.println("Age : " + age);

        /*
         * Check whether the person is an adult.
         */
        if (age >= 18) {

            // Variable declared inside the if block.
            String message = "You are an Adult.";

            System.out.println(message);
        }

        /*
         * The following statement would cause a compilation error
         * because 'message' exists only inside the if block.
         */

        // System.out.println(message);

        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Age : 20
You are an Adult.
Program Finished.

============================================================================
Scope of Variables
============================================================================

Variable:

age

Declared inside:

main()

Scope:

Entire main() method.

------------------------------------------------------------

Variable:

message

Declared inside:

if block

Scope:

Only inside the if block.

It cannot be accessed outside the braces.

============================================================================
Dry Run
============================================================================

Step 1:

Create variable

age = 20

↓

Step 2:

Evaluate

20 >= 18

↓

true

↓

Enter the if block.

↓

Create variable

message = "You are an Adult."

↓

Print:

You are an Adult.

↓

Exit the if block.

↓

The variable 'message' is no longer accessible.

↓

Print:

Program Finished.

============================================================================
Memory Representation
============================================================================

Before entering the if block

Stack Memory

+------------------------------------+
|              main()                |
|------------------------------------|
| age = 20                           |
+------------------------------------+

------------------------------------------------------------

Inside the if block

+------------------------------------+
|              main()                |
|------------------------------------|
| age = 20                           |
|------------------------------------|
| message = "You are an Adult."      |
+------------------------------------+

------------------------------------------------------------

After leaving the if block

+------------------------------------+
|              main()                |
|------------------------------------|
| age = 20                           |
+------------------------------------+

The variable 'message' goes out of scope
after the closing brace of the if block.

============================================================================
Try It Yourself
============================================================================

1. Change age to:

15

Question:

Does the variable 'message' get created?

------------------------------------------------------------

2. Uncomment the following line:

System.out.println(message);

What happens?

Answer:

The program fails to compile because
'message' is outside its scope.

============================================================================
Real-World Importance
============================================================================

Understanding variable scope helps you:

• Write clean code
• Avoid naming conflicts
• Reduce memory usage
• Improve program readability
• Prevent compilation errors

Every professional Java developer must understand
variable scope before learning methods,
loops, exception handling, and object-oriented programming.

============================================================================
Key Takeaway
============================================================================

Variables declared inside an if block are called
block-scoped variables.

They exist only while the JVM is executing
that block.

After the block ends, those variables
cannot be accessed.

Always declare variables in the smallest
scope where they are needed.
*/