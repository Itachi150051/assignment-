import java.util.Scanner;

// A constructor builds an object and sets its starting values.
// A method is an action the object performs after it already exists.
//
// Here the user decides which constructor to use and what values to give it.
public class RectangleMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("How do you want to create the rectangle?");
        System.out.println("1 - Default (1 x 1)");
        System.out.println("2 - Square (one side)");
        System.out.println("3 - Rectangle (width and height)");
        System.out.print("Your choice: ");
        String choice = sc.next();

        Rectangle r;
        switch (choice) {
            case "1":
                r = new Rectangle(); // no-argument constructor
                break;
            case "2":
                double side = readPositive(sc, "Side length: ");
                r = new Rectangle(side); // one-argument constructor
                break;
            case "3":
                double width = readPositive(sc, "Width: ");
                double height = readPositive(sc, "Height: ");
                r = new Rectangle(width, height); // two-argument constructor
                break;
            default:
                System.out.println("Invalid choice, using the default 1 x 1.");
                r = new Rectangle();
        }

        System.out.println("\nCreated rectangle: " + r);
        System.out.println("Area      = " + r.area());
        System.out.println("Perimeter = " + r.perimeter());

        // scale(factor): both sides multiplied by the same number
        double factor = readPositive(sc, "\nScale both sides by: ");
        r.scale(factor);
        System.out.println("After scale(" + factor + "): " + r);

        // scale(fx, fy): width and height scaled separately
        double fx = readPositive(sc, "\nScale width by: ");
        double fy = readPositive(sc, "Scale height by: ");
        r.scale(fx, fy);
        System.out.println("After scale(" + fx + ", " + fy + "): " + r);

        System.out.println("\nFinal area      = " + r.area());
        System.out.println("Final perimeter = " + r.perimeter());

        sc.close();
    }

    // Keeps asking until the user types a number greater than 0
    private static double readPositive(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                double value = sc.nextDouble();
                if (value > 0) {
                    return value;
                }
            } else {
                sc.next(); // throw away the invalid text
            }
            System.out.println("Please enter a number greater than 0.");
        }
    }
}