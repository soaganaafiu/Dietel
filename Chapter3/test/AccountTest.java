import java.util.Scanner;

public class AccountTest {
    public static void main (String[] args){
        Account account1 = new Account("Soaga Naafiu", 50.00);
        Account account2 = new Account("Oladipupo", -7.53);

        System.out.printf("%s balance: $%.2f%n", account1.getName(), account1.getBalance());
        System.out.printf("%s balance: $%.2f%n%n", account2.getName(), account2.getBalance());

        Scanner input = new Scanner(System.in);


        System.out.print("Enter deposit amount for account1: ");
        double depositAmount = input.nextDouble();


//        Account 1
        System.out.printf("%nadding %.2f to account1 balance%n%n", depositAmount);
        account1.deposit(depositAmount);

        System.out.printf("%s balance: $%.2f%n", account1.getName(), account1.getBalance());
        System.out.printf("%s balance: $%.2f%n%n", account2.getName(), account2.getBalance());


//        Account 2
        System.out.print("Enter deposit amount for account2: ");
        depositAmount = input.nextDouble();


        System.out.printf("%n adding %.2f to account2 balance%n%n", depositAmount);
        account2.deposit(depositAmount);



        System.out.printf("%s balance: $%.2f%n", account1.getName(), account1.getBalance());
        System.out.printf("%s balance: $%.2f%n%n", account2.getName(), account2.getBalance());







        System.out.print("Enter withdrawal amount for account1 %n: ");
        double withdrawAmount = input.nextDouble();


        System.out.printf("%nwithdrawing $%.2f from account1%n", withdrawAmount);
        account1.withdraw(withdrawAmount);

        System.out.printf("%s balance: $%.2f%n", account1.getName(), account1.getBalance());








        System.out.print("Enter withdrawal amount for account2%n: ");
        withdrawAmount = input.nextDouble();


        System.out.printf("%nwithdrawing $%.2f from account2%n", withdrawAmount);
        account2.withdraw(withdrawAmount);


        System.out.printf("%s balance: $%.2f%n", account2.getName(), account2.getBalance());
    }
}
