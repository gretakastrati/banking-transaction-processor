package bankingtransactionprocessor;

import java.util.*;

public class Bank {

    private HashMap<Integer, BankAccount> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public void addAccount(BankAccount account) {
        if (accounts.containsKey(account.getId())) {
            System.out.println("Account me kete ID ekziston!");
            return;
        }
        accounts.put(account.getId(), account);
    }

    public BankAccount getAccount(int id) {
        return accounts.get(id);
    }

    public void printAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("Nuk ka accounts.");
            return;
        }

        for (BankAccount a : accounts.values()) {
            System.out.println(a);
        }
    }
}