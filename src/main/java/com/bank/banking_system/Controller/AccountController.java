package com.bank.banking_system.Controller;

import org.springframework.web.bind.annotation.*;
import com.bank.banking_system.model.*;
import com.bank.banking_system.service.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accService;
    private final UserService userService;

    public AccountController(AccountService a, UserService u) {
        this.accService = a;
        this.userService = u;
    }

    @PostMapping("/create/{username}")
    public Account create(@PathVariable String username) {
        User user = userService.findByUsername(username);
        return accService.createAccount(user);
    }
}
