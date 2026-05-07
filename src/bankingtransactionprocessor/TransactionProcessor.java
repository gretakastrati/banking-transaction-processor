package bankingtransactionprocessor;

import java.util.*;

public class TransactionProcessor {

    private Queue<Transaction> queue;
    private Bank bank;

    public TransactionProcessor(Bank bank) {
        this.bank = bank;
        this.queue = new LinkedList<>();
    }

    public void addTransaction(Transaction t) {
        queue.add(t);
    }
    
    public void processTransactions() {
        
        double maxDeposit = 10000;
        double maxWithDraw = 5000;
        
        while(!queue.isEmpty()) {
            Transaction t = queue.poll();
            
            BankAccount acc = bank.getAccount(t.getAccountId());
            
            if(acc == null) {
                System.out.println("Account nuk ekziston: " + t.getAccountId());
                continue;
            }
            
            String type = t.getType().toLowerCase();
            double amount = t.getAmount();
            
            if(amount <= 0) {
                System.out.println("Shume nuk eshte e vlefshme!");
                continue;
            }
            
            if(type.equals("deposit")) {
                
                if(amount > maxDeposit) {
                    System.out.println("Depozit refuzohet (tejkalon limitin): " + amount);
                    continue;
                }
                
                acc.deposit(amount);
                System.out.println("Deposit perfundoi: " + amount);
                
            } else if (type.equals("withdraw")) {
                
                if(amount > maxWithDraw) {
                    System.out.println("Withdraw refuzohet (tejkalon limitin): " + amount);
                    continue;
                }
                
                boolean success = acc.withdraw(amount);
                
                if(success) {
                    System.out.println("Withdraw perfundoi: " + amount);
                } else { 
                    System.out.println("Wihdraw deshtoi (balanc i pamjaftueshem)");
                }
                    
                } else {
                        System.out.println("Tip i panjohur i transaksionit: " + type );
                }
            }
        }
    }


