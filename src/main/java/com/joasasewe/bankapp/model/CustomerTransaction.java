package com.joasasewe.bankapp.model;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "customer_transaction")
public class CustomerTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Origin account number is required")
    @Column(name = "origin_account_number", nullable = false)
    private String originAccountNumber;
    @NotBlank(message = "Destination account number is required")
    @Column(name = "destination_account_number", nullable = false)
    private String destinationAccountNumber;

    @NotNull(message = "Amount to send is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount to send must be greater than zero")
    @Column(name = "amount_to_send", nullable = false, precision = 38, scale = 2)
    private BigDecimal amountToSend;

    public CustomerTransaction() {
    }

    public CustomerTransaction(String originAccountNumber, String destinationAccountNumber, BigDecimal amountToSend) {
        this.originAccountNumber = originAccountNumber;
        this.destinationAccountNumber = destinationAccountNumber;
        this.amountToSend = amountToSend;
    }

    public UUID getId() {
        return id;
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
