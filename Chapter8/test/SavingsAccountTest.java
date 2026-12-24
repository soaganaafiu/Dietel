import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SavingsAccountTest {

    @Test
    public void testThatSavingsAccountIsDefaultValueIsZero(){
        SavingsAccount savingsAccount = new SavingsAccount(0);

        assertEquals(0.0, savingsAccount.getSavingsBalance());
    }


    @Test
    public void testThatSavingsAccountCanHaveAnInitialBalance() {

        SavingsAccount savingsAccount = new SavingsAccount(2000);

        assertEquals(2000.0, savingsAccount.getSavingsBalance());
    }

    @Test
    public void testThatMoneyCanBeAddedToSavingsAccount() {

        SavingsAccount savingsAccount = new SavingsAccount(0);

        savingsAccount.setSavingsBalance(4500);

        assertEquals(4500.0, savingsAccount.getSavingsBalance());
    }

    @Test
    public void testThatMonthlyInterestCanBeCalculated() {

        SavingsAccount savingsAccount = new SavingsAccount(4500);

        SavingsAccount.modifyInterestRate(0.04);

        assertEquals(4515.0, savingsAccount.calculateMonthlyInterest(), 0.01);
    }

    @Test
    public void testThatAnnualInterestRateCanBeChanged() {

        SavingsAccount savingsAccount = new SavingsAccount(4500);

        SavingsAccount.modifyInterestRate(0.05);

        assertEquals(4518.75, savingsAccount.calculateMonthlyInterest(), 0.01);
    }

    @Test
    public void testThatTwoSavingsAccountsHaveDifferentBalances() {

        SavingsAccount saver1 = new SavingsAccount(2000);
        SavingsAccount saver2 = new SavingsAccount(3000);

        assertEquals(2000.0, saver1.getSavingsBalance());
        assertEquals(3000.0, saver2.getSavingsBalance());
    }

    @Test
    public void testThatTwoSavingsAccountsShareTheSameInterestRate() {

        SavingsAccount saver1 = new SavingsAccount(2000);
        SavingsAccount saver2 = new SavingsAccount(3000);

        SavingsAccount.modifyInterestRate(0.04);

        saver1.calculateMonthlyInterest();
        saver2.calculateMonthlyInterest();

        assertEquals(2006.67, saver1.getSavingsBalance(), 0.01);
        assertEquals(3010.0, saver2.getSavingsBalance(), 0.01);
    }

    @Test
    public void testThatChangingInterestRateAffectsBothSavingsAccounts() {

        SavingsAccount saver1 = new SavingsAccount(2000);
        SavingsAccount saver2 = new SavingsAccount(3000);

        SavingsAccount.modifyInterestRate(0.04);

        saver1.calculateMonthlyInterest();
        saver2.calculateMonthlyInterest();

        SavingsAccount.modifyInterestRate(0.05);

        saver1.calculateMonthlyInterest();
        saver2.calculateMonthlyInterest();

        assertEquals(2015.03, saver1.getSavingsBalance(), 0.01);
        assertEquals(3022.54, saver2.getSavingsBalance(), 0.01);
    }
}
