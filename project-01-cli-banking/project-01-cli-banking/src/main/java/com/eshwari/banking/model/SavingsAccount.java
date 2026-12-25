package com.eshwari.banking.model;

import com.eshwari.banking.exception.InsufficientFundsException;
import java.math.BigDecimal;


public class SavingsAccount extends Account{
    private static final BigDecimal MIN_BALANCE=new BigDecimal("100.00");

    public SavingsAccount(String accountNumber,String holderName,BigDecimal initialDeposit ){
        super(accountNumber,holderName,initialDeposit);
        if(initialDeposit.compareTo(MIN_BALANCE)<0){
            throw new InsufficientFundsException("Savings account requires the minimum opening  balance of 100rs.");
        }
    }
    @Override
    public void withdraw(BigDecimal amount){
        validatePositiveAmount(amount);
        BigDecimal remaining =this.balance.subtract(amount);
        if(remaining.compareTo(MIN_BALANCE)<0){
            throw new InsufficientFundsException("withdrawal denied.Savings account must maintain at least 100 rs.");
        }
        this.balance=remaining;
        recordTransaction("Withdraw",amount);
    }
}
