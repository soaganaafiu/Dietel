import java.util.Scanner;

public class GasMileage {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int mpg = 0;
        int totalMpg = 0;

        int milesDriven = 0;

        while(milesDriven != -1) {
            System.out.print("Enter miles driven: ");
            milesDriven = input.nextInt();

            if(milesDriven != -1) {

                System.out.print("Enter gallon used: ");
                int gallonDriven = input.nextInt();

                mpg = milesDriven / gallonDriven;
                System.out.println("MPG: " + mpg);
                totalMpg += mpg;
            }
        }

        System.out.print("Total MPG: " + totalMpg);
    }
}