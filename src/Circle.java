// Assignment #7: Abstract Classes & Interfaces
// Challenge #2 by Leon Harb

public class Circle extends GeometricObject {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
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
