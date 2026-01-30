package com.bank.banking_system.Controller;

import org.springframework.web.bind.annotation.*;
import com.bank.banking_system.dto.TransferRequest;
import com.bank.banking_system.model.Transaction;
import com.bank.banking_system.service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/transfer")
    public String transfer(@RequestBody TransferRequest req) {
        service.transfer(req.fromAccount, req.toAccount, req.amount);
        return "Transfer Successful";
    }

    @GetMapping("/{accountNumber}")
    public List<Transaction> history(@PathVariable String accountNumber) {
        return service.history(accountNumber);
    }
}
