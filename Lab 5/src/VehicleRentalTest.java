public class VehicleRentalTest {
    public static void main(String[] args) {

        Vehicle vehicle1 = new Car("C001", "Toyota", 5, 2000);
        Vehicle vehicle2 = new Bike("B001", "Yamaha", 10, 200);

        vehicle1.displayVehicleInfo();
        System.out.println("Cost: " + vehicle1.calculateRentalCost());

        vehicle2.displayVehicleInfo();
        System.out.println("Cost: " + vehicle2.calculateRentalCost());
    }
}