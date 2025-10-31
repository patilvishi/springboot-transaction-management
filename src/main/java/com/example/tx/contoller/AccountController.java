package com.example.tx.controller;

import com.example.tx.service.AccountService;
import com.example.tx.service.TransactionalAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final TransactionalAccountService transactionalService;

    @PostMapping("/transfer")
    public String transfer(@RequestParam Long from,
                           @RequestParam Long to,
                           @RequestParam double amount) {
        accountService.transfer(from, to, amount);
        return "Declarative transfer successful!";
    }

    @PostMapping("/programmatic-transfer")
    public String programmaticTransfer(@RequestParam Long from,
                                       @RequestParam Long to,
                                       @RequestParam double amount) {
        transactionalService.programmaticTransfer(from, to, amount);
        return "Programmatic transfer successful!";
    }
}
