package com.joasasewe.bankapp.model;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CustomerTransaction {

    @NotBlank(message = "Origin account number is required")
    private String originAccountNumber;
    @NotBlank(message = "Destination account number is required")
    private String destinationAccountNumber;

    @NotNull(message = "Amount to send is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount to send must be greater than zero")
    private BigDecimal amountToSend;

    public CustomerTransaction() {
    }

    public CustomerTransaction(String originAccountNumber, String destinationAccountNumber, BigDecimal amountToSend) {
        this.originAccountNumber = originAccountNumber;
        this.destinationAccountNumber = destinationAccountNumber;
        this.amountToSend = amountToSend;
    }

    public String getOriginAccountNumber() {
        return originAccountNumber;
    }

    public void setOriginAccountNumber(String originAccountNumber) {
        this.originAccountNumber = originAccountNumber;
    }

    public String getDestinationAccountNumber() {
        return destinationAccountNumber;
    }

    public void setDestinationAccountNumber(String destinationAccountNumber) {
        this.destinationAccountNumber = destinationAccountNumber;
    }

    public BigDecimal getAmountToSend() {
        return amountToSend;
    }

    public void setAmountToSend(BigDecimal amountToSend) {
        this.amountToSend = amountToSend;
    }
}
