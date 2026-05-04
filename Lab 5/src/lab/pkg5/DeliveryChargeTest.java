public class DeliveryChargeTest {
    public static void main(String[] args) {

        DeliveryChargeCalculator calc = new DeliveryChargeCalculator();

        System.out.println("Base only: " + calc.calculateCharge(1000));
        System.out.println("With distance: " + calc.calculateCharge(1000, 5));
        System.out.println("With distance & weight: " + calc.calculateCharge(1000, 5, 2));
        System.out.println("With express: " + calc.calculateCharge(1000, true));
    }
}