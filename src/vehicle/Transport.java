package vehicle;

/**
 * 4. Транспорт
 * Абстрактный класс Transport с полем speed и абстрактным методом void move().
 * Подклассы:
 * Bicycle
 * Airplane
 * В каждом классе реализуйте move() с описанием движения.
 * Создайте метод startRace(Transport[] vehicles), который вызывает move().
 */

public abstract class Transport {
    private int speed;

    protected Transport(int speed) {
        this.speed = speed;
    }

    public int getSpeed() {
        return this.speed;
    }

    public abstract void move();

}
