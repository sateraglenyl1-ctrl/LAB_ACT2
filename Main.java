public class Main {

    public static void printDetails(Vehicle vehicle) {
        vehicle.displayInfo();
    }

    public static void main(String[] args) {

        System.out.println("===== Polymorphism with Vehicle Objects =====");

        Vehicle vehicle = new Car("Toyota", "Vios", 2020, 4);
        vehicle.displayInfo();
        System.out.println();

        vehicle = new Motorcycle("Yamaha", "Mio i125", 2022, "Automatic");
        vehicle.displayInfo();
        System.out.println();

        vehicle = new Truck("Isuzu", "Giga", 2023, 10);
        vehicle.displayInfo();
        System.out.println();

        System.out.println("\n===== Method Parameter =====");

        Car car = new Car("Mitsubishi", "Mirage", 2021, 4);
        Motorcycle motor = new Motorcycle("Honda", "Click 160", 2024, "Automatic");
        Truck truck = new Truck("Hino", "500 Series", 2022, 6);

        printDetails(car);
        System.out.println();

        printDetails(motor);
        System.out.println();

        printDetails(truck);
        System.out.println();

        System.out.println("\n===== Polymorphic Array =====");

        Vehicle[] vehicles = {
            new Car("Suzuki", "Swift", 2024, 4),
            new Motorcycle("Kawasaki", "Ninja 400", 2025, "Manual"),
            new Truck("Fuso", "Canter", 2023, 6)
        };

        for (Vehicle currentVehicle : vehicles) {
            printDetails(currentVehicle);
            System.out.println();
        }
    }
}