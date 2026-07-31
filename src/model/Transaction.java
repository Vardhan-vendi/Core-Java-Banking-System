package model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    private long TransactionId;
    private TransactionType type;
    private double amount;
    private double balanceAfterTransaction;
    private LocalDateTime TransactionTime;

    public Transaction(long transactionId, TransactionType type, double amount, double balanceAfterTransaction) {
        TransactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.TransactionTime = LocalDateTime.now();
    }

    public long getTransactionId() {
        return TransactionId;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfterTransaction() {
        return balanceAfterTransaction;
    }

    public LocalDateTime getTransactionTime() {
        return TransactionTime;
    }

    @Override
    public String toString() {
        return "Transaction---> [TransactionId=" + TransactionId + ", type=" + type + ", amount=" + amount
                + ", balanceAfterTransaction=" + balanceAfterTransaction + ", TransactionTime=" + TransactionTime + "]";
    }

}
