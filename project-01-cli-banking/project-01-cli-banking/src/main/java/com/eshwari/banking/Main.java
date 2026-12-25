package com.eshwari.banking;

import com.eshwari.banking.service.BankService;
import com.eshwari.banking.ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        BankService bankService=new BankService();
        ConsoleUI ui=new ConsoleUI(bankService);
        ui.start();
    }
}
