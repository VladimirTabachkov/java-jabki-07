package shape;

/**
 * 1. Фигуры
 * Создайте класс-наследник Circle
 * с полем radius.
 */

public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return this.radius;
    }

    @Override
    public double area() {
        return Math.PI * this.radius * this.radius;
    }
}
