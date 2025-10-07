/**
 * Rectangle class extends Shape.
 *
 * @author Tran Viet Hung
 */
public class Rectangle extends Shape {
    protected double width;
    protected double height;

    // Constructor
    public Rectangle(Point centerPoint, double width, double height) {
        super(centerPoint);
        this.width = width;
        this.height = height;
    }

    // Calculate area
    @Override
    public double getArea() {
        return width * height;
    }

    // Calculate perimeter
    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle[center=" + centerPoint +
                ", width=" + width +
                ", height=" + height +
                ", area=" + getArea() +
                ", perimeter=" + getPerimeter() + "]";
    }
}
