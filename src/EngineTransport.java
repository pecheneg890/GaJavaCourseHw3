public non-sealed abstract class EngineTransport extends Transport {
    protected int enginePower;
    protected int tankCapacity;
    protected int fuelLevel;
    protected int fuelConsumption;

    public EngineTransport(int capacity,
                           int enginePower,
                           int tankCapacity,
                           int fuelConsumption) {
        super(capacity);
        this.enginePower = enginePower;
        this.tankCapacity = tankCapacity;
        this.fuelConsumption = fuelConsumption;
    }

    @Override
    public void moveForward(int distance) {
        int fuelUsed = distance * fuelConsumption;
        if (fuelUsed > fuelLevel) {
            System.out.println("Недостаточно топлива для движения");
            return;
        }
        this.fuelLevel -= fuelUsed;
        System.out.println("Движение вперед, израсходовано топлива " + fuelUsed);
    }

    @Override
    public void turnRight() {
        System.out.println("Поворот направо");
    }

    @Override
    public void turnLeft() {
        System.out.println("Поворот налево");
    }

    public void refuelEngine(int volume) {
        int newFuelLevel = this.fuelLevel + volume;
        this.fuelLevel = Math.min(newFuelLevel, this.tankCapacity);
        System.out.println("Двигатель заправлен топливом. Уровень топлива " + this.fuelLevel);
    }

    @Override
    public void printTransportInfo() {
        System.out.println("Мощность двигателя: " + enginePower);
        System.out.println("Объем бака: " + tankCapacity);
        System.out.println("Уровень топлива: " + fuelLevel);
        System.out.println("Потребление топлива на единицу пути: " + fuelConsumption);
        super.printTransportInfo();
    }

    public int getFuelLevel() {
        return this.fuelLevel;
    }

    public int getFuelConsumption(){
        return this.fuelConsumption;
    }
}
