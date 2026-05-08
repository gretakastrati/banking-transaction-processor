package bankingtransactionprocessor;

public class BankAccount {

    private int id;
    private double balance;

    public BankAccount(int id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {

        if (amount > balance) {

            return false;
        }
        balance -= amount;

        return true;
    }

    @Override
    public String toString() {
        return "Account: " + id + " | Balanca: " + balance;
    }

}
