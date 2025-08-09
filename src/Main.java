import shape.Circle;
import shape.Rectangle;
import shape.Shape;

public class Main {
    /**
     * 2. Звуки
     * Создайте интерфейс SoundEmitter с методом void makeSound().
     * Реализуйте его в классах:
     * Dog
     * AlarmClock
     * CarHorn
     * Создайте метод playAllSounds(SoundEmitter[] devices), который вызывает makeSound() у каждого объекта. Покажите преимущества интерфейсов.
     *
     * 3. Файловая система
     * Абстрактный класс File с полями name и абстрактным методом long getSize().
     * Реализации:
     * TextFile с полем content (строка).
     * ImageFile с полями width, height, bytesPerPixel.
     * Реализуйте метод getSize() в каждом классе. Напишите метод, который считает общий размер всех файлов в массиве File[].
     *
     * 4. Транспорт
     * Абстрактный класс Transport с полем speed и абстрактным методом void move().
     * Подклассы:
     * Bicycle
     * Airplane
     * В каждом классе реализуйте move() с описанием движения. Создайте метод startRace(Transport[] vehicles), который вызывает move().
     */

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
         */


    }
}