package B1;

public class Main {
    public static Shape[] shapes = new Shape[2];
    public static void main(String[] args) {
        shapes[0] = new Circle(5, "Circle1");
        shapes[1] = new Rectangle("Rectangle1", 4, 6);

        for (Shape shape : shapes) {
            shape.displayInfo();
            System.out.printf("\nArea: %.2f\n", shape.getArea());
            System.out.printf("Perimeter: %.2f\n", shape.getPerimeter());
            if (shape instanceof Drawable) {
                ((Drawable) shape).draw();
            }
            System.out.println();
        }

    }
}
