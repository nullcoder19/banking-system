package com.bank.banking_system.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.bank.banking_system.model.*;
import com.bank.banking_system.repository.*;

import java.util.List;

@Service
public class TransactionService {

    private final AccountRepository accountRepo;
    private final TransactionRepository txnRepo;

    public TransactionService(AccountRepository a, TransactionRepository t) {
        this.accountRepo = a;
        this.txnRepo = t;
    }

    @Transactional
    public void transfer(String from, String to, double amount) {

        Account sender = accountRepo.findByAccountNumber(from);
        Account receiver = accountRepo.findByAccountNumber(to);

        if (sender.getBalance() < amount)
            throw new RuntimeException("Insufficient Balance");

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        txnRepo.save(new Transaction(amount, "DEBIT", sender));
        txnRepo.save(new Transaction(amount, "CREDIT", receiver));
    }

    public List<Transaction> history(String accNo) {
        return txnRepo.findByAccount_AccountNumber(accNo);
    }
}
