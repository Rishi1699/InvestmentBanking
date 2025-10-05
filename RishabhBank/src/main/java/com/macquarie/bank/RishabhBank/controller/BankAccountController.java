package com.macquarie.bank.RishabhBank.controller;

import com.macquarie.bank.RishabhBank.entity.BankAccount;
import com.macquarie.bank.RishabhBank.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {

    @Autowired
    private BankAccountService service;

    @PostMapping
    public BankAccount createAccount(@RequestBody BankAccount account) {
        return service.createAccount(account);
    }

    @GetMapping
    public List<BankAccount> getAllAccounts() {
        return service.getAllAccounts();
    }

    @GetMapping("/{accountNumber}")
    public BankAccount getAccountByNumber(@PathVariable String accountNumber) {
        return service.getAccountByNumber(accountNumber);
    }

    @PutMapping("/{accountNumber}/deposit")
    public BankAccount deposit(@PathVariable String accountNumber, @RequestParam double amount) {
        return service.deposit(accountNumber, amount);
    }

    @PutMapping("/{accountNumber}/withdraw")
    public BankAccount withdraw(@PathVariable String accountNumber, @RequestParam double amount) {
        return service.withdraw(accountNumber, amount);
    }
}
