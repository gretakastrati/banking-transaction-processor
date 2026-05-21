package bankingtransactionprocessor;

public class Transaction {

    private int accountId;
    private double amount;
    private TransactionType type;

    public Transaction(int accountId, double amount, TransactionType type) {
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
    }

    public int getAccountId() {
        return accountId;
    }

    public double getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    @Override
    public String toString() {
        return type + " | " + amount;
    }

}
