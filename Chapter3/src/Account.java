public class Account{
    private String name;
    private double balance;

    public Account(String name, double balance){
        this.name = name;

        if(balance > 0.0){
            this.balance = balance;
        }
    }

    public void deposit(double depositAmount){
        if (depositAmount > 0.0){
            balance = balance + depositAmount;
        }
    }

    public double getBalance(){
        return balance;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public double withdraw(double withrawalAmount){
        if(withrawalAmount <= balance & withrawalAmount > 0){
            balance = balance - withrawalAmount;
        }
        else{
            System.out.print("Withdrawal amount exceeded account balance");
        }
        return balance;
    }
}