package banking;

public class Account {
    private int accountNumber;
    private double balance;
    private TransactionHistory history = new TransactionHistory();

    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        history.addRecord("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        balance -= amount;
        history.addRecord("Withdrawn: " + amount);
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void showHistory() {
        history.showHistory();
    }
}