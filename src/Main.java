public class Main {
    public static void main(String[] args) {
    
        Driver driver1 = new Driver("Aidana", "KZ123456");
        Driver driver2 = new Driver("Arman", "KZ654321");

        
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2023, 4, 75);

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);
        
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
