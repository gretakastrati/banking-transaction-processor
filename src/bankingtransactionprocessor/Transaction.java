package bankingtransactionprocessor;

public class Transaction {

    private String accountId;
    private double amount;
    private String type;

    public Transaction(String accountId, double amount, String type) {
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

}
