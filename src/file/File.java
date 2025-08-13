package file;

/**
 * 3. Файловая система
 * Абстрактный класс File
 * с полями name и
 * абстрактным методом long getSize().
 * Реализации:
 * TextFile с полем content (строка).
 * ImageFile с полями width, height, bytesPerPixel.
 * Реализуйте метод getSize() в каждом классе. Напишите метод, который считает общий размер всех файлов в массиве File[].
 */

public abstract class File {
    private String name;

    public File(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public abstract long getSize();
}
