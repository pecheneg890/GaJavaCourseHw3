//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("========================");
        System.out.println("Пример с автомобилем");
        Car car = new Car(4, 100, 100, 1, Color.RED, "Тойота");

        car.addPassenger(1);
        car.printTransportInfo();

        car.beep();
        car.refuelEngine(100);
        car.moveForward(100);

        System.out.println("Уровень потребления топлива: " + car.getFuelConsumption());
        Car.CarTrailer trailer = car.new CarTrailer(5);
        trailer.Open();
        trailer.AddLoad(4);
        trailer.Close();
        System.out.println("Уровень потребления топлива: " + car.getFuelConsumption());

        System.out.println("========================");
        System.out.println("Пример с велосипедом");
        Bicycle bike = new Bicycle(1, BicycleType.BMX, 15);
        bike.addPassenger(1);
        bike.printTransportInfo();
        bike.moveForward(10);
        bike.turnLeft();

        System.out.println("========================");
        System.out.println("Пример с кораблем");
        Ship ship = new Ship(500, 1000, 10000, 1, "Диана");
        ship.addPassenger(400);
        ship.liftAnchor();
        System.out.println("Состояние якоря:" + ship.getAnchorState());
        ship.refuelEngine(100);
        ship.moveForward(100);
        ship.printTransportInfo();

        Ship.EmergencyRaft raft = ship.new EmergencyRaft(200);
        raft.inflate();
        raft.loadPassengers();
        raft.moveForward(100);
        raft.unloadPassengers();

        System.out.println("Число пассажиров на корабле " + ship.getPassengerCount());


        System.out.println("========================");
        System.out.println("Пример с самолетом");
        Airplane plane = new Airplane(200, 1000, 10000, 1, "Боинг");
        plane.refuelEngine(5000);
        plane.addPassenger(200);
        System.out.println("Высота " + plane.getAltitude());
        plane.Up(100);
        System.out.println("Высота " + plane.getAltitude());
        plane.moveForward(1000);
        plane.printTransportInfo();
    }
}