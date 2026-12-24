public class SavingsAccount {

    static double annualInterestRate;
    private double savingsBalance;

    public double calculateMonthlyInterest(){

        double interest = savingsBalance * annualInterestRate / 12;

        savingsBalance += interest;

        return savingsBalance;
    }

    public SavingsAccount(double savingsBalance){

        this.savingsBalance = savingsBalance;

    }

    public void setSavingsBalance(double savingsBalance){

        this.savingsBalance = savingsBalance;

    }

    public double getSavingsBalance(){

        return savingsBalance;

    }

    public static void modifyInterestRate(double newRate){

        annualInterestRate = newRate;

    }

}
