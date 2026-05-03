package com.aml.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransactionRiskRequest {

    @NotNull
    @Positive
    private Double amount;

    @NotBlank
    private String transactionType;   // Cash deposit, Wire transfer, etc.

    @NotBlank
    private String customerRiskProfile; // Low, Medium, High, PEP

    @NotBlank
    private String country;

    private String additionalContext; // optional
}