/*Method overloading means several methods in the same class share a name but have different parameter lists. Method overriding means a subclass supplies its own version of a method it inherited, with the same name and same parameters. */
public class ShapeMain {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(2),
                new Square(3),
                new Triangle(4, 5)
        };

        for (Shape s : shapes) {
            System.out.printf("%-9s area = %.2f%n", s.name(), s.area());
        }

        Shape big = Shape.largest(shapes);
        System.out.printf("Largest: %s (%.2f)%n", big.name(), big.area());
    }
}