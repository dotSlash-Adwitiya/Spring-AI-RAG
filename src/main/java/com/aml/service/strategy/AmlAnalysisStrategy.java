package com.aml.service.strategy;

public interface AmlAnalysisStrategy<REQ, RES> {
    RES analyze(REQ request);
    String getStrategyName(); // used for Map injection key
}