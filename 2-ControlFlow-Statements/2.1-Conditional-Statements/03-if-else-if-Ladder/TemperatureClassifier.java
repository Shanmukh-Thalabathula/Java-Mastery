
/**
 * ============================================================================
 * Java-Mastery
 * Topic       : Conditional Statements
 * Lesson      : 03 - if-else-if Ladder
 * File        : TemperatureClassifier.java
 * Difficulty  : Beginner
 * ============================================================================
 *
 * Description:
 * ------------
 * This program classifies the weather based on temperature
 * using the if-else-if ladder.
 *
 * Temperature Categories:
 *
 * Below 15°C  -> Cold
 * 15°C–25°C   -> Pleasant
 * 26°C–35°C   -> Warm
 * Above 35°C  -> Very Hot
 *
 * The JVM evaluates each condition from top to bottom.
 * As soon as one condition becomes true, its block executes,
 * and the remaining conditions are skipped.
 *
 * Learning Objectives:
 * --------------------
 * ✔ Learn how to classify temperature into multiple ranges.
 * ✔ Understand sequential condition evaluation.
 * ✔ Observe that exactly one category is selected.
 * ✔ Apply the if-else-if ladder to a real-world scenario.
 */

public class TemperatureClassifier {

    public static void main(String[] args) {

        // Store the current temperature
        int temperature = 32;

        // Display the temperature
        System.out.println("Temperature : " + temperature + "°C");

        /*
         * Classify the weather based on temperature.
         */
        if (temperature < 15) {
            System.out.println("Weather : Cold");
        } else if (temperature <= 25) {
            System.out.println("Weather : Pleasant");
        } else if (temperature <= 35) {
            System.out.println("Weather : Warm");
        } else {
            System.out.println("Weather : Very Hot");
        }

        // Executes after the ladder finishes
        System.out.println("Program Finished.");
    }
}

/*
============================================================================
Expected Output
============================================================================

Temperature : 32°C
Weather : Warm
Program Finished.

============================================================================
How the Program Works
============================================================================

Condition 1

temperature < 15

↓

32 < 15

↓

false

------------------------------------------------------------

Condition 2

temperature <= 25

↓

32 <= 25

↓

false

------------------------------------------------------------

Condition 3

temperature <= 35

↓

32 <= 35

↓

true

↓

Print

Weather : Warm

↓

Skip remaining conditions

============================================================================
Dry Run
============================================================================

Step 1:
temperature = 32

Step 2:
Evaluate

32 < 15

↓

false

Step 3:
Evaluate

32 <= 25

↓

false

Step 4:
Evaluate

32 <= 35

↓

true

Step 5:
Print

Weather : Warm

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

+----------------------------------+
|            main()                |
|----------------------------------|
| temperature = 32                 |
+----------------------------------+

The JVM reads the value of 'temperature'
from Stack Memory.

Each condition is evaluated in sequence.

Once a condition becomes true,
the remaining conditions are skipped.

============================================================================
Try It Yourself
============================================================================

Change temperature to:

10
15
25
26
35
40

Questions:

1. Which category is displayed for 15°C?

2. What happens when the temperature is exactly 35°C?

3. Why is 40°C classified as "Very Hot"?

============================================================================
Condition Evaluation Table
============================================================================

| Temperature | First True Condition | Output |
|------------:|----------------------|--------|
| 10°C | temperature < 15 | Cold |
| 20°C | temperature <= 25 | Pleasant |
| 32°C | temperature <= 35 | Warm |
| 40°C | else | Very Hot |

============================================================================
Real-World Applications
============================================================================

Temperature classification is used in:

• Weather Forecasting Systems
• Smart Air Conditioners
• Climate Monitoring Software
• Agriculture Applications
• Industrial Temperature Monitoring
• Smart Home Automation
• Environmental Research

============================================================================
Key Takeaway
============================================================================

The if-else-if ladder is useful for
classifying values into multiple ranges.

Each condition is checked
from top to bottom.

The first condition that evaluates
to true determines the output.

Exactly one weather category
is selected for every temperature.
*/
