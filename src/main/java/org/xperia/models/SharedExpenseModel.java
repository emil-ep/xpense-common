package org.xperia.models;

import java.io.Serializable;

public class SharedExpenseModel implements Serializable {

    private String transactionDate;

    private String description;

    private String bankReferenceNo;

    private Double debit;

    private Double credit;

    private Double closingBalance;

    private String type;

    private String userId;

    private String last4BankAccountNo;

    public SharedExpenseModel(){

    }

    public SharedExpenseModel(String transactionDate,
                              String description,
                              String bankReferenceNo,
                              Double debit,
                              Double credit,
                              Double closingBalance,
                              String type,
                              String userId,
                              String last4BankAccountNo) {
        this.transactionDate = transactionDate;
        this.description = description;
        this.bankReferenceNo = bankReferenceNo;
        this.debit = debit;
        this.credit = credit;
        this.closingBalance = closingBalance;
        this.type = type;
        this.userId = userId;
        this.last4BankAccountNo = last4BankAccountNo;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBankReferenceNo() {
        return bankReferenceNo;
    }

    public void setBankReferenceNo(String bankReferenceNo) {
        this.bankReferenceNo = bankReferenceNo;
    }

    public Double getDebit() {
        return debit;
    }

    public void setDebit(Double debit) {
        this.debit = debit;
    }

    public Double getCredit() {
        return credit;
    }

    public void setCredit(Double credit) {
        this.credit = credit;
    }

    public Double getClosingBalance() {
        return closingBalance;
    }

    public void setClosingBalance(Double closingBalance) {
        this.closingBalance = closingBalance;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getLast4BankAccountNo() {
        return last4BankAccountNo;
    }

    public void setLast4BankAccountNo(String last4BankAccountNo) {
        this.last4BankAccountNo = last4BankAccountNo;
    }
}
