public class CommandLineArguments {

    public static void main(String[] args) {

        System.out.println("Number of Arguments: " + args.length);

        for (String argument : args) {
            System.out.println(argument);
        }

    }

}