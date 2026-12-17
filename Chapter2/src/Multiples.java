import java.util.Scanner;

public class Multiples {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int first = input.nextInt();

        System.out.print("Enter second integer: ");
        int second = input.nextInt();

        int tripled = first * 3;
        int doubled = second * 2;

        if (doubled != 0 && tripled % doubled == 0) {
            System.out.println("The first number tripled is a multiple of the second number doubled");
        } else {
            System.out.println("The first number tripled is not a multiple of the second number doubled");
        }
    }
}