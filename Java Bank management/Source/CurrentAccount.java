// File: CurrentAccount.java
public class CurrentAccount extends Account {
    private double overdraftLimit = 5000;

    public CurrentAccount(String accNo, String holder, double bal) {
        super(accNo, holder, bal);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}
