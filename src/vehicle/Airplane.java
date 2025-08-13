package vehicle;

public class Airplane extends Transport {
    public Airplane(int speed) {
        super(speed);
    }

    @Override
    public void move() {
        System.out.printf("Аэроплан летит со скоростью %s км/ч\n", getSpeed());
    }
}
