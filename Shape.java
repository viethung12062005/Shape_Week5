/**
 * Abstract Shape class
 *
 * @author Tran Viet Hung
 */
public abstract class Shape {
    protected Point centerPoint;
    private static int shapeCount = 0;

    // Constructor
    public Shape(Point centerPoint) {
        this.centerPoint = centerPoint;
        shapeCount++;
    }

    public Point getCenterPoint() {
        return centerPoint;
    }

    public static int getShapeCount() {
        return shapeCount;
    }

    // Abstract methods for subclasses
    public abstract double getArea();
    public abstract double getPerimeter();

    @Override
    public String toString() {
        return "Shape centered at " + centerPoint;
    }
}
