package lab4.entity;

import java.util.ArrayList;
import java.util.List;

public class Client {
    private String name;
    private List<Account> accounts;

    public Client(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) { accounts.add(account); }
    public String getName() { return name; }
    public List<Account> getAccounts() { return accounts; }
}
