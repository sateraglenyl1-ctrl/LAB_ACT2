public class Main {

    public static void main(String[] args) {

        System.out.println("===== Polymorphism to Abstraction =====");

        Vehicle[] vehicles = {
            new Car("Toyota", "Vios", 2020, 4),
            new Motorcycle("Yamaha", "Mio i125", 2022, "Automatic"),
            new Truck("Isuzu", "Giga", 2023, 10)
        };

        for (Vehicle currentVehicle : vehicles) {

            currentVehicle.displayInfo();

            currentVehicle.moveForward();
            currentVehicle.moveBackward();
            currentVehicle.moveLeft();
            currentVehicle.moveRight();

            System.out.println();
        }
    }
}