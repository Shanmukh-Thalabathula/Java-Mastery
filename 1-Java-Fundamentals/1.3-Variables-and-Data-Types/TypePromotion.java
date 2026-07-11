/**
 * TypePromotion.java
 *
 * Demonstrates Java Type Promotion.
 *
 * Type Promotion is the automatic conversion of smaller data types
 * into larger data types during arithmetic operations.
 */

public class TypePromotion {

    public static void main(String[] args) {

        System.out.println("========== Java Type Promotion ==========\n");

        // Example 1
        byte a = 10;
        byte b = 20;

        int result1 = a + b;

        System.out.println("byte + byte = int");
        System.out.println(a + " + " + b + " = " + result1);

        System.out.println();

        // Example 2
        short s = 1000;

        int result2 = s + 200;

        System.out.println("short + int = int");
        System.out.println(s + " + 200 = " + result2);

        System.out.println();

        // Example 3
        char ch = 'A';

        int result3 = ch + 10;

        System.out.println("char + int = int");
        System.out.println("'" + ch + "' + 10 = " + result3);

        System.out.println();

        // Example 4
        int num = 25;
        double decimal = 10.5;

        double result4 = num + decimal;

        System.out.println("int + double = double");
        System.out.println(num + " + " + decimal + " = " + result4);

        System.out.println();

        // Example 5
        float f = 12.5f;
        long l = 500L;

        float result5 = f + l;

        System.out.println("float + long = float");
        System.out.println(f + " + " + l + " = " + result5);

        System.out.println();

        // Example 6
        int x = 15;
        long y = 25L;

        long result6 = x + y;

        System.out.println("int + long = long");
        System.out.println(x + " + " + y + " = " + result6);

        System.out.println();

        System.out.println("===== Important Notes =====");
        System.out.println("byte + byte  -> int");
        System.out.println("short + short -> int");
        System.out.println("char + char -> int");
        System.out.println("int + long -> long");
        System.out.println("long + float -> float");
        System.out.println("float + double -> double");
    }
}