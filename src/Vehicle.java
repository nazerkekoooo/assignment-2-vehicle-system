public abstract class Vehicle {
    private String brand;
    protected int year;      
    private Driver driver;   
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    protected String getBrand() {
        return brand;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void displayDriver() {
    
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned to " + brand);
        }
    }
}
