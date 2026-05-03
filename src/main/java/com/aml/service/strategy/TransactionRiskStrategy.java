package com.aml.service.strategy;

import com.aml.model.TransactionRiskRequest;
import com.aml.model.TransactionRiskResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionRiskStrategy
        implements AmlAnalysisStrategy<TransactionRiskRequest, TransactionRiskResponse> {

    private final ChatClient chatClient;

    @Override
    public String getStrategyName() {
        return "TRANSACTION_RISK";
    }

    @Override
    public TransactionRiskResponse analyze(TransactionRiskRequest request) {
        log.debug("Analyzing transaction risk for amount: {}", request.getAmount());

        String prompt = buildPrompt(request);
        String aiResponse = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return parseResponse(aiResponse);
    }

    private String buildPrompt(TransactionRiskRequest req) {
        return String.format("""
                Analyze this transaction for AML risk. Respond in EXACTLY this format, no extra text:
                RISK_LEVEL: HIGH|MEDIUM|LOW
                TYPOLOGY: <name of laundering typology>
                EXPLANATION: <2-3 sentences>
                REGULATORY_REF: <applicable FATF/FinCEN/RBI rule>
                RECOMMENDED_ACTION: <what compliance officer should do>

                Transaction details:
                - Amount: $%.2f
                - Type: %s
                - Customer risk profile: %s
                - Country: %s
                - Context: %s
                """,
                req.getAmount(),
                req.getTransactionType(),
                req.getCustomerRiskProfile(),
                req.getCountry(),
                req.getAdditionalContext() != null ? req.getAdditionalContext() : "None"
        );
    }

    private TransactionRiskResponse parseResponse(String raw) {
        // parse the structured response line by line
        String riskLevel = extractField(raw, "RISK_LEVEL");
        String typology = extractField(raw, "TYPOLOGY");
        String explanation = extractField(raw, "EXPLANATION");
        String regulatoryRef = extractField(raw, "REGULATORY_REF");
        String recommendedAction = extractField(raw, "RECOMMENDED_ACTION");

        return TransactionRiskResponse.builder()
                .riskLevel(riskLevel)
                .typology(typology)
                .explanation(explanation)
                .regulatoryRef(regulatoryRef)
                .recommendedAction(recommendedAction)
                .build();
    }

    private String extractField(String text, String field) {
        for (String line : text.split("\n")) {
            if (line.startsWith(field + ":")) {
                return line.substring(field.length() + 1).trim();
            }
        }
        return "N/A";
    }
}