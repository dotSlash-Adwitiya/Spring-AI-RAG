package com.aml.service.strategy;

import com.aml.model.SarDraftRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SarDraftStrategy
        implements AmlAnalysisStrategy<SarDraftRequest, String> {

    private final ChatClient chatClient;

    @Override
    public String getStrategyName() {
        return "SAR_DRAFT";
    }

    @Override
    public String analyze(SarDraftRequest request) {
        log.debug("Generating SAR draft for subject: {}", request.getSubjectName());

        return chatClient.prompt()
                .user(buildPrompt(request))
                .call()
                .content();
    }

    private String buildPrompt(SarDraftRequest req) {
        return String.format("""
                Draft a formal Suspicious Activity Report (SAR) using FinCEN/FATF standards.
                Use professional regulatory language. Structure it with clear sections.

                Subject Name: %s
                Account Number: %s
                Activity Period: %s
                Filing Officer: %s
                Suspicious Activity: %s
                """,
                req.getSubjectName(),
                req.getAccountNumber(),
                req.getActivityPeriod(),
                req.getFilingOfficer(),
                req.getSuspiciousActivityDescription()
        );
    }
}