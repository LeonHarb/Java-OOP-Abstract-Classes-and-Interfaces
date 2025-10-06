// Assignment #7: Abstract Classes & Interfaces
// Challenge #2 by Leon Harb

public class Rectangle extends GeometricObject {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public boolean isGreater(GeometricObject other) {
        return this.getArea() > other.getArea();
    }

    @Override
    public boolean isLess(GeometricObject other) {
        return this.getArea() < other.getArea();
    }

    @Override
    public boolean equals(GeometricObject other) {
        return this.getArea() == other.getArea();
    }
}
