public abstract class Vehicle {
    protected String brand;
    protected   int year;
    private Driver driver;
    public Vehicle (String brand, int year ) {
        if (year < 0 || year > 2026) {
            throw new IllegalArgumentException("Error: A car from that year does not exist.");
        }
        if ( brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Error: no brand");
        }
        this.brand = brand.trim();
        this.year = year;
    }
    void setDriver (Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Error: no correct name");
        }
        this.driver = driver;
    }
    void showDriver () {
        if (driver == null) {
            System.out.println("No driver");
        }
        else {
            driver.displayDriverInfo();
        }
    }

    public abstract void startEngine();
    public abstract void stopEngine();
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year );
    }

}
