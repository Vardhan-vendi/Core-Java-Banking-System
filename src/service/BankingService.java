package service;

import exceptions.AccountExistedException;
import exceptions.InsufficientBalanceException;
import exceptions.InternalServerException;
import exceptions.InvalidAmountException;
import exceptions.NoAccountFoundException;
import java.util.List;
import java.util.Map;
import model.Account;
import model.Transaction;
import model.TransactionType;
import utils.FileStorageUtil;

public class BankingService {

    private final Map<Long, Account> accounts;
    private int transactionId = 1;

    public BankingService() {
        accounts = FileStorageUtil.loadAccounts();
    }

    public void createAccount(long accountNumber, String customerName, double balance) {
        if (accounts.containsKey(accountNumber)) {
            throw new AccountExistedException("Account " + accountNumber + " already exist.");
        }
        if (balance <= 0) {
            throw new InvalidAmountException("please enter the valid Amount...");
        }
        // updated version
        Account account = new Account(accountNumber, customerName, balance);
        accounts.put(accountNumber, account);
        Transaction transaction = new Transaction(transactionId++, TransactionType.ACCOUNT_CREATED, balance, balance);
        account.addTransaction(transaction);
        System.out.println("Account created  ***" + account.toString() + "**** successfully");
    }

    public void deposit(long accountNumber, double amount) {
        if (!accounts.containsKey(accountNumber)) {
            throw new NoAccountFoundException("Account " + accountNumber + " does not exist.");
        }
        if (amount <= 0) {
            throw new InvalidAmountException("please enter the valid Amount...");
        }
        Account account = accounts.get(accountNumber);
        account.setBalance(account.getBalance() + amount);
        Transaction transaction = new Transaction(transactionId++, TransactionType.DEPOSIT, amount,
                account.getBalance());
        account.addTransaction(transaction);
        System.out.println("updated balance :" + account.getBalance());
    }

    public void withdraw(long accountNumber, double amount) {
        if (!accounts.containsKey(accountNumber)) {
            throw new NoAccountFoundException("Account " + accountNumber + " does not exist.");
        }
        if (amount <= 0) {
            throw new InvalidAmountException("please enter the valid Amount...");
        }
        Account account = accounts.get(accountNumber);
        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance...");
        }
        account.setBalance(account.getBalance() - amount);
        Transaction transaction = new Transaction(transactionId++, TransactionType.WITHDRAW, amount,
                account.getBalance());
        account.addTransaction(transaction);
        System.out.println("Remaining balance :" + account.getBalance());
    }

    public void checkBalance(long accountNumber) {
        if (!accounts.containsKey(accountNumber)) {
            throw new NoAccountFoundException("Account " + accountNumber + " does not exist.");
        }
        Account account = accounts.get(accountNumber);
        StringBuilder sb = new StringBuilder();
        sb.append("==========ACCOUNT DETAILS======================\n\t")
                .append("Account Number : " + account.getAccountNumber() + "\n\t")
                .append("Customer Name : " + account.getCustomerName() + "\n\t")
                .append("Current Balance : " + account.getBalance() + "\n\t")
                .append("=============================");
        System.out.println(sb.toString());
    }

    // Admin operation
    public void getAllAccounts() {
        if (accounts.isEmpty()) {
            throw new NoAccountFoundException("No accounts found..");
        }
        for (Account account : accounts.values()) {
            System.out.println(account);
        }

    }

    public void transactionHistory(long accountNumber) {
        if (!accounts.containsKey(accountNumber)) {
            throw new NoAccountFoundException("Account " + accountNumber + " does not exist.");
        }
        Account account = accounts.get(accountNumber);
        List<Transaction> transactions = account.getTransactions();
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }

    }

    public void amountTransaction(long fromAccount, long toAccount, double amount) {
        if (!accounts.containsKey(fromAccount)) {
            throw new NoAccountFoundException(
                    "Account " + fromAccount + " does not exist,please re-check your account number");
        }
        if (!accounts.containsKey(toAccount)) {
            throw new NoAccountFoundException(
                    "Account " + toAccount + " does not exist,please re-check receiver's account number");
        }

        Account sender = accounts.get(fromAccount);
        Account receiver = accounts.get(toAccount);
        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero.");
        }
        if (sender.getBalance() < amount) {
            throw new InsufficientBalanceException(
                    "Insufficient balance.");
        }
        // sender
        sender.setBalance(sender.getBalance() - amount);
        Transaction senderTransaction = new Transaction(
                transactionId++,
                TransactionType.AMOUNT_SENT,
                amount,
                sender.getBalance());

        sender.addTransaction(senderTransaction);
        // receiver
        receiver.setBalance(receiver.getBalance() + amount);
        Transaction receiverTransaction = new Transaction(
                transactionId++,
                TransactionType.AMOUNT_RECEIVED,
                amount,
                receiver.getBalance());

        receiver.addTransaction(receiverTransaction);
        System.out.println("""
                ==================================
                Transfer Successful
                From Account : %d
                To Account   : %d
                Amount       : %.2f
                ==================================
                """.formatted(fromAccount, toAccount, amount));
    }

    public void removeAccount(long accountNumber) {
        if (!accounts.containsKey(accountNumber)) {
            throw new NoAccountFoundException("Account " + accountNumber + " does not exist or already deleted");
        }
        Account account = accounts.get(accountNumber);
        if (account.getBalance() != 0) {
            throw new InternalServerException("Account has some deposits, please make the deposits to 0");
        }
        accounts.remove(accountNumber);
        // best when storing in files
        // Transaction transaction = new Transaction(
        // transactionId++,
        // TransactionType.DELETED,
        // account.getBalance(),
        // 0);

        // receiver.addTransaction(receiverTransaction);

        System.out.printf("""
                ==================================
                Account Closed Successfully
                Account Number : %d
                Customer Name  : %s
                ==================================
                """,
                account.getAccountNumber(),
                account.getCustomerName());
    }

    public void saveAccountsInFile() {
        FileStorageUtil.saveAccounts(accounts);
    }

}
