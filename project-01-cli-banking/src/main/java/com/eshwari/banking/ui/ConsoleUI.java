package com.eshwari.banking.ui;

import com.eshwari.banking.exception.BankingException;
import com.eshwari.banking.model.Account;
import com.eshwari.banking.model.FixedAccount;
import com.eshwari.banking.model.LoanAccount;
import com.eshwari.banking.service.BankService;

import java.math.BigDecimal;
import java.util.Scanner;

public class ConsoleUI {
    private final BankService bankService;
    private final Scanner scanner;

    public ConsoleUI(BankService bankService) {
        this.bankService = bankService;
        this.scanner = new Scanner(System.in);
    }

    public void start(){
    boolean running=true;

    while(running){
        printMenu();
        String choice=scanner.nextLine().trim();

        try {
            switch (choice) {
                case "1" -> handleCreateAccount();
                case "2" -> handleDeposit();
                case "3" -> handleWithdraw();
                case "4" -> handleTransfer();
                case "5" -> handleBalanceInquiry();
                case "6" -> {
                    running = false;
                    System.out.println("Thank you for using CLI Banking System. Goodbye!");
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric value.");
        } catch (BankingException | IllegalArgumentException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }
    }
    }
    private void printMenu() {
        System.out.println("\n---------- CLI BANKING SYSTEM ----------");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit / Repay Loan");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer Money");
        System.out.println("5. Balance & Statement");
        System.out.println("6. Exit");
        System.out.print("Select option: ");
    }

    private void handleCreateAccount(){
        System.out.println("\nSelect Account Type:");
        System.out.println("  1 = Savings Account");
        System.out.println("  2 = Checking Account");
        System.out.println("  3 = Fixed Deposit (FD) Account");
        System.out.println("  4 = Loan Account");
        System.out.print("Choice: ");
        String type = scanner.nextLine().trim();

        System.out.println("Account Holder Name: ");
        String name=scanner.nextLine().trim();

        Account created;

        switch (type){
            case "1"->{
                System.out.print("Enter Initial Deposit Amount: ");
                BigDecimal deposit = new BigDecimal(scanner.nextLine().trim());
                created = bankService.createSavingsAccount(name, deposit);
            }
            case "2" -> {
                System.out.print("Enter Initial Deposit Amount: ");
                BigDecimal deposit = new BigDecimal(scanner.nextLine().trim());
                created = bankService.createCheckingAccount(name, deposit, new BigDecimal("2000.00"));
            }
            case "3" -> {
                System.out.print("Enter Fixed Deposit Amount (Min Rs 25000): ");
                BigDecimal amount = new BigDecimal(scanner.nextLine().trim());
                System.out.println("\n===== SELECT FIXED DEPOSIT SCHEME =====");
                System.out.println("  1 = 1 Year FD  (6.0% p.a.)");
                System.out.println("  2 = 3 Years FD (7.0% p.a.)");
                System.out.println("  3 = 5 Years FD (7.5% p.a.)");
                System.out.print("Choice: ");
                int scheme = Integer.parseInt(scanner.nextLine().trim());
                created = bankService.createFixedAccount(name, amount, scheme);
            }
            case "4" -> {
                System.out.print("Enter Loan Amount (Min Rs 10000): ");
                BigDecimal amount = new BigDecimal(scanner.nextLine().trim());
                System.out.println("\n===== SELECT LOAN SCHEME =====");
                System.out.println("  1 = Personal Loan   (11.5% p.a., 24 months)");
                System.out.println("  2 = Home Loan       (8.5% p.a., 240 months)");
                System.out.println("  3 = Education Loan  (9.0% p.a., 60 months)");
                System.out.println("  4 = Vehicle Loan    (9.5% p.a., 60 months)");
                System.out.print("Choice: ");
                int scheme = Integer.parseInt(scanner.nextLine().trim());
                created = bankService.createLoanAccount(name, amount, scheme);
            }
            default -> {
                System.out.println("Invalid account type.");
                return;
            }
        }

        System.out.println("Account created! Number: " + created.getAccountNumber());
    }
    private void handleDeposit() {
        System.out.print("Account Number: ");
        String accNum = scanner.nextLine().trim();
        System.out.print("Amount to Deposit / Repay: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

        Account acc = bankService.getAccount(accNum);
        acc.deposit(amount);
        System.out.println("Success! Updated Balance: Rs " + acc.getBalance());
    }
    private void handleWithdraw() {
        System.out.print("Account Number: ");
        String accNum = scanner.nextLine().trim();
        System.out.print("Amount to Withdraw: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

        Account acc = bankService.getAccount(accNum);
        acc.withdraw(amount);
        System.out.println("Success! Updated Balance: Rs " + acc.getBalance());
    }
    private void handleTransfer() {
        System.out.print("Source Account Number: ");
        String from = scanner.nextLine().trim();
        System.out.print("Destination Account Number: ");
        String to = scanner.nextLine().trim();
        System.out.print("Transfer Amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

        bankService.transfer(from, to, amount);
        System.out.println("Successfully transferred Rs " + amount + " from " + from + " to " + to);
    }
    private void handleBalanceInquiry() {
        System.out.print("Account Number: ");
        String accNum = scanner.nextLine().trim();
        Account acc = bankService.getAccount(accNum);

        System.out.printf("%nHolder: %s | Balance: Rs %s%n", acc.getHolderName(), acc.getBalance());

        if (acc instanceof FixedAccount fd) {
            fd.displayAccountDetails();
        } else if (acc instanceof LoanAccount loan) {
            loan.displayLoanDetails();
        }

        System.out.println("\n--- Transaction History ---");
        acc.getHistory().forEach(tx ->
                System.out.printf("  [%s] %-18s Rs %s (Bal: Rs %s)%n",
                        tx.timestamp(), tx.type(), tx.amount(), tx.postBalance())
        );
    }
}







