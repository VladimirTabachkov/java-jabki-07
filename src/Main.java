public class Main {
    /**
     * 1. Фигуры
     * Создайте абстрактный класс Shape с абстрактным методом double area() и методом void displayArea().
     * Создайте классы-наследники:
     * Circle с полем radius.
     * Rectangle с полями width и height.
     * Cоздайте массив Shape[], заполните его экземплярами и вызовите displayArea() для каждого элемента (полиморфизм).
     *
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
        System.out.printf("Hello and welcome!");
    }
}