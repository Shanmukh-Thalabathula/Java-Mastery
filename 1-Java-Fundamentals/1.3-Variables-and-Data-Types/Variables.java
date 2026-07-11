/**
 * File Name : 01_Variables.java
 * Topic     : Variables in Java
 * Author    : Java-Mastery
 *
 * This program demonstrates:
 * 1. Variable declaration
 * 2. Variable initialization
 * 3. Variable assignment
 * 4. Printing variables
 */

public class Variables {

    public static void main(String[] args) {

        // -------------------------------
        // Variable Declaration
        // -------------------------------

        int age;

        // -------------------------------
        // Variable Initialization
        // -------------------------------

        age = 21;

        // -------------------------------
        // Variable Declaration + Initialization
        // -------------------------------

        String name = "Shanmukh";
        double cgpa = 8.75;
        char grade = 'A';
        boolean isStudent = true;

        // -------------------------------
        // Display Values
        // -------------------------------

        System.out.println("----- Student Details -----");
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("CGPA       : " + cgpa);
        System.out.println("Grade      : " + grade);
        System.out.println("Student    : " + isStudent);

        // -------------------------------
        // Reassigning Variable
        // -------------------------------

        age = 22;

        System.out.println();
        System.out.println("After Birthday");
        System.out.println("Updated Age: " + age);
    }
}