public class Car extends Vehicle {
    private int doors;
    private String fuelType;
    public Car (String brand, int year, int doors, String fuelType) {
        super (brand, year);
        if (doors < 1) {
            throw new IllegalArgumentException("Error: year must be positive");
        }
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println( brand + " car: engine started");
    }
    @Override
    public void stopEngine() {
        System.out.println( brand + " car: engine stopped");
    }
    @Override
    public void displayInfo() {
        super.displayInfo();;
        System.out.println(" doors: " + doors + ", fuel: " + fuelType);
    }
}
