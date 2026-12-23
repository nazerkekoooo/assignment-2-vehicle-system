public class Main {
    public static void main(String[] args) {
        // create drivers
        Driver driver1 = new Driver("Aidana", "KZ123456");
        Driver driver2 = new Driver("Arman", "KZ654321");

        // create vehicles
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2023, 4, 75);

        // assign drivers (driver1 has two vehicles)
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);
        // electricCar has no driver to test the null check
қ
        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriver();
            System.out.println("--------------------");
        }
    }
}
