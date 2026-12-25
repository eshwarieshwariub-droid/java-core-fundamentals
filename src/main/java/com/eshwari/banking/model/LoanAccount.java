package com.eshwari.banking.model;

import com.eshwari.banking.exception.BankingException;
import com.eshwari.banking.exception.InvalidAmountException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class LoanAccount extends Account{
    private static final BigDecimal MIN_LOAN_AMOUNT=new BigDecimal("10000");

    private int schemeChoice;
    private String loanType;
    private  BigDecimal interestRate;
    private  int termMonths;
    private final BigDecimal emiAmount;
    private final LocalDate startDate;
    private BigDecimal loanAmount;
    private boolean closed=false;

    public LoanAccount(String accountNumber,String holderName, BigDecimal loanAmount, int schemeChoice) {
        super(accountNumber,holderName,loanAmount);

        if(loanAmount.compareTo(MIN_LOAN_AMOUNT)<0){
            throw new InvalidAmountException("Minimum loan amount is "+MIN_LOAN_AMOUNT);
        }
        this.startDate=LocalDate.now();
        setScheme(schemeChoice);
        this.emiAmount=calculateEMI(loanAmount,interestRate,termMonths);

        displayLoanDetails();
    }
    private void setScheme(int choice){
        this.schemeChoice=choice;

        switch(choice){
            case 1->{
                loanType="personal loan";
                interestRate=new BigDecimal("11.5");
                termMonths=24;
            }
            case 2->{
                loanType="Home loan";
                interestRate=new BigDecimal("8.5");
                termMonths=240;
            }
            case 3->{
                loanType="Education loan";
                interestRate=new BigDecimal("7.8");
                termMonths=60;
            }
            case 4->{
                loanType="Vehicle loan";
                interestRate=new BigDecimal("9.5");
                termMonths=60;
            }
            default -> throw new IllegalArgumentException("invalid loan scheme choice :"+ choice);

        }
    }

    private BigDecimal calculateEMI(BigDecimal principal,BigDecimal annualRate,int months){
        double r=annualRate.doubleValue()/(12*100);
        double p=principal.doubleValue();
        double factor=Math.pow(1+r,months);
        double emi = (p * r * factor) / (factor - 1);
        return BigDecimal.valueOf(emi).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public void deposit(BigDecimal amount) {
        if(closed){
            throw new BankingException("loan account is already closed");
        }
        validatePositiveAmount(amount);

        if(amount.compareTo(this.balance)>0){
            throw new InvalidAmountException("Repayment exceeds outstanding loan balance: RS"+this.balance);
        }

        this.balance=this.balance.subtract(amount);
        recordTransaction("LOAN_REPAYMENT",amount);

        if(this.balance.compareTo(BigDecimal.ZERO)==0){
            closed=true;
            System.out.println("Congratulations! The loan account has been closed");
        }
    }

    @Override
    public void withdraw(BigDecimal amount) {
        throw new BankingException("loan account is already withdrawn");
    }
    public void displayLoanDetails() {
        System.out.println("\n===== LOAN ACCOUNT DETAILS =====");
        System.out.println("Account Number:      " + getAccountNumber());
        System.out.println("Scheme (" + schemeChoice + "):          " + loanType);
        System.out.println("Outstanding Balance: Rs " + getBalance());
        System.out.println("Interest Rate:       " + interestRate + "% p.a.");
        System.out.println("Tenure:              " + termMonths + " months");
        System.out.println("Monthly EMI:         Rs " + emiAmount);
        System.out.println("Start Date:          " + startDate);
        System.out.println("Status:              " + (closed ? "Closed" : "Active"));
    }
    public BigDecimal getEmiAmount() { return emiAmount; }
    public String getLoanType() { return loanType; }
    public boolean isClosed() { return closed; }
}



