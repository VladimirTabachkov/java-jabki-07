package file;

/**
 * 3. Файловая система
 * Реализации:
 * ImageFile с полями width, height, bytesPerPixel.
 */

public class ImageFile extends File {
    private int width;
    private int height;
    private int bytesPerPixel;

    public ImageFile(String name, int width, int height, int bytesPerPixel) {
        super(name);
        this.width = width;
        this.height = height;
        this.bytesPerPixel = bytesPerPixel;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int getBytesPerPixel() {
        return this.bytesPerPixel;
    }

    @Override
    public long getSize() {
        return this.height * this.width * this.bytesPerPixel;
    }
}
