package com.novakalki.finance.model;

import com.novakalki.finance.misc.TransactionType;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class Transaction {
    private Long transactionId;
    private BigDecimal transactionAmount;
    private TransactionType transactionType;

    public Transaction() {}

    public Transaction(Long transactionId, BigDecimal transactionAmount, TransactionType transactionType) {
        this.transactionId = transactionId;
        this.transactionAmount = transactionAmount;
        this.transactionType = transactionType;
    }


    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public BigDecimal getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(BigDecimal transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }
}
