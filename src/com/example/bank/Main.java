package com.example.bank;

import com.example.bank.facade.BankingFacade;
import com.example.bank.repo.*;
import com.example.bank.service.InvestmentService;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AccountRepository baseRepo = new InMemoryAccountRepository();
        AccountRepository repo = new LoggingAccountRepository(baseRepo);
        BankingFacade facade = new BankingFacade(repo, new InvestmentService());

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println(
                    "\n1) Create account  2) Deposit  3) Withdraw  4) Transfer  5) Invest  6) Report  0) Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("id: ");
                        String id = sc.nextLine().trim();
                        System.out.print("owner: ");
                        String owner = sc.nextLine().trim();
                        System.out.print("type (checking/savings): ");
                        String type = sc.nextLine().trim();
                        System.out.print("initial (e.g. 100.00): ");
                        BigDecimal init = new BigDecimal(sc.nextLine().trim());
                        facade.createAccount(id, owner, type, init);
                        System.out.println("OK");
                        break;
                    case "2":
                        System.out.print("id: ");
                        id = sc.nextLine().trim();
                        System.out.print("amount: ");
                        BigDecimal dep = new BigDecimal(sc.nextLine().trim());
                        facade.deposit(id, dep);
                        System.out.println("OK");
                        break;
                    case "3":
                        System.out.print("id: ");
                        id = sc.nextLine().trim();
                        System.out.print("amount: ");
                        BigDecimal wd = new BigDecimal(sc.nextLine().trim());
                        facade.withdraw(id, wd);
                        System.out.println("OK");
                        break;
                    case "4":
                        System.out.print("from id: ");
                        String from = sc.nextLine().trim();
                        System.out.print("to id: ");
                        String to = sc.nextLine().trim();
                        System.out.print("amount: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        facade.transfer(from, to, amt);
                        System.out.println("OK");
                        break;
                    case "5":
                        System.out.print("id (only savings supports): ");
                        id = sc.nextLine().trim();
                        System.out.print("percent (e.g. 5 for 5%): ");
                        BigDecimal pct = new BigDecimal(sc.nextLine().trim());
                        facade.investWithSafetyMode(id, pct);
                        System.out.println("OK");
                        break;
                    case "6":
                        System.out.println("REPORT");
                        System.out.println(facade.report());
                        break;
                    case "0":
                        System.out.println("closed");
                        return;
                    default:
                        System.out.println("Unknown choice");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}
