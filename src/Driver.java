public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    // default access: visible only inside the same package
    String getName() {
        return name;
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", license: " + licenseNumber);
    }
}
