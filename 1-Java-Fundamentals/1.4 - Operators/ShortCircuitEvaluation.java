/**
 * Demonstrates short-circuit evaluation.
 */

public class ShortCircuitEvaluation {

    public static void main(String[] args) {

        int number = 10;

        if (number > 5 && number++ > 20) {
            System.out.println("Inside if");
        }

        System.out.println(number);

        number = 10;

        if (number > 5 || number++ > 20) {
            System.out.println("Inside OR");
        }

        System.out.println(number);
    }
}