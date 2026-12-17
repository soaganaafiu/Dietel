
public class CarTest {

    public static void main(String[] args) {

        Car car1 = new Car("Toyota Camry", "2022", 10000000);
        Car car2 = new Car("Honda Accord", "2023", 15000000);

        System.out.printf("First Car: %s%n", car1.getModel());
        System.out.printf("Original Price: %.2f%n", car1.getPrice());

        System.out.printf("%nSecond Car: %s%n", car2.getModel());
        System.out.printf("Original Price: %.2f%n", car2.getPrice());

        car1.setPrice(car1.getPrice() * 0.95);


        car2.setPrice(car2.getPrice() * 0.93);

        System.out.printf("%nFirst Car Price After 5%% Discount: %.2f%n",
                car1.getPrice());

        System.out.printf("Second Car Price After 7%% Discount: %.2f%n",
                car2.getPrice());
    }
}
