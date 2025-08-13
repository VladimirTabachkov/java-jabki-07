import file.File;
import file.ImageFile;
import file.TextFile;
import shape.Circle;
import shape.Rectangle;
import shape.Shape;
import sound.AlarmClock;
import sound.CarHorn;
import sound.Dog;
import sound.SoundEmitter;
import vehicle.Airplane;
import vehicle.Bicycle;
import vehicle.Transport;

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
        playAllSounds(new SoundEmitter[]{new AlarmClock(), new CarHorn(), new Dog()});

        /**
         * 3. Файловая система
         * Реализуйте метод getSize() в каждом классе. Напишите метод, который считает общий размер всех файлов в массиве File[].
         */
        System.out.printf("Общий размер всех файлов: %s\n", getSumFilesSize(new File[]{new TextFile("File1.txt", "30201"), new ImageFile("Picture.jpg", 1024, 640, 2)}));

        /**
         * 4. Транспорт
         * В каждом классе реализуйте move() с описанием движения. Создайте метод startRace(Transport[] vehicles), который вызывает move().
         */
        startRace(new Transport[]{new Airplane(250), new Bicycle(50), new Bicycle(70), new Airplane(190)});
    }

    // Метод вызывает makeSound() у каждого объекта в списке
    public static void playAllSounds(SoundEmitter[] devices) {
        for (SoundEmitter device : devices) {
            device.makeSound();
        }
    }

    // Сумма размеров всех файлов в массиве File[]
    public static long getSumFilesSize(File[] files) {
        long size = 0;
        for (File file : files) {
            size += file.getSize();
        }
        return size;
    }

    // Mетод вызывает move() в массиве Transport[]
    public static void startRace(Transport[] vehicles) {
        for (Transport vehicle : vehicles) {
            vehicle.move();
        }
    }

}