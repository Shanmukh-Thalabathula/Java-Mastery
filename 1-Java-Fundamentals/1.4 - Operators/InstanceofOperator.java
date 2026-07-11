/**
 * instanceof Operator
 */

public class InstanceofOperator {

    public static void main(String[] args) {

        String language = "Java";

        System.out.println(language instanceof String);

        Object obj = language;

        System.out.println(obj instanceof Object);

        System.out.println(obj instanceof String);
    }
}