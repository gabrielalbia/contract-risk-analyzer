package com.gabriel.contractrisk.service;

import org.springframework.stereotype.Service;

import com.gabriel.contractrisk.model.Contract;
import com.gabriel.contractrisk.model.RiskLevel;

@Service
public class RiskAnalyzerService {

    public RiskLevel analyzeRisk(Contract contract) {
        int score = 0;

        if (contract.getValue() != null && contract.getValue() > 500000) {
            score += 3;
        }

        if (contract.getDurationMonths() != null && contract.getDurationMonths() > 24) {
            score += 2;
        }

        if (contract.getDescription() != null) {
            String desc = contract.getDescription().toLowerCase();
            if (desc.contains("penalty") || desc.contains("liability")) {
                score += 2;
            }
        }

        if (score <= 2) return RiskLevel.LOW;
        if (score <= 4) return RiskLevel.MEDIUM;
        return RiskLevel.HIGH;
    }
}
