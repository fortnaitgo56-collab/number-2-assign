public class Main {
    public static void main(String[] args) {
        Car car = new Car("Cobalt", 2026, 4, "gaz");
        Motorcycle moto = new Motorcycle("Yamaha", 2016, false );
        Truck truck = new Truck("MAN", 2010, 10, 2);
        Driver Sanzhar = new Driver("Samzhar", "001SNZ");
        Driver Asem = new Driver("Asem", "909ABC");
        car.setDriver(Asem);
        moto.setDriver(Sanzhar);
        truck.setDriver(Sanzhar);
        Vehicle[] vehicles = {car, moto, truck};
        for (Vehicle v: vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.showDriver();
            System.out.println();
        }
    }
}