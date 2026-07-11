
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 01 - if Statement
 * File        : TemperatureChecker.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program checks whether the temperature has crossed a predefined limit.
 *
 * If the temperature is greater than 40°C, the program displays a warning
 * message.
 *
 * Since this lesson focuses only on the 'if' statement, no message is
 * displayed when the condition is false.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn to compare a value with a threshold.
 * ✔ Understand the '>' operator in real-world scenarios.
 * ✔ Observe how the JVM executes an if statement.
 * ✔ Learn how decision-making is used in monitoring systems.
 */

public class TemperatureChecker {

    public static void main(String[] args) {

        // Current temperature in degree Celsius
        int temperature = 42;

        // Display the current temperature
        System.out.println("Current Temperature : " + temperature + "°C");

        /*
         * Check whether the temperature exceeds 40°C.
         *
         * If the condition is true,
         * display a warning message.
         */
        if (temperature > 40) {
            System.out.println("Warning: High Temperature Detected!");
        }

        // Executes regardless of the condition
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Current Temperature : 42°C
Warning: High Temperature Detected!
Program Finished.

============================================================================
How the Condition Works
============================================================================

Condition:

temperature > 40

↓

42 > 40

↓

true

↓

Execute the if block

============================================================================
Dry Run
============================================================================

Step 1:
temperature = 42

Step 2:
Evaluate

42 > 40

↓

true

Step 3:
Enter the if block.

Print:

Warning: High Temperature Detected!

Step 4:
Exit the if block.

Step 5:
Print:

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory

+--------------------------------+
|            main()              |
|--------------------------------|
| temperature = 42               |
+--------------------------------+

The JVM reads the value of 'temperature'
from Stack Memory.

It evaluates:

42 > 40

Since the result is true,
the statements inside the if block execute.

============================================================================
Try It Yourself
============================================================================

Change the temperature to:

35
40
45
50

Questions:

1. Does the warning appear when the temperature is exactly 40°C?

2. Why?

3. What happens when the temperature is less than 40°C?

============================================================================
Real-World Applications
============================================================================

Threshold checks are widely used in:

• Weather Monitoring Systems
• Air Conditioners
• Industrial Temperature Sensors
• Fire Alarm Systems
• Smart Home Devices
• Medical Equipment
• Data Center Cooling Systems
• IoT Monitoring Applications

============================================================================
Key Takeaway
============================================================================

An if statement is commonly used to monitor values against
predefined limits.

When the condition becomes true,
the program immediately performs the required action.

This type of logic is used extensively in real-world software
for alerts, notifications, and safety systems.
*/