package com.fraud.controller;

import java.math.BigDecimal;

/**
 * Request object for fraud evaluation.
 */
public class FraudRequest {
    private String transactionKey;
    private String transactionType;
    private BigDecimal amount;
    private String accountNumber;
    private String partyName;
    
    // Getters and setters
    
    public String getTransactionKey() {
        return transactionKey;
    }
    
    public void setTransactionKey(String transactionKey) {
        this.transactionKey = transactionKey;
    }
    
    public String getTransactionType() {
        return transactionType;
    }
    
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    
    public String getPartyName() {
        return partyName;
    }
    
    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }
}