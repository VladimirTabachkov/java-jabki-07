package sound;

/**
 * 2. Звуки
 * Реализовать интерфейс классе AlarmClock
 */

public class AlarmClock implements SoundEmitter {
    @Override
    public void makeSound() {
        System.out.println("Пик-пик");
    }
}
