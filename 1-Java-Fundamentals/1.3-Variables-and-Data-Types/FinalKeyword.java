/**
 * FinalKeyword.java
 *
 * Demonstrates the use of the final keyword.
 *
 * The final keyword is used to make a variable constant.
 * Once assigned a value, it cannot be changed.
 */

public class FinalKeyword {

    public static void main(String[] args) {

        System.out.println("========== final Keyword ==========\n");

        // final variable
        final double PI = 3.14159265359;

        System.out.println("Value of PI : " + PI);

        // Uncommenting the next line will cause a compilation error.
        // PI = 3.14;

        final String COMPANY_NAME = "OpenAI";

        System.out.println("Company Name : " + COMPANY_NAME);

        final int MAX_USERS = 100;

        System.out.println("Maximum Users : " + MAX_USERS);

        System.out.println();

        System.out.println("===== Why use final? =====");
        System.out.println("✔ Prevents accidental modification.");
        System.out.println("✔ Makes the code safer.");
        System.out.println("✔ Used for constants.");
        System.out.println("✔ Improves code readability.");
    }
}