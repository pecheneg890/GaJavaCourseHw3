public final class Bicycle extends Transport{
    BicycleType type;
    int wheelSize;

    public Bicycle(int capacity, BicycleType type, int wheelSize) {
        super(capacity);
        this.type = type;
        this.wheelSize = wheelSize;
    }

    @Override
    public void moveForward(int distance) {
        System.out.println("Педали нажаты, двигаемся вперед на " + distance + " метров");
    }

    @Override
    public void turnRight() {
        System.out.println("Руль повернут направо, поворачиваем направо");
    }

    @Override
    public void turnLeft() {
        System.out.println("Руль повернут налево, поворачиваем налево");
    }

    @Override
    public void printTransportInfo() {
        System.out.println();
        System.out.println("Информация о велосипеде");
        System.out.println("Тип велосипеда - " + this.type);
        System.out.println("Размер колес - " + this.wheelSize);
        super.printTransportInfo();
        System.out.println();
    }
}
