/**
 * VariableScope.java
 *
 * Demonstrates:
 * 1. Instance Variables
 * 2. Static Variables
 * 3. Local Variables
 * 4. Method Parameters
 */

class Student {

    // Instance Variable
    String name;

    // Static Variable
    static int studentCount = 0;

    Student(String name) {
        this.name = name;
        studentCount++;
    }

    void displayDetails(int rollNumber) {

        // Local Variable
        String college = "ABC Engineering College";

        System.out.println("---------------------------");
        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNumber);
        System.out.println("College      : " + college);
    }

    static void displayStudentCount() {
        System.out.println("\nTotal Students Created : " + studentCount);
    }
}

public class VariableScope {

    public static void main(String[] args) {

        Student student1 = new Student("Shanmukh");
        Student student2 = new Student("Rahul");
        Student student3 = new Student("Priya");

        student1.displayDetails(101);
        student2.displayDetails(102);
        student3.displayDetails(103);

        Student.displayStudentCount();

        System.out.println("\n===== Scope Summary =====");
        System.out.println("Local Variable    -> Accessible only inside the method.");
        System.out.println("Instance Variable -> Separate copy for every object.");
        System.out.println("Static Variable   -> Shared among all objects.");
        System.out.println("Parameter Variable -> Exists only during method execution.");
    }
}