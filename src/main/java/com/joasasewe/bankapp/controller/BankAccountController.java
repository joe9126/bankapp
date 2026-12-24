package com.joasasewe.bankapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.joasasewe.bankapp.dto.ApiResponse;
import com.joasasewe.bankapp.model.CustomerTransaction;
import com.joasasewe.bankapp.service.CustomerAccountService;


import jakarta.validation.Valid;

@RestController
public class BankAccountController {

    private final CustomerAccountService accountService;

    public BankAccountController(CustomerAccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/transfer-funds")
    public ResponseEntity<ApiResponse<String>> transferFunds(@Valid @RequestBody CustomerTransaction customerTransaction) {
        String result = accountService.transferFunds(
                customerTransaction.getOriginAccountNumber(),
                customerTransaction.getDestinationAccountNumber(),
                customerTransaction.getAmountToSend());
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(ApiResponse.success(HttpStatus.CREATED.value(), result, null));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleInvalidTransfer(IllegalArgumentException exception) {
        return ResponseEntity.
               badRequest().
               body(ApiResponse.error(HttpStatus.BAD_REQUEST.value(),
                    exception.getMessage()));
    }
}
