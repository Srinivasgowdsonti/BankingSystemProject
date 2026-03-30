package banking;

public class Customer {
    private String name;
    private int customerId;
    private Account account;

    public Customer(String name, int customerId, Account account) {
        this.name = name;
        this.customerId = customerId;
        this.account = account;
    }

    public void showDetails() {
        System.out.println("Customer: " + name + ", ID: " + customerId);
        System.out.println("Account Number: " + account.getAccountNumber() +
                           ", Balance: " + account.getBalance());
    }

    public Account getAccount() {
        return account;
    }

    // ✅ Add getter for customerId
    public int getCustomerId() {
        return customerId;
    }

    // (Optional) Add getter for name if needed
    public String getName() {
        return name;
    }
}