package vehicle;

/**
 * 4. Транспорт
 * Подкласс Bicycle
 * В классе реализуйте move() с описанием движения.
 */

public class Bicycle extends Transport {
    protected Bicycle(int speed) {
        super(speed);
    }

    @Override
    public void move() {
        System.out.printf("Велосипедист едет со скоростью %f км/ч\n", getSpeed());
    }
}
