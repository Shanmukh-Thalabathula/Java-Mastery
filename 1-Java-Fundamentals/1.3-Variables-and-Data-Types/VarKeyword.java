/**
 * VarKeyword.java
 *
 * Demonstrates the 'var' keyword introduced in Java 10.
 *
 * The compiler automatically infers the variable type.
 */

public class VarKeyword {

    public static void main(String[] args) {

        System.out.println("========== var Keyword ==========\n");

        // String
        var name = "Shanmukh";

        // Integer
        var age = 21;

        // Double
        var cgpa = 8.75;

        // Boolean
        var isPlaced = false;

        // Character
        var grade = 'A';

        System.out.println("Name      : " + name);
        System.out.println("Age       : " + age);
        System.out.println("CGPA      : " + cgpa);
        System.out.println("Placed    : " + isPlaced);
        System.out.println("Grade     : " + grade);

        System.out.println();

        // Type Inference
        var number = 100;

        System.out.println("Value : " + number);

        // Display the inferred type
        System.out.println("Type  : " + ((Object) number).getClass().getSimpleName());

        System.out.println();

        System.out.println("===== Rules of var =====");
        System.out.println("1. Can only be used for local variables.");
        System.out.println("2. Variable must be initialized.");
        System.out.println("3. Cannot initialize with null.");
        System.out.println("4. Cannot be used as a class field.");
        System.out.println("5. Cannot be used as a method parameter.");
    }
}