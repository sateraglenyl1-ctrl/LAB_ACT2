package app;

    import contracts.Serviceable;
    import devices.Printer;
    import vehicles.Car;
    import vehicles.Motorcycle;
    import vehicles.Truck;
    import vehicles.Vehicle;

public class Main {

    public static void performService(Serviceable item) {
        item.service();
    }

    public static void main(String[] args) {

        System.out.println("===== Interface Polymorphism =====");

        Car car = new Car("Toyota", "Vios", 2020, 4);
        Motorcycle motorcycle = new Motorcycle("Yamaha", "Mio i125", 2022, "Automatic");
        Truck truck = new Truck("Isuzu", "Giga", 2023, 10);
        Printer printer = new Printer();

        Serviceable[] serviceItems = {
            car,
            motorcycle,
            truck,
            printer
        };

        for (Serviceable item : serviceItems) {
            performService(item);
        }

        System.out.println("\n===== Vehicle Polymorphism =====");

        Vehicle[] vehicles = {
            car,
            motorcycle,
            truck
        };

        for (Vehicle vehicle : vehicles) {
            vehicle.displayInfo();
            vehicle.move();
            System.out.println();
        }
    }
}