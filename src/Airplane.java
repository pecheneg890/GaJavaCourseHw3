public class Airplane extends EngineTransport implements Flyable{
    private final String planeModel;
    private int altitude;

    public Airplane(int capacity,
                    int enginePower,
                    int tankCapacity,
                    int fuelConsumption,
                    String planeModel){
        super(capacity,
            enginePower,
            tankCapacity,
            fuelConsumption);
        this.planeModel = planeModel;
    }

    @Override
    public void Up(int level) {
        altitude += level;
        System.out.println("Набор высоты, новая высота "+ altitude);
    }

    @Override
    public void Down(int level) {
        altitude = Math.min(0, altitude-level);
        System.out.println("Снижение, новая высота "+ altitude);
    }

    @Override
    public void printTransportInfo() {
        System.out.println();
        System.out.println("Информация о самолете");
        System.out.println("Модель самолета: " + this.planeModel);
        System.out.println("Текущая высота: " + this.altitude);
        super.printTransportInfo();
        System.out.println();
    }

    public int getAltitude(){
        return this.altitude;
    }
}
