import java.security.SecureRandom;
import java.util.Scanner;

public class RandomNumbers {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        SecureRandom random = new SecureRandom();


        System.out.print("Enter the number of random numbers to generate: ");
        int number = input.nextInt();


        for(int index = 1; index <= number; index++){

            int randomNumber = 10 + random.nextInt(91);

            System.out.println(randomNumber);
        }
    }
}
