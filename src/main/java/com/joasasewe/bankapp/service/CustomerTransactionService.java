package com.joasasewe.bankapp.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.joasasewe.bankapp.model.CustomerTransaction;
import com.joasasewe.bankapp.repository.CustomerTransactionRepository;

@Service
public class CustomerTransactionService {

    private final CustomerTransactionRepository customerTransactionRepository;

    public CustomerTransactionService(CustomerTransactionRepository customerTransactionRepository) {
        this.customerTransactionRepository = customerTransactionRepository;
    }

    public CustomerTransaction recordTransaction(
            String originAccountNumber,
            String destinationAccountNumber,
            BigDecimal amountToSend) {
        return customerTransactionRepository.save(
                new CustomerTransaction(originAccountNumber, destinationAccountNumber, amountToSend));
    }
}
