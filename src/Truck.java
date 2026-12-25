public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;
    public Truck (String brand, int year, double capacity, int numAxles) {
        super(brand,year);
        if ( capacity < 0 || numAxles < 1) {
            throw new IllegalArgumentException("Error: Axles and capacity must be positive");
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println( brand + " truck: engine started");
    }
    @Override
    public void stopEngine() {
        System.out.println( brand + " truck: engine stopped");
    }
    @Override
    public void displayInfo() {
        super.displayInfo();;
        System.out.println(" capacity: " + capacity + ", axles: " + numAxles);
    }
}
