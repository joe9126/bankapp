package com.joasasewe.bankapp.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.joasasewe.bankapp.model.CustomerTransaction;

public interface CustomerTransactionRepository extends JpaRepository<CustomerTransaction, UUID> {
}
