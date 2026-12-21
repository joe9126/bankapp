package com.joasasewe.bankapp.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.joasasewe.bankapp.model.CustomerAccount;


public interface CustomerAccountRepository extends JpaRepository<CustomerAccount, UUID>{

    boolean existsByAccountNumber(String accountNumber);

    Optional<CustomerAccount> findByAccountNumber(String accountNumber);

}
