public class Shape {
    public double area() { return 0; }
    public String name() { return "Shape"; }

    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) return null;

        Shape biggest = shapes[0];
        for (Shape s : shapes) {
            if (s.area() > biggest.area()) {
                biggest = s;
            }
        }
        return biggest;
    }
}
