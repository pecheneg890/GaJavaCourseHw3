public class Ship extends EngineTransport {
    public final class EmergencyRaft extends Transport {
        boolean inflated;

        public EmergencyRaft(int capacity) {
            super(capacity);
        }

        @Override
        public void moveForward(int distance) {
            if (!inflated)
                System.out.println("Перед началом движения плот необходимо надуть");
            else
                System.out.println("Гребем вперед на " + distance + " метроа");
        }

        @Override
        public void turnRight() {
            System.out.println("Гребем с правого борта, поворачиваем направо");
        }

        @Override
        public void turnLeft() {
            System.out.println("Гребем с левого борта, поворачиваем налево");
        }

        public void loadPassengers(){
            if (this.passengerCount !=0) {
                System.out.println("Пассажиры уже на плоту");
                return;
            }
            this.passengerCount = Math.min(this.capacity, Ship.this.passengerCount);
            Ship.this.passengerCount -= this.passengerCount;
            System.out.println(this.passengerCount + " пассажиров загружены на плот");
        }

        public void unloadPassengers() {
            System.out.println(this.passengerCount + " выгружены с плота");
            this.passengerCount = 0;
        }

        public void inflate() {
            inflated = true;
            System.out.println("плот надут");
        }

        public void deflate() {
            inflated = false;
            System.out.println("плот сдут");
        }
    }

    private AnchorState anchorState;
    private final String shipName;

    public Ship(int capacity, int enginePower, int tankCapacity, int fuelConsumption, String shipName) {
        super(capacity, enginePower, tankCapacity, fuelConsumption);
        this.shipName = shipName;
    }

    public void liftAnchor() {
        anchorState = AnchorState.UP;
        System.out.println("Якорь поднят");
    }

    public void downAnchor() {
        anchorState = AnchorState.DOWN;
        System.out.println("Якорь опущен");
    }

    AnchorState getAnchorState() {
        return anchorState;
    }

    @Override
    public void printTransportInfo() {
        System.out.println();
        System.out.println("Информация о корабле");
        System.out.println("Название корабля: " + shipName);
        System.out.println("Состояние якоря: " + anchorState);
        super.printTransportInfo();
        System.out.println();
    }


}
