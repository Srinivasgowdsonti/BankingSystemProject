package banking;

public class CurrentAccount extends Account {
    public CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Overdraft allowed!");
        super.withdraw(amount);
    }
}