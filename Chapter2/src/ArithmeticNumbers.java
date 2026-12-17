import java.util.Scanner;

public class ArithmeticNumbers {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int first = input.nextInt();

        System.out.print("Enter second integer: ");
        int second = input.nextInt();

        System.out.print("Enter third integer: ");
        int third = input.nextInt();

        int sum = first + second + third;
        int average = sum / 3;
        int product = first * second * third;

        int smallest = first;
        int largest = first;

        if (second < smallest) {
            smallest = second;
        }

        if (third < smallest) {
            smallest = third;
        }

        if (second > largest) {
            largest = second;
        }

        if (third > largest) {
            largest = third;
        }

        System.out.printf("Sum: %d%n", sum);
        System.out.printf("Average: %d%n", average);
        System.out.printf("Product: %d%n", product);
        System.out.printf("Smallest: %d%n", smallest);
        System.out.printf("Largest: %d%n", largest);
    }
}