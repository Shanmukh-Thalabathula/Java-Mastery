/**
 * Literals.java
 *
 * Demonstrates different types of literals in Java.
 */

public class Literals {

    public static void main(String[] args) {

        System.out.println("========== Java Literals ==========\n");

        // Integer Literal
        int decimal = 100;

        // Binary Literal
        int binary = 0b1010;

        // Octal Literal
        int octal = 012;

        // Hexadecimal Literal
        int hexadecimal = 0x1A;

        // Long Literal
        long population = 8000000000L;

        // Float Literal
        float price = 99.99f;

        // Double Literal
        double salary = 45678.987;

        // Character Literal
        char grade = 'A';

        // Boolean Literal
        boolean isJavaEasy = true;

        // String Literal
        String language = "Java";

        System.out.println("Decimal Integer : " + decimal);
        System.out.println("Binary Literal  : " + binary);
        System.out.println("Octal Literal   : " + octal);
        System.out.println("Hex Literal     : " + hexadecimal);

        System.out.println();

        System.out.println("Long Literal    : " + population);
        System.out.println("Float Literal   : " + price);
        System.out.println("Double Literal  : " + salary);

        System.out.println();

        System.out.println("Character Literal : " + grade);
        System.out.println("Boolean Literal   : " + isJavaEasy);
        System.out.println("String Literal    : " + language);

        System.out.println();

        // Numeric literals with underscores
        int amount = 1_00_00_000;

        System.out.println("Number with Underscores : " + amount);
    }
}