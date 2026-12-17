
import java.util.Scanner; // import statement imports the Scanner class from the java.util package.

public class App { // public declares access modifier, class instantiates the class, App is the name of the class.

    private static Scanner input; // scanner is a class, input is the variable, System.in is the input stream.

    public static void main(String[] args) { // public declares access modifier, static executes without instantiating an object, void returns null, main is the name of the method, String[] defines an array of strings, args is the varaible containing command-line arguments.
        try (Scanner scanner = new Scanner(System.in)) {
            input = scanner;
            while (true) {
                System.out.print("Which assignment would you like to run? ");
                if (!input.hasNextInt()) {
                    System.out.println("Invalid input.");
                    input.nextLine();
                    continue;
                }
                int assignment = input.nextInt();
                if (assignment == 0) {
                    System.out.println("Exiting program.");
                    break;
                }
                if (assignment < 0) {
                    System.out.println("Invalid assignment number.");
                    input.nextLine();
                    continue;
                }
                input.nextLine();

                try {
                    App.class.getDeclaredMethod("a" + assignment).invoke(null);
                } catch (NoSuchMethodException e) {
                    System.out.println("Assignment " + assignment + " does not exist.");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static void a1() {
        String name = "first";
        int age = 0;
        double energy = 0.0;
        float speed = 0.0f;
        boolean alive;
        if (age < 0 || energy <= 0.0) {
            alive = false;
        } else {
            alive = true;
        }
        System.out.println(name + " " + age + " " + energy + " " + speed + " " + alive);
    }

    private static void a2() {
        int lifespan = 100;
        double energy = 0.0;
        int age = 0;
        boolean alive = energy > 0.0 && age >= 0 && age < lifespan;
        System.out.println("Lifespan: " + lifespan + ", Energy: " + energy + ", Age: " + age + ", Alive: " + alive);
    }

    private static void a3() {
        System.out.print("What's your name? ");
        String name = input.nextLine();
        System.out.print("How old are you? ");
        int age = input.nextInt();
        System.out.print("How energetic are you on a scale of 0.0 to 999.99? ");
        double energy = input.nextDouble();
        System.out.print("How fast do you strive to be in life on a scale of 0.0 to 999.99? ");
        float speed = input.nextFloat();
        System.out.print("How old do you think you'll live to be? ");
        int lifespan = input.nextInt();
        boolean alive = energy > 0.0 && age >= 0 && age < lifespan;
        System.out.println("Name: " + name + ", Age: " + age + ", Energy: " + energy + ", Speed: " + speed + ", Lifespan: " + lifespan + ", Alive: " + alive);
    }
}
