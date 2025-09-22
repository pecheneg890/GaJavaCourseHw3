public sealed abstract class Transport
        implements Moveable
        permits Bicycle, EngineTransport, Ship.EmergencyRaft {
    protected int capacity;
    protected int passengerCount;

    public Transport(int capacity) {
        this.capacity = capacity;
    }

    public void printTransportInfo() {
        System.out.println("Вместимость: " + this.capacity);
        System.out.println("Текущее число пассажиров: " + this.passengerCount);
    }

    public boolean addPassenger(int count) {
        if (this.passengerCount + count > capacity) {
            System.out.println("Превышена вместимость");
            return false;
        }
        this.passengerCount += count;
        System.out.println("В транспортное средство добавлено " + count + " пассажиров. Общее число пассажиров " + this.passengerCount);
        return true;
    }

    public int getPassengerCount() {
        return this.passengerCount;
    }
}
