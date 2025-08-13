import file.File;
import file.ImageFile;
import file.TextFile;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import sound.AlarmClock;
import sound.CarHorn;
import sound.Dog;
import sound.SoundEmitter;
import vehicle.Airplane;
import vehicle.Bicycle;
import vehicle.Transport;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class MainTest {
    @Test
    public void testPlayAllSounds() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        Main.playAllSounds(new SoundEmitter[]{new AlarmClock(), new CarHorn(), new Dog()});
        Assertions.assertEquals("Пик-пик\r\nБи-и-и-п\r\nГ-А-А-В!", outputStream.toString().trim());
    }

    @Test
    public void testGetFilesSize() {
        File[] files = {
                new TextFile("Text.txt", "Первый текст"),
                new ImageFile("Picture.jpg", 1024, 768, 8),
        };
        Assertions.assertEquals(6291468, Main.getSumFilesSize(files));
    }

    @Test
    public void testStartRace() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        Main.startRace(new Transport[]{new Airplane(250), new Bicycle(50), new Bicycle(70), new Airplane(190)});
        Assertions.assertEquals(
                "Аэроплан летит со скоростью 250 км/ч\n" +
                        "Велосипедист едет со скоростью 50 км/ч\n" +
                        "Велосипедист едет со скоростью 70 км/ч\n" +
                        "Аэроплан летит со скоростью 190 км/ч", outputStream.toString().trim());
    }
}