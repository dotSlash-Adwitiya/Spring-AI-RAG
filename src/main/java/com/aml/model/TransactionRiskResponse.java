package com.aml.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransactionRiskResponse {

    private String riskLevel;      // HIGH, MEDIUM, LOW
    private String typology;       // e.g. Structuring/Smurfing
    private String explanation;
    private String regulatoryRef;  // e.g. FATF Recommendation 20
    private String recommendedAction;
}