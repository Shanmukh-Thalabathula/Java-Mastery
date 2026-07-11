/**
 * TypeCasting.java
 *
 * Demonstrates:
 * 1. Implicit Casting (Widening)
 * 2. Explicit Casting (Narrowing)
 * 3. Character and Integer conversion
 */

public class TypeCasting {

    public static void main(String[] args) {

        System.out.println("========== Implicit Casting ==========\n");

        int number = 100;

        double doubleValue = number;

        System.out.println("Integer Value : " + number);
        System.out.println("Double Value  : " + doubleValue);

        System.out.println("\n========== Explicit Casting ==========\n");

        double price = 99.99;

        int integerPrice = (int) price;

        System.out.println("Double : " + price);
        System.out.println("Integer: " + integerPrice);

        System.out.println("\n========== Character to Integer ==========\n");

        char letter = 'A';

        int ascii = letter;

        System.out.println("Character : " + letter);
        System.out.println("ASCII     : " + ascii);

        System.out.println("\n========== Integer to Character ==========\n");

        int value = 66;

        char character = (char) value;

        System.out.println("Integer : " + value);
        System.out.println("Character : " + character);

        System.out.println("\n========== Data Loss ==========\n");

        double salary = 45231.89;

        int roundedSalary = (int) salary;

        System.out.println("Original Salary : " + salary);
        System.out.println("After Casting   : " + roundedSalary);
    }
}