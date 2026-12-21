package com.joasasewe.bankapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.joasasewe.bankapp.model.CustomerTransaction;
import com.joasasewe.bankapp.service.CustomerAccountService;

import jakarta.validation.Valid;

@RestController
public class BankAccountController {

    private final CustomerAccountService accountService;

    public BankAccountController(CustomerAccountService accountService) {
        this.accountService = accountService;
    }

    @PatchMapping("/transfer-funds")
    public ResponseEntity<String> transferFunds(@Valid @RequestBody CustomerTransaction customerTransaction) {
        String result = accountService.transferFunds(
                customerTransaction.getOriginAccountNumber(),
                customerTransaction.getDestinationAccountNumber(),
                customerTransaction.getAmountToSend());
        return ResponseEntity.ok(result);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleInvalidTransfer(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().body(exception.getMessage());
    }
}
