// File: SavingsAccount.java
public class SavingsAccount extends Account {
    private double interestRate = 0.03; // 3% interest

    public SavingsAccount(String accNo, String holder, double bal) {
        super(accNo, holder, bal);
    }

    @Override
    public void deposit(double amount) {
        balance += amount + (amount * interestRate);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds!");
        }
    }
}
