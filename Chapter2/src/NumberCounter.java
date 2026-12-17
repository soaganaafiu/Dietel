import java.util.Scanner;

public class NumberCounter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int positive = 0;
        int negative = 0;
        int zero = 0;

        System.out.print("Enter first number: ");
        int first = input.nextInt();

        System.out.print("Enter second number: ");
        int second = input.nextInt();

        System.out.print("Enter third number: ");
        int third = input.nextInt();

        System.out.print("Enter fourth number: ");
        int fourth = input.nextInt();

        System.out.print("Enter fifth number: ");
        int fifth = input.nextInt();

        if (first > 0) {
            positive++;
        } else if (first < 0) {
            negative++;
        } else {
            zero++;
        }

        if (second > 0) {
            positive++;
        } else if (second < 0) {
            negative++;
        } else {
            zero++;
        }

        if (third > 0) {
            positive++;
        } else if (third < 0) {
            negative++;
        } else {
            zero++;
        }

        if (fourth > 0) {
            positive++;
        } else if (fourth < 0) {
            negative++;
        } else {
            zero++;
        }

        if (fifth > 0) {
            positive++;
        } else if (fifth < 0) {
            negative++;
        } else {
            zero++;
        }

        System.out.println("Positive numbers: " + positive);
        System.out.println("Negative numbers: " + negative);
        System.out.println("Zeros: " + zero);
    }
}