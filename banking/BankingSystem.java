package banking;

import java.util.Scanner;

public class BankingSystem {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Create accounts and customers
        Account sAcc = new SavingsAccount(101, 5000);
        Account cAcc = new CurrentAccount(102, 2000);
        Account lAcc = new LoanAccount(103, 10000);

        Customer cust1 = new Customer("Srinivas", 1, sAcc);
        Customer cust2 = new Customer("Rahul", 2, cAcc);
        Customer cust3 = new Customer("Priya", 3, lAcc);

        bank.addCustomer(cust1);
        bank.addCustomer(cust2);
        bank.addCustomer(cust3);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Show Transaction History");
            System.out.println("5. Show All Customers");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            Customer selected = null;

            // ✅ Use getters instead of direct field access
            for (Customer c : bank.getCustomers()) {
                if (c.getAccount().getAccountNumber() == id || c.getCustomerId() == id) {
                    selected = c;
                    break;
                }
            }

            if (selected == null) {
                System.out.println("Customer not found!");
                continue;
            }

            Account acc = selected.getAccount();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    acc.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    acc.withdraw(wd);
                    break;
                case 3:
                    System.out.println("Balance: " + acc.getBalance());
                    break;
                case 4:
                    acc.showHistory();
                    break;
                case 5:
                    bank.showCustomers();
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
