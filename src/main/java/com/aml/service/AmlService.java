package com.aml.service;

import com.aml.model.*;
import com.aml.service.strategy.ComplianceQAStrategy;
import com.aml.service.strategy.SarDraftStrategy;
import com.aml.service.strategy.TransactionRiskStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AmlService {

    // Spring injects these directly — clean, no map needed
    // since each feature has a typed method, direct injection is cleaner here
    private final TransactionRiskStrategy transactionRiskStrategy;
    private final SarDraftStrategy sarDraftStrategy;
    private final ComplianceQAStrategy complianceQAStrategy;

    public TransactionRiskResponse analyzeTransactionRisk(TransactionRiskRequest request) {
        return transactionRiskStrategy.analyze(request);
    }

    public String generateSarDraft(SarDraftRequest request) {
        return sarDraftStrategy.analyze(request);
    }

    public String answerComplianceQuery(ChatMessage message) {
        return complianceQAStrategy.analyze(message);
    }
}