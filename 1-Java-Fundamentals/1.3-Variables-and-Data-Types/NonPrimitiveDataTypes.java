/**
 * NonPrimitiveDataTypes.java
 *
 * Demonstrates Non-Primitive (Reference) Data Types.
 *
 * Non-Primitive types store references (addresses)
 * instead of actual values.
 */

public class NonPrimitiveDataTypes {

    public static void main(String[] args) {

        // String
        String name = "Shanmukh";

        // Array
        int[] marks = {85, 90, 95};

        // Object
        Student student = new Student();

        student.name = "Rahul";
        student.age = 20;

        System.out.println("========== Non Primitive Data Types ==========\n");

        System.out.println("String : " + name);

        System.out.println("\nArray Elements");

        for (int mark : marks) {
            System.out.println(mark);
        }

        System.out.println("\nObject");

        student.display();
    }
}

class Student {

    String name;
    int age;

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }

}