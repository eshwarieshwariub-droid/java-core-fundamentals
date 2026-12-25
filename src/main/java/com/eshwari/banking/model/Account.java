package com.eshwari.banking.model;

import com.eshwari.banking.exception.InvalidAmountException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public  abstract class Account {
    private final String accountNumber;
    private final String holderName;
    protected BigDecimal balance;
    private final List<Transaction>  history=new ArrayList<>();

    public Account(String accountNumber,String holderName,BigDecimal initialDeposit){
        if(initialDeposit==null||initialDeposit.compareTo(BigDecimal.ZERO)<0){
            throw new InvalidAmountException("Initial deposit cannot be negetive .");
        }
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.balance=initialDeposit;
        recordTransaction("open",initialDeposit);
    }
    protected void recordTransaction(String type,BigDecimal amount){
        history.add(new Transaction(LocalDateTime.now(),type,amount,this.balance));
    }
    protected void validatePositiveAmount(BigDecimal amount){
        if(amount==null||amount.compareTo(BigDecimal.ZERO)<=0){
            throw new InvalidAmountException("Amount cannot be negative .");
        }
    }
    public void deposit(BigDecimal amount){
        validatePositiveAmount(amount);
        this.balance=this.balance.add(amount);
        recordTransaction("Deposit",amount);
    }
    public abstract void withdraw(BigDecimal amount);
    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }
     public String getHolderName(){
        return holderName;
     }
     public List<Transaction> getHistory(){
        return Collections.unmodifiableList(history);
     }
}
