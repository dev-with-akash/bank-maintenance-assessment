package com.work.assesment.service;

import com.work.assesment.model.LoanAccount;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LoanAccountService {
    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX: Initialize result list to avoid NullPointerException
        List<LoanAccount> result = new ArrayList<>();
        // FIX: Prevent NullPointerException when accounts list is null
        if (accounts == null) {
            return result;
        }
        for (LoanAccount account : accounts) {
            // FIX: dueDate may be null for restructured accounts
            if (account.getDueDate() != null
                    && account.getDueDate().before(new Date())) {
                // FIX: Only accounts with positive outstanding balance are overdue
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }
        return result;
    }
}