package com.novakalki.finance.model;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.novakalki.finance.misc.TransactionType;

import java.math.BigDecimal;
import java.time.Instant;

public class Transaction {
    private Long transactionId;
    private BigDecimal transactionAmount;
    private TransactionType transactionType;
    private String transactionZoneId;
    private Instant transactionTimeStamp;


    public Transaction() {}

    public Transaction(Long transactionId, BigDecimal transactionAmount, TransactionType transactionType, String utcTransactionTimeStamp, String transactionZoneId) {
        this.transactionId = transactionId;
        this.transactionAmount = transactionAmount;
        this.transactionType = transactionType;
        this.transactionTimeStamp = Instant.parse(utcTransactionTimeStamp);
        this.transactionZoneId = transactionZoneId;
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

    public Instant getTransactionTimeStamp() {
        return transactionTimeStamp;
    }

    public void setTransactionTimeStamp(Instant transactionTimeStamp) {
        this.transactionTimeStamp = transactionTimeStamp;
    }

    public String getTransactionZoneId() {
        return transactionZoneId;
    }

    public void setTransactionZoneId(String transactionZoneId) {
        this.transactionZoneId = transactionZoneId;
    }
}
