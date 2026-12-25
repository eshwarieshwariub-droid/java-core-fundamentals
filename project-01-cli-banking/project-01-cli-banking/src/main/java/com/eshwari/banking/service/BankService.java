package com.eshwari.banking.service;

import com.eshwari.banking.exception.*;
import com.eshwari.banking.model.*;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BankService {
    private final Map<String,Account> accounts=new HashMap<>();

    public Account createSavingsAccount(String holderName,BigDecimal initialDeposit){
        String accNum= generateAccountNumber("SAV");
        Account account=new SavingsAccount(accNum,holderName,initialDeposit);
        accounts.put(accNum,account);
        return account;
    }
    public Account createCheckingAccount(String holderName,BigDecimal initialDeposit,BigDecimal overdraftLimit){
        String accNum= generateAccountNumber("CHK");
        Account account=new CheckingAccount(accNum,holderName,initialDeposit,overdraftLimit);
        accounts.put(accNum,account);
        return account;
    }
    public Account createFixedAccount(String holderName,BigDecimal initialDeposit,int schemeChoice){
        String accNum= generateAccountNumber("FIX");
        Account account=new FixedAccount(accNum,holderName,initialDeposit,schemeChoice);
        accounts.put(accNum,account);
        return account;
    }
    public Account createLoanAccount(String holderName, BigDecimal loanAmount, int schemeChoice) {
        String accNum = generateAccountNumber("LN");
        Account account = new LoanAccount(accNum, holderName, loanAmount, schemeChoice);
        accounts.put(accNum, account);
        return account;
    }

    public Account getAccount(String accountNumber){
        String noramlized=accountNumber.trim().toUpperCase();
        Account account=accounts.get(accountNumber);
        if(account==null){
            throw new AccountNotFoundException("Account not found");
        }
        return account;
    }

    public void transfer(String fromAccNum,String toAccNum,BigDecimal amount){
        if (fromAccNum.equals(toAccNum)){
            throw new BankingException("cannot transer to the same account");
        }
        Account source=getAccount(fromAccNum);
        Account target=getAccount(toAccNum);

        source.withdraw(amount);
        target.deposit(amount);
    }


    private String generateAccountNumber(String prefix){
        return prefix +"-"+UUID.randomUUID().toString().substring(0,6).toUpperCase();
    }
}
