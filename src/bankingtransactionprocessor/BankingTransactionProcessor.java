package bankingtransactionprocessor;

import java.util.Scanner;

public class BankingTransactionProcessor {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();
        TransactionProcessor processor = new TransactionProcessor(bank);
        System.out.println("PROCESORI I TRANSAKSIONEVE BANKARE"); 
        System.out.println("");
        while (true) {
            System.out.println("1. Shto account");
            System.out.println("2. Shto transaksion");
            System.out.println("3. Proceso transaksionet");
            System.out.println("4. Shfaq accountet");
            System.out.println("0. Dil");
            System.out.print("Zgjedhja: ");
            try {
                int choice = Integer.valueOf(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("ID e account: ");
                        int id = Integer.valueOf(scanner.nextLine());
                        if (id <= 0) {
                            throw new InvalidException("ID duhet te jete numer pozitiv!");
                        }
                        System.out.print("Balanca fillestare: ");
                        double balance = Double.valueOf(scanner.nextLine());
                        if (balance < 0) {
                            throw new InvalidBalanceException("Balanca nuk mund te jete negative!");
                        }
                        bank.addAccount(new BankAccount(id, balance));
                        System.out.println("Account u shtua me sukses");
                        break;
                    case 2:
                        System.out.print("ID e account: ");
                        int accId = Integer.valueOf(scanner.nextLine());
                        if (accId <= 0) {
                            throw new InvalidException("ID duhet te jete numer pozitiv!");
                        }
                        System.out.print("Shuma: ");
                        double amount = Double.valueOf(scanner.nextLine());
                        if (amount <= 0) {
                            throw new InvalidBalanceException("Shuma duhet te jete pozitive!");
                        }
                        System.out.print("Tipi (deposit/withdraw): ");
                        String type = scanner.nextLine();
                        if (!type.equals("deposit") && !type.equals("withdraw")) {
                            System.out.println("Tip i pavlefshëm!");
                            break;
                        }
                        processor.addTransaction(new Transaction(accId, amount, type));
                        System.out.println("Transaksioni u shtua");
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
            } catch (InvalidException | InvalidBalanceException e) {
                System.out.println("Gabim: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Gabim: duhet numer valid");
            }
        }
    }

}
