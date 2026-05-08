package bankingtransactionprocessor;

public class Transaction {

    private int accountId;
    private double amount;
    private String type;

    public Transaction(int accountId, double amount, String type) {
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

    public String getType() {
        return type;
    }

}
