/**
 * PrimitiveDataTypes.java
 *
 * Demonstrates all primitive data types in Java.
 *
 * Primitive data types store actual values directly in memory.
 */

public class PrimitiveDataTypes {

    public static void main(String[] args) {

        // Integer Types
        byte byteValue = 100;
        short shortValue = 30000;
        int intValue = 2000000000;
        long longValue = 9000000000L;

        // Floating Point Types
        float floatValue = 45.75f;
        double doubleValue = 98765.4321;

        // Character Type
        char grade = 'A';

        // Boolean Type
        boolean isJavaFun = true;

        System.out.println("========== Primitive Data Types ==========\n");

        System.out.println("byte    : " + byteValue);
        System.out.println("short   : " + shortValue);
        System.out.println("int     : " + intValue);
        System.out.println("long    : " + longValue);

        System.out.println();

        System.out.println("float   : " + floatValue);
        System.out.println("double  : " + doubleValue);

        System.out.println();

        System.out.println("char    : " + grade);
        System.out.println("boolean : " + isJavaFun);
    }
}