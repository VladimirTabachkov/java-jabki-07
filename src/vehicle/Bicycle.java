package vehicle;

/**
 * 4. Транспорт
 * Подкласс Bicycle
 * В классе реализуйте move() с описанием движения.
 */

public class Bicycle extends Transport {
    public Bicycle(int speed) {
        super(speed);
    }

    @Override
    public void move() {
        System.out.printf("Велосипедист едет со скоростью %s км/ч\n", getSpeed());
    }
}
