// File: BankSystemPro.java
import java.util.*;

public class BankSystemPro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();

        while (true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. View Accounts");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Account No: ");
                String accNo = sc.next();
                System.out.print("Enter Holder Name: ");
                String holder = sc.next();
                System.out.print("Enter Initial Balance: ");
                double bal = sc.nextDouble();

                Account acc = new SavingsAccount(accNo, holder, bal);
                dao.saveAccount(acc);
                System.out.println("Savings account created!");

            } else if (choice == 2) {
                System.out.print("Enter Account No: ");
                String accNo = sc.next();
                System.out.print("Enter Holder Name: ");
                String holder = sc.next();
                System.out.print("Enter Initial Balance: ");
                double bal = sc.nextDouble();

                Account acc = new CurrentAccount(accNo, holder, bal);
                dao.saveAccount(acc);
                System.out.println("Current account created!");

            } else if (choice == 3) {
                dao.showAccounts();

            } else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
