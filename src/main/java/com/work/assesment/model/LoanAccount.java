package com.work.assesment.model;

import java.util.Date;

public class LoanAccount {

    private Date dueDate;
    private double outstandingBalance;
    private String accountId;

    public Date getDueDate() {
        return dueDate;
    }
    public double getOutstandingBalance() {
        return outstandingBalance;
    }
    public String getAccountId() {
        return accountId;
    }
}
