//Rectangle class
class Rectangle {
    private double length;
    private double width;

    // Constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Method to calculate area
    public double calculateArea() {
        return length * width;
    }

    // Getters and setters
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }
}

// Main class to demonstrate Rectangle usage
public class RectangleDemo {
    public static void main(String[] args) {
        // Create Rectangle objects
        Rectangle rect1 = new Rectangle(5.0, 3.0);
        Rectangle rect2 = new Rectangle(7.5, 4.2);

        // Calculate and display areas
        System.out.println("Rectangle 1 - Length: " + rect1.getLength() +
                ", Width: " + rect1.getWidth() +
                ", Area: " + rect1.calculateArea());

        System.out.println("Rectangle 2 - Length: " + rect2.getLength() +
                ", Width: " + rect2.getWidth() +
                ", Area: " + rect2.calculateArea());

        // Modify and recalculate
        rect1.setLength(8.0);
        System.out.println("After modification - Rectangle 1 Area: " + rect1.calculateArea());
    }
}