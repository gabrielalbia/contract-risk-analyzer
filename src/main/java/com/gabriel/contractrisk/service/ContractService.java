package com.gabriel.contractrisk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gabriel.contractrisk.model.Contract;
import com.gabriel.contractrisk.model.RiskLevel;
import com.gabriel.contractrisk.repository.ContractRepository;

@Service
public class ContractService {

    private final ContractRepository contractRepository;

    public ContractService(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    public Contract createContract(Contract contract) {

        if (contract.getValue() > 500000 || contract.getDurationMonths() > 24) {
            contract.setRiskLevel(RiskLevel.HIGH);
        } else {
            contract.setRiskLevel(RiskLevel.LOW);
        }

        return contractRepository.save(contract);
    }

    public List<Contract> getAllContracts() {
        return contractRepository.findAll();
    }
}