package bankingtransactionprocessor;

import java.util.*;

public class Bank {

    private HashMap<String, BankAccount> accounts;

    public Bank() {

        accounts = new HashMap<>();
    }

    public void addAccount(BankAccount account) {
        accounts.put(account.getId(), account);
    }

    public BankAccount getAccount(String id) {
        return accounts.get(id);
    }

    public void printAccounts() {
        for (BankAccount acc : accounts.values()) {
            System.out.println(acc.getId() + ", balanci " + acc.getBalance());
        }
    }

}
