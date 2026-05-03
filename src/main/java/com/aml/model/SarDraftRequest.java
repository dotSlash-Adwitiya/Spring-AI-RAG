package com.aml.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SarDraftRequest {

    @NotBlank
    private String subjectName;

    @NotBlank
    private String accountNumber;

    @NotBlank
    private String suspiciousActivityDescription;

    @NotBlank
    private String activityPeriod;

    @NotBlank
    private String filingOfficer;
}