public class Car extends EngineTransport{
    private final Color color;
    private final String model;

    public Car(int capacity,
               int enginePower,
               int tankCapacity,
               int fuelConsumption,
               Color color, String model) {
        super(capacity, enginePower, tankCapacity, fuelConsumption);
        this.color = color;
        this.model = model;
    }

    @Override
    public void printTransportInfo(){
        System.out.println();
        System.out.println("Информация об автомобиле");
        System.out.println("Модель автомобиля: " + model);
        System.out.println("Цвет автомобиля: " + color);
        super.printTransportInfo();
        System.out.println();
    }

    public void beep(){
        System.out.println("Нажат клаксон!");
    }

    public class CarTrailer{
        private boolean opened;
        private final int maxLoadCount;
        private int currentLoad;

        CarTrailer(int maxLoadCount) {
            this.maxLoadCount = maxLoadCount;
        }

        public void Open(){
            opened = true;
            System.out.println("Багажник открыт");
        }

        public void AddLoad(int loadCount){
            if (!opened) {
                System.out.println("Перед загрузкой необходимо открыть багажник");
                return;
            }
            if (loadCount + currentLoad > maxLoadCount) {
                System.out.println("В багажник не влезет загрузка в " + loadCount );
                return;
            }
            this.currentLoad += loadCount;

            System.out.println("Багажник загружен. Занято мест " + this.currentLoad + " из " + this.maxLoadCount);

            Car.this.fuelConsumption += loadCount;
        }

        public void PullOutLoad(int loadCount){
            if (!opened) {
                System.out.println("Перед выгрузкой необходимо открыть багажник");
                return;
            }
            if (loadCount < currentLoad) {
                System.out.println("В багажнике нет такого количества багажа" );
                return;
            }
            this.currentLoad -= loadCount;
            Car.this.fuelConsumption -= loadCount;
        }

        public void Close(){
            opened = false;
            System.out.println("Багажник закрыт");
        }
    }
}
