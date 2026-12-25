public class Driver {
    private String name;
    private String licenseNumber;
    public Driver (String name, String licenseNumber) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Error: no name");
        }
        if (licenseNumber == null || licenseNumber.isBlank() ) {
            throw new IllegalArgumentException("Error: license no negative");
        }
        this.licenseNumber = licenseNumber;
        this.name=name;
    }
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", license " + licenseNumber);
    }
}
