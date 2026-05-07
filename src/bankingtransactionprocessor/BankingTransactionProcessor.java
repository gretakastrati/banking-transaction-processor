package bankingtransactionprocessor;

import java.util.Scanner;

public class BankingTransactionProcessor {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();
        TransactionProcessor processor = new TransactionProcessor(bank);
        while (true) {
            System.out.println("\n--- PROCESORI I TRANSAKSIONEVE BANKARE ---");
            System.out.println("1. Shto account");
            System.out.println("2. Shto transaksion");
            System.out.println("3. Proceso transaksionet");
            System.out.println("4. Shfaq accountet");
            System.out.println("0. Dil");
            int choice = scanner.nextInt();
            scanner.nextLine(); // pastron buffer
            switch (choice) {
                case 1:
                    System.out.print("ID e account: ");
                    String id = scanner.nextLine();
                    System.out.print("Balanca fillestare: ");
                    double balance = scanner.nextDouble();
                    scanner.nextLine();
                    bank.addAccount(new BankAccount(id, balance));
                    System.out.println("Account u shtua!");
                    break;
                case 2:
                    System.out.print("ID e account: ");
                    String accId = scanner.nextLine();
                    System.out.print("Shuma: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Tipi (deposit/withdraw): ");
                    String type = scanner.nextLine();
                    processor.addTransaction(new Transaction(accId, amount, type));
                    System.out.println("Transaksioni u shtua!");
                    break;
                case 3:
                    System.out.println("Po procesohen transaksionet...");
                    processor.processTransactions();
                    break;
                case 4:
                    bank.printAccounts();
                    break;
                case 0:
                    System.out.println("Programi u mbyll.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Zgjedhje e pavlefshme!");
            }
        }

    }

}
