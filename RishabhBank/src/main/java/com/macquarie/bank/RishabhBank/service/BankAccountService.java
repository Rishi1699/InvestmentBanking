package com.macquarie.bank.RishabhBank.service;

import com.macquarie.bank.RishabhBank.entity.*;
import com.macquarie.bank.RishabhBank.repository.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankAccountService {

    @Autowired
    private BankAccountRepository repository;

    public BankAccount createAccount(BankAccount account) {
        return repository.save(account);
    }

    public List<BankAccount> getAllAccounts() {
        return repository.findAll();
    }

    public BankAccount getAccountByNumber(String accountNumber) {
        return repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    public BankAccount deposit(String accountNumber, double amount) {
        BankAccount account = getAccountByNumber(accountNumber);
        account.setBalance(account.getBalance() + amount);
        return repository.save(account);
    }

    public BankAccount withdraw(String accountNumber, double amount) {
        BankAccount account = getAccountByNumber(accountNumber);
        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }
        account.setBalance(account.getBalance() - amount);
        return repository.save(account);
    }
}
