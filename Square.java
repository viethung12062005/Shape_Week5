/**
 * Square class extends Rectangle.
 *
 * @author Tran Viet Hung
 */
public class Square extends Rectangle {

    // Constructor
    public Square(Point centerPoint, double side) {
        super(centerPoint, side, side);
    }

    @Override
    public String toString() {
        return "Square[center=" + centerPoint +
                ", side=" + width +
                ", area=" + getArea() +
                ", perimeter=" + getPerimeter() + "]";
    }
}
