package bankingtransactionprocessor;

public class BankAccount {

    private String id;
    private double balance;

    public BankAccount(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        balance += amount;
    }

    public boolean withdraw(double amount) {

        if (amount > balance) {

            return false;
        }
        balance -= amount;

        return true;
    }

}
