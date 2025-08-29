package com.fraud.service;

import java.math.BigDecimal;

/**
 * Result object for fraud evaluation.
 */
public class FraudEvaluationResult {
    private Integer returnCode;
    private String message;
    private String additionalData;
    private BigDecimal actimizeAnalyticsScore;
    private BigDecimal actimizeTransactionScore;
    private Boolean isAlertGenerated;
    private String modelScoreCd;
    private String operationKey;
    private String transactionKey;
    private BigDecimal userAnalyticsScore;

    public Integer getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(Integer returnCode) {
        this.returnCode = returnCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAdditionalData() {
        return additionalData;
    }

    public void setAdditionalData(String additionalData) {
        this.additionalData = additionalData;
    }

    public BigDecimal getActimizeAnalyticsScore() {
        return actimizeAnalyticsScore;
    }

    public void setActimizeAnalyticsScore(BigDecimal actimizeAnalyticsScore) {
        this.actimizeAnalyticsScore = actimizeAnalyticsScore;
    }

    public BigDecimal getActimizeTransactionScore() {
        return actimizeTransactionScore;
    }

    public void setActimizeTransactionScore(BigDecimal actimizeTransactionScore) {
        this.actimizeTransactionScore = actimizeTransactionScore;
    }

    public Boolean getIsAlertGenerated() {
        return isAlertGenerated;
    }

    public void setIsAlertGenerated(Boolean isAlertGenerated) {
        this.isAlertGenerated = isAlertGenerated;
    }

    public String getModelScoreCd() {
        return modelScoreCd;
    }

    public void setModelScoreCd(String modelScoreCd) {
        this.modelScoreCd = modelScoreCd;
    }

    public String getOperationKey() {
        return operationKey;
    }

    public void setOperationKey(String operationKey) {
        this.operationKey = operationKey;
    }

    public String getTransactionKey() {
        return transactionKey;
    }

    public void setTransactionKey(String transactionKey) {
        this.transactionKey = transactionKey;
    }

    public BigDecimal getUserAnalyticsScore() {
        return userAnalyticsScore;
    }

    public void setUserAnalyticsScore(BigDecimal userAnalyticsScore) {
        this.userAnalyticsScore = userAnalyticsScore;
    }
}