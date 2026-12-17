
public class PetrolPurchaseTest {

    public static void main(String[] args) {

        PetrolPurchase petrolPurchase = new PetrolPurchase(
                "Lagos", "Petrol", 20, 900.00, 10.0
        );

        System.out.printf("Station Location: %s%n",
                petrolPurchase.getStationLocation());

        System.out.printf("Petrol Type: %s%n",
                petrolPurchase.getPetrolType());

        System.out.printf("Quantity: %d litres%n",
                petrolPurchase.getQuantity());

        System.out.printf("Price Per Litre: %.2f%n",
                petrolPurchase.getPricePerLiter());

        System.out.printf("Discount: %.2f%%%n",
                petrolPurchase.getPercentageDiscount());

        System.out.printf("Your Total Amount to Pay: %.2f%n",
                petrolPurchase.getPurchaseAmount());

    }
}
