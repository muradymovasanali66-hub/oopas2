public class Main {
    public static void main(String[] args) {
        Driver anna = new Driver("Anna", "D1001");
        Driver dan = new Driver("Dan", "D1002");

        Vehicle car = new Car("Toyota", 2022, 4, "Hybrid");
        Vehicle motorcycle = new Motorcycle("Honda", 2021, false);
        Vehicle truck = new Truck("Volvo", 2020, 12.5, 3);

        car.setDriver(anna);
        motorcycle.setDriver(dan);
        truck.setDriver(anna);

        Vehicle[] vehicles = {car, motorcycle, truck};
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayAssignedDriver();
            vehicle.stopEngine();
            System.out.println();
        }

        // A vehicle without a driver is also safe to display.
        Vehicle unassigned = new Car("Mazda", 2023, 4, "Petrol");
        unassigned.displayAssignedDriver();
    }
}