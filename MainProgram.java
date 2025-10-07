/**
 * Main program to test all shapes.
 *
 * @author Tran Viet Hung
 */
public class MainProgram {
    public static void main(String[] args) {
        // Create some shapes
        Shape s1 = new Rectangle(new Point(2, 3), 10, 6);
        Shape s2 = new Square(new Point(0, 0), 6);
        Shape s3 = new Circle(new Point(1, 1), 8);

        Shape[] shapes = { s1, s2, s3 };

        System.out.println(Shape.getShapeCount());

        // Print all shapes
        for (Shape s : shapes) {
            System.out.println(s);
        }

        // Print all center points
        for (Shape s : shapes) {
            System.out.println(s.getCenterPoint());
        }
    }
}
