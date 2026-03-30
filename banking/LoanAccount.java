package banking;

public class LoanAccount extends Account {
    public LoanAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Loan repayment of: " + amount);
        super.withdraw(amount);
    }
}