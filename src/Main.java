import shape.Circle;
import shape.Rectangle;
import shape.Shape;

public class Main {

    public static void main(String[] args) {

        /**
         * 1. Фигуры
         * Cоздайте массив Shape[], заполните его экземплярами и вызовите displayArea() для каждого элемента (полиморфизм).
         */
        Shape[] shapes = {
                new Circle(5),
                new Circle(7),
                new Rectangle(5, 4),
                new Rectangle(7, 8)
        };
        for (Shape shape : shapes) {
            shape.displayArea();
        }

        /**
         * 2. Звуки
         * Создайте метод playAllSounds(SoundEmitter[] devices), который вызывает makeSound() у каждого объекта. Покажите преимущества интерфейсов.
         */

        /**
         * 3. Файловая система
         * Реализуйте метод getSize() в каждом классе. Напишите метод, который считает общий размер всех файлов в массиве File[].
         */

        /**
         * 4. Транспорт
         * В каждом классе реализуйте move() с описанием движения. Создайте метод startRace(Transport[] vehicles), который вызывает move().
         */


    }
}