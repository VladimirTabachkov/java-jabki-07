package sound;

/**
 * 2. Звуки
 * Реализовать интерфейс классе CarHorn
 */

public class CarHorn implements SoundEmitter {
    @Override
    public void makeSound() {
        System.out.println("Би-и-и-п");
    }
}
