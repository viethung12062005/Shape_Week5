
/**
 * Circle class extends Shape.
 *
 * @author Tran Viet Hung
 */
public class Circle extends Shape {
    private double radius;

    // Constructor
    public Circle(Point centerPoint, double radius) {
        super(centerPoint);
        this.radius = radius;
    }

    // Calculate area
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // Calculate perimeter
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle[center=" + centerPoint +
                ", radius=" + radius +
                ", area=" + getArea() +
                ", perimeter=" + getPerimeter() + "]";
    }
}
