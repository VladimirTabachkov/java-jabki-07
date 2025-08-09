package vehicle;

public class Airplane extends Transport {
    protected Airplane(int speed) {
        super(speed);
    }

    @Override
    public void move() {
        System.out.printf("Аэроплан летит со скоростью %f км/ч\n", getSpeed());
    }
}
