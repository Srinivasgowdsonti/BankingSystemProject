package banking;

import java.util.ArrayList;
import java.util.List;

public class TransactionHistory {
    private List<String> history = new ArrayList<>();

    public void addRecord(String record) {
        history.add(record);
    }

    public void showHistory() {
        System.out.println("Transaction History:");
        for (String record : history) {
            System.out.println(record);
        }
    }
}