package com.eshwari.banking.model;

import com.eshwari.banking.exception.BankingException;
import com.eshwari.banking.exception.InsufficientFundsException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;


public class FixedAccount extends Account {
    private static final BigDecimal MIN_DEPOSIT=new BigDecimal("25000");

    private int schemeChoice;
    private int term;
    private BigDecimal interestRate;
    private BigDecimal principal;
    private BigDecimal maturityAmount;

    private LocalDate creationDate;
    private LocalDate maturityDate;

    private boolean closed =false;


    public FixedAccount(String accountNumber, String holderName,BigDecimal initialDeposit,int schemeChoice) {
        super(accountNumber,holderName,initialDeposit);
        validateMinimumDeposit(initialDeposit);

        this.principal=initialDeposit;
        this.creationDate=LocalDate.now();

        setScheme(schemeChoice);
        calculateMaturity();

        displayAccountDetails();


    }

    public void validateMinimumDeposit(BigDecimal amount){
        if(amount==null|| amount.compareTo(MIN_DEPOSIT)<0){
            throw new IllegalArgumentException("Minimum deposit amount is "+MIN_DEPOSIT);
        }
    }

    public void setScheme(int choice){
        this.schemeChoice=choice;

        switch(choice){
            case 1:
                term=1;
                interestRate=new BigDecimal("6.0");
                break;

                case 2:
                    term =3;
                    interestRate=new BigDecimal("7.0");
                    break;

                    case 3:
                        term =5;
                        interestRate=new BigDecimal("7.5");
                        break;

                        default:
                            throw new IllegalArgumentException("Invalid choice");
        }
    }
     public void calculateMaturity(){
        maturityDate=creationDate.plusYears(term);

        BigDecimal interestAmount=principal
                .multiply(interestRate)
                .multiply(BigDecimal.valueOf(term))
                .divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);

        maturityAmount=principal.add(interestAmount);
     }

     @Override
    public void withdraw(BigDecimal maturityAmount) {
         if (closed) {
             throw new IllegalArgumentException("FD account is already closed");
         }
         if (LocalDate.now().isBefore(maturityDate)) {
             throw new BankingException("withdrawal is not allowed before maturity date: "+maturityDate);
         }


         this.balance = BigDecimal.ZERO;
         closed = true;

         recordTransaction("FD maturity withdrawal",maturityAmount);

         System.out.println("FD withdrawal successful!");
         System.out.println("Amount received: Rs " + maturityAmount);
         System.out.println("FD account closed successfully.");
     }

    public void displayAccountDetails() {

        System.out.println("\n===== FIXED DEPOSIT DETAILS =====");

        System.out.println("Scheme: " + schemeChoice);
        System.out.println("Principal: Rs " + principal);
        System.out.println("Term: " + term + " years");
        System.out.println("ROI: " + interestRate + "%");
        System.out.println("Creation Date: " + creationDate);
        System.out.println("Maturity Date: " + maturityDate);
        System.out.println("Maturity Amount: Rs " + maturityAmount);
        System.out.println("Status: " + (closed ? "Closed" : "Active"));
    }

    public BigDecimal getMaturityAmount(){
        return maturityAmount;
    }
    public LocalDate getMaturityDate(){
        return maturityDate;
    }

}
