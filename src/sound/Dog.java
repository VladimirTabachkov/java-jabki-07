package sound;

/**
 * 2. Звуки
 * Реализовать интерфейс классе Dog
 */

public class Dog implements SoundEmitter {
    @Override
    public void makeSound() {
        System.out.println("Г-А-А-В!");
    }
}
