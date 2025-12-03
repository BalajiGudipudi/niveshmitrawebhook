package com.niveshmitra.niveshmitrawebhook.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentDetailDTO {

    @JsonProperty("payment_id")
    private String paymentId;

    @JsonProperty("feeAmount")
    private BigDecimal feeAmount;

    @JsonProperty("fee_status")
    private String feeStatus;

    @JsonProperty("transaction_id")
    private String transactionId;

    @JsonProperty("transaction_datetime")
    private String transactionDateTime; // keep as String for simplicity

    @JsonProperty("transactionAmount")
    private BigDecimal transactionAmount;

    // Getters and setters
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public BigDecimal getFeeAmount() { return feeAmount; }
    public void setFeeAmount(BigDecimal feeAmount) { this.feeAmount = feeAmount; }

    public String getFeeStatus() { return feeStatus; }
    public void setFeeStatus(String feeStatus) { this.feeStatus = feeStatus; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getTransactionDateTime() { return transactionDateTime; }
    public void setTransactionDateTime(String transactionDateTime) { this.transactionDateTime = transactionDateTime; }

    public BigDecimal getTransactionAmount() { return transactionAmount; }
    public void setTransactionAmount(BigDecimal transactionAmount) { this.transactionAmount = transactionAmount; }
}