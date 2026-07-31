import exceptions.InsufficientBalanceException;
import exceptions.InternalServerException;
import exceptions.InvalidAmountException;
import exceptions.NoAccountFoundException;
import java.util.Scanner;
import service.BankingService;

public class App {
    public static void main(String[] args) throws Exception {
        BankingService service = new BankingService();
        boolean appRunning = true;
        StringBuilder sb = new StringBuilder();
        sb.append("==========WELCOME TO CONSOLE BANKING SERVICE======================\n\t")
                .append("1. CREATE NEW ACCOUNT  : \n\t")
                .append("2. DEPOSIT AMOUNT  \n\t")
                .append("3. WITHDRAW AMOUNT \n\t")
                .append("4. CHECK BALANCE \n\t")
                .append("5. GET ALL ACCOUNTS \n\t")
                .append("6. TRANSACTION HISTORY \n\t")
                .append("7. AMOUNT TRANSACTIONS \n\t")
                .append("8. ACCOUNT DELETION \n\t")
                .append("9. EXIT \n\t")
                .append(" CHOOSE ANY ONE SERVICE : ");
        int option;
        Scanner sc = new Scanner(System.in);

        while (appRunning) {
            try {
                System.out.print(sb.toString());
                option = sc.nextInt();
                switch (option) {
                    case 1: {
                        // create acount
                        System.out.print("Enter Account Number: ");
                        long accountNumber = sc.nextLong();

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String customerName = sc.nextLine();

                        System.out.print("Enter Opening Balance: ");
                        double balance = sc.nextDouble();
                        service.createAccount(accountNumber, customerName, balance);
                        break;
                    }
                    case 2: {
                        // deposit amount
                        System.out.print("Enter Account Number: ");
                        long accountNumber = sc.nextLong();
                        System.out.print("Enter Deposit Amount: ");
                        double amount = sc.nextDouble();
                        service.deposit(accountNumber, amount);
                        break;
                    }
                    case 3: {
                        // withdraw amount
                        System.out.print("Enter Account Number: ");
                        long accountNumber = sc.nextLong();
                        System.out.print("Enter Withdraw Amount: ");
                        double amount = sc.nextDouble();
                        service.withdraw(accountNumber, amount);
                        break;
                    }
                    case 4: {
                        // check balance
                        System.out.print("Enter Account Number: ");
                        long accountNumber = sc.nextLong();
                        service.checkBalance(accountNumber);
                        break;
                    }
                    case 5: {
                        service.getAllAccounts();
                        break;
                    }
                    case 6: {
                        System.out.print("Enter Account Number: ");
                        long accountNumber = sc.nextLong();
                        service.transactionHistory(accountNumber);
                        break;
                    }
                    case 7: {
                        System.out.print("Enter sender's Account Number: ");
                        long fromAccount = sc.nextLong();
                        System.out.print("Enter receiver's Account Number: ");
                        long toAccount = sc.nextLong();
                        System.out.print("Enter Withdraw Amount: ");
                        double amount = sc.nextDouble();
                        service.amountTransaction(fromAccount, toAccount, amount);
                        break;
                    }
                    case 8: {
                        System.out.print("Enter  Account Number to delete: ");
                        long accountNumber = sc.nextLong();
                        service.removeAccount(accountNumber);
                        break;
                    }
                    case 9: {
                        service.saveAccountsInFile();
                        appRunning = false;
                        break;
                    }
                    default:
                        System.err.println("choose the valid option");
                }
            } catch (InvalidAmountException | NoAccountFoundException | InsufficientBalanceException
                    | InternalServerException e) {
                System.out.println(e.getMessage());
            }

        }
        sc.close();
        System.out.println("********************Thank you for using Banking System.*************************");

    }
}
