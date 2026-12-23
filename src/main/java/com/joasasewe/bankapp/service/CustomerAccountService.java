package com.joasasewe.bankapp.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.joasasewe.bankapp.model.CustomerAccount;
import com.joasasewe.bankapp.repository.CustomerAccountRepository;

@Service
public class CustomerAccountService {

    private final CustomerAccountRepository customerAccountRepository;
    private final CustomerTransactionService customerTransactionService;

    public CustomerAccountService(
            CustomerAccountRepository customerAccountRepository,
            CustomerTransactionService customerTransactionService) {
        this.customerAccountRepository = customerAccountRepository;
        this.customerTransactionService = customerTransactionService;
    }

    public boolean isAccountBalanceValid(String accountNumber) {
        return customerAccountRepository.findByAccountNumber(accountNumber)
                .map(CustomerAccount::getAccountBalance)
                .map(balance -> balance.compareTo(BigDecimal.ZERO) > 0)
                .orElse(false);
    }

    @Transactional
    public String transferFunds(String originAccountNumber, String destinationAccountNumber, BigDecimal amountToSend) {
        if (originAccountNumber.equals(destinationAccountNumber)) {
            throw new IllegalArgumentException("Origin and destination account numbers must be different");
        }

        if (amountToSend == null || amountToSend.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Please provide amount to send");
        }

        CustomerAccount originAccount = customerAccountRepository.findByAccountNumber(originAccountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Origin account number does not exist"));
        CustomerAccount destinationAccount = customerAccountRepository.findByAccountNumber(destinationAccountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Destination account number does not exist"));

        if (Boolean.FALSE.equals(originAccount.getActive())) {
            throw new IllegalArgumentException("Origin account is not active");
        }
        if (Boolean.FALSE.equals(destinationAccount.getActive())) {
            throw new IllegalArgumentException("Destination account is not active");
        }

        BigDecimal originBalance = originAccount.getAccountBalance();
        if (originBalance == null || originBalance.compareTo(amountToSend) < 0) {
            throw new IllegalArgumentException("Your account balance is insufficient");
        }

        BigDecimal destinationBalance = destinationAccount.getAccountBalance() == null
                ? BigDecimal.ZERO
                : destinationAccount.getAccountBalance();

        originAccount.setAccountBalance(originBalance.subtract(amountToSend));
        destinationAccount.setAccountBalance(destinationBalance.add(amountToSend));

        customerAccountRepository.save(originAccount);
        customerAccountRepository.save(destinationAccount);
        customerTransactionService.recordTransaction(originAccountNumber, destinationAccountNumber, amountToSend);

        return "Transfer successful. New balance: " + originAccount.getAccountBalance();
    }
}
