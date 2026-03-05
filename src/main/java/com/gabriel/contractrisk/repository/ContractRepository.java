package com.gabriel.contractrisk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gabriel.contractrisk.model.Contract;

public interface ContractRepository extends JpaRepository<Contract, Long> {
}