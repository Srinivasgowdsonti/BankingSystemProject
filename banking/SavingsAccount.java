package banking;

public class SavingsAccount extends Account {
    public SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount >= 1000) {
            super.withdraw(amount);
        } else {
            System.out.println("Minimum balance of 1000 required!");
        }
    }
}