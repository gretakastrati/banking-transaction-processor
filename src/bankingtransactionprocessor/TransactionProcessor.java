package bankingtransactionprocessor;

import java.util.*;

public class TransactionProcessor {

    private Queue<Transaction> queue;
    private Bank bank;
    private static final double MAX_DEPOSIT = 10000;// kufi per depozite
    private static final double MAX_WITHDRAW = 5000;// kufi per terheqje

    public TransactionProcessor(Bank bank) {
        this.bank = bank;
        this.queue = new LinkedList<>();
    }

    public void addTransaction(Transaction t) {
        queue.add(t);
    }

    public void processTransactions() {

        while (!queue.isEmpty()) {
            Transaction t = queue.poll();

            BankAccount acc = bank.getAccount(t.getAccountId());
            if (acc == null) {
                System.out.println("Account nuk ekziston: " + t.getAccountId());
                continue;
            }

            String type = t.getType().toLowerCase();
            double amount = t.getAmount();

            if (amount <= 0) {
                System.out.println("Shuma nuk eshte e vlefshme.");
                continue;
            }

            if (amount > 10000) {
                System.out.println("ANOMALI: Transaksion shume i madh");
            }

            if (acc.getBalance() < 50) {
                System.out.println("ANOMALI: Balanc shume i ulet");
            }
           
           
            if (type.equals("deposit")) {

                if (amount > MAX_DEPOSIT) {
                    System.out.println("Deposit refuzohet sepse tejkalohet limiti: " + amount);
                    continue;
                }

                acc.deposit(amount);
                System.out.println("Deposit perfundoi: " + amount);

            } else if (type.equals("withdraw")) {

                if (amount > MAX_WITHDRAW) {
                    System.out.println("Withdraw refuzohet sepse tejkalohet limiti: " + amount);
                    continue;
                }

                if (acc.withdraw(amount)) {
                    System.out.println("Withdraw perfundoi: " + amount);
                } else {
                    System.out.println("Withdraw deshtoi sepse balanci eshte i pamjaftueshem");
                }

            } else {
                System.out.println("Tip i transaksionit nuk eshte i njohur: " + type);
            }
        }
    }
}
