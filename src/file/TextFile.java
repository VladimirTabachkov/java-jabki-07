package file;

/**
 * 3. Файловая система
 * Реализации:
 * TextFile с полем content (строка).
 */

public class TextFile extends File {
    private String content;

    public TextFile(String name, String content) {
        super(name);
        this.content = content;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public long getSize() {
        return this.content.length();
    }
}
