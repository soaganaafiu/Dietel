import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int first = input.nextInt();

        System.out.print("Enter second integer: ");
        int second = input.nextInt();

        System.out.printf("Square of first number: %d%n", first * first);

        System.out.printf("Square of second number: %d%n", second * second);

        System.out.printf("Sum of squares: %d%n",
                (first * first) + (second * second));

        System.out.printf("Difference of squares: %d%n",
                (first * first) - (second * second));
    }
}