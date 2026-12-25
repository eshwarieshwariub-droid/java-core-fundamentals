package com.eshwari.banking.model;

import com.eshwari.banking.exception.InsufficientFundsException;
import java.math.BigDecimal;


public class CheckingAccount extends Account {
    private final BigDecimal overdraftLimit;

    public CheckingAccount(String accountNumber,String holderName, BigDecimal initialDeposit, BigDecimal overdraftLimit) {
        super(accountNumber,holderName,initialDeposit);
        this.overdraftLimit=overdraftLimit;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        validatePositiveAmount(amount);
        BigDecimal maxAvailable = this.balance.add(overdraftLimit);
        if (amount.compareTo(maxAvailable) > 0) {
            throw new InsufficientFundsException("exceeds checking account balance+ overdraft limit(rs" + overdraftLimit + ")");
        }
        this.balance = this.balance.subtract(amount);
        recordTransaction("Withdraw", amount);
    }
    }

