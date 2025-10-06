// Assignment #7: Abstract Classes & Interfaces
// Challenge #2 by Leon Harb

public class TestGeometricObject {
    public static void main(String[] args) {
        GeometricObject r1 = new Rectangle(5, 10);  // area = 50
        GeometricObject c1 = new Circle(4);         // area ≈ 50.27

        System.out.printf("Rectangle area: %.2f\n", r1.getArea());
        System.out.printf("Circle area: %.2f\n", c1.getArea());

        System.out.println("Is rectangle > circle? " + r1.isGreater(c1));
        System.out.println("Is rectangle < circle? " + r1.isLess(c1));
        System.out.println("Is rectangle == circle? " + r1.equals(c1));
    }
}
