package com.aml.controller;

import com.aml.model.*;
import com.aml.service.AmlService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/aml")
@RequiredArgsConstructor
public class AmlController {

    private final AmlService amlService;

    @PostMapping("/transaction/analyze")
    public ResponseEntity<ApiResponse<TransactionRiskResponse>> analyzeTransaction(
            @RequestBody TransactionRiskRequest request) {
        log.info("Transaction risk analysis | type={} country={}",
                request.getTransactionType(), request.getCountry());
        return ResponseEntity.ok(ApiResponse.ok(amlService.analyzeTransactionRisk(request)));
    }

    @PostMapping("/sar/generate")
    public ResponseEntity<ApiResponse<String>> generateSar(
            @RequestBody SarDraftRequest request) {
        log.info("SAR draft | subject={} account={}",
                request.getSubjectName(), request.getAccountNumber());
        return ResponseEntity.ok(ApiResponse.ok(amlService.generateSarDraft(request)));
    }

    @PostMapping("/compliance/query")
    public ResponseEntity<ApiResponse<String>> complianceQuery(
            @RequestBody ChatMessage message) {
        log.info("Compliance Q&A | message={}", message.getMessage());
        return ResponseEntity.ok(ApiResponse.ok(amlService.answerComplianceQuery(message)));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("AML Service running");
    }
}