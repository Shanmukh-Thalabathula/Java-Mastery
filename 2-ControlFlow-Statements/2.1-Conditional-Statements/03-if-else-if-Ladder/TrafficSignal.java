
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 03 - if-else-if Ladder
 * File        : TrafficSignal.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program simulates a traffic signal system using
 * the if-else-if ladder.
 *
 * Traffic Signal Rules:
 *
 * Red    -> Stop
 * Yellow -> Get Ready
 * Green  -> Go
 * Any other value -> Invalid Signal
 *
 * The program compares String values using the equals() method.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to compare String values using equals().
 * ✔ Understand multiple decision paths using if-else-if.
 * ✔ Observe sequential condition evaluation.
 * ✔ Apply the if-else-if ladder to a real-world example.
 */

public class TrafficSignal {

    public static void main(String[] args) {

        // Store the traffic signal color
        String signal = "Yellow";

        // Display the signal
        System.out.println("Traffic Signal : " + signal);

        /*
         * Determine the action based on
         * the traffic signal.
         */
        if (signal.equals("Red")) {
            System.out.println("Action : Stop");
        } else if (signal.equals("Yellow")) {
            System.out.println("Action : Get Ready");
        } else if (signal.equals("Green")) {
            System.out.println("Action : Go");
        } else {
            System.out.println("Action : Invalid Signal");
        }

        // Executes after the ladder finishes
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Traffic Signal : Yellow
Action : Get Ready
Program Finished.

============================================================================
How the Program Works
============================================================================

Condition 1

signal.equals("Red")

↓

false

------------------------------------------------------------

Condition 2

signal.equals("Yellow")

↓

true

↓

Print

Action : Get Ready

↓

Skip remaining conditions

============================================================================
Dry Run
============================================================================

Step 1:
signal = "Yellow"

Step 2:
Evaluate

signal.equals("Red")

↓

false

Step 3:
Evaluate

signal.equals("Yellow")

↓

true

Step 4:
Print

Action : Get Ready

Step 5:
Skip

signal.equals("Green")

else

Step 6:
Print

Program Finished.

============================================================================
Memory Representation
============================================================================

Stack Memory                      Heap Memory

+------------------------+       +----------------------+
|         main()         |       |      "Yellow"       |
|------------------------|------>|                      |
| signal (reference)     |       +----------------------+
+------------------------+

The variable 'signal' stores a reference
to a String object in Heap Memory.

The equals() method compares the contents
of the String object.

============================================================================
Try It Yourself
============================================================================

Change the signal to:

"Red"

"Green"

"Blue"

"red"

Questions:

1. What happens when the signal is "Green"?

2. Why does "red" produce "Invalid Signal"?

3. Why do we use equals() instead of == ?

============================================================================
Condition Evaluation Table
============================================================================

| Signal | First True Condition | Output |
|--------|----------------------|--------|
| Red | signal.equals("Red") | Stop |
| Yellow | signal.equals("Yellow") | Get Ready |
| Green | signal.equals("Green") | Go |
| Blue | else | Invalid Signal |

============================================================================
Common Beginner Mistake
============================================================================

Incorrect:

if (signal == "Red") {
    System.out.println("Stop");
}

Although this may appear to work in some cases,
it compares object references rather than
the actual text.

Correct:

if (signal.equals("Red")) {
    System.out.println("Stop");
}

Always use equals() when comparing
the contents of String objects.

============================================================================
Real-World Applications
============================================================================

Traffic signal logic is used in:

• Smart Traffic Management Systems
• Driving Simulation Software
• Autonomous Vehicles
• Road Safety Applications
• Navigation Systems
• Traffic Control Training
• Smart City Solutions

============================================================================
Key Takeaway
============================================================================

The if-else-if ladder is not limited
to numeric comparisons.

It can also classify String values
using the equals() method.

The JVM checks each condition
from top to bottom.

The first matching condition
determines the program's output.
*/
