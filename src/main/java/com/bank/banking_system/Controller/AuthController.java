package com.bank.banking_system.Controller;

import org.springframework.web.bind.annotation.*;
import com.bank.banking_system.dto.*;
import com.bank.banking_system.model.User;
import com.bank.banking_system.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest req) {
        User u = new User();
        u.setUsername(req.username);
        u.setPassword(req.password);
        return service.register(u);
    }
}
