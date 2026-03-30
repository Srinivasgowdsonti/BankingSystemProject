package banking;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    // keep customers private
    private List<Customer> customers;

    public Bank() {
        customers = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void showCustomers() {
        for (Customer c : customers) {
            c.showDetails();
        }
    }

    // ✅ Add this getter so BankingSystem can access customers
    public List<Customer> getCustomers() {
        return customers;
    }
}