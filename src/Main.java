
public class Main {

    public static void main(String[] args) {
        // Storing different shapes using superclass references to demonstrate runtime polymorphism
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle("Red", 5.0);
        shapes[1] = new Rectangle("Blue", 4.0, 6.0);
        shapes[2] = new Triangle("Green", 3.0, 4.0);

        // Iterating through the shapes to display operations and areas dynamically
        for (Shape shape : shapes) {
            shape.draw();
            System.out.printf("Area of the %s shape: %.2f%n", shape.getColor(), shape.calculateArea());
            System.out.println();
        }
    }
}
