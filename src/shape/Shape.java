package shape;

/**
 * 1. Фигуры
 * Создайте абстрактный класс Shape
 * с абстрактным методом double area() и
 * методом void displayArea().
 */
public abstract class Shape {

    public abstract double area();

    public void displayArea() {
        System.out.printf("Площадь фигуры: %s\n", this.area());
    }
}
