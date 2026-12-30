public abstract class Vehicle {
    protected String brand;
    int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    public void displayAssignedDriver() {
        if (driver == null) {
            System.out.println("Driver: not assigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}
