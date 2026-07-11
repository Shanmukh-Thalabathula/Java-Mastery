/**
 * Unary Operators
 *
 * + Positive
 * - Negative
 * ++ Increment
 * -- Decrement
 * ! Logical NOT
 */

public class UnaryOperators {

    public static void main(String[] args) {

        int number = 10;

        System.out.println("Original : " + number);

        System.out.println("Post Increment : " + (number++));
        System.out.println("After Post Increment : " + number);

        System.out.println("Pre Increment : " + (++number));

        System.out.println("Post Decrement : " + (number--));

        System.out.println("After Post Decrement : " + number);

        boolean isJavaFun = true;

        System.out.println("Original Boolean : " + isJavaFun);
        System.out.println("Negated Boolean : " + (!isJavaFun));
    }
}