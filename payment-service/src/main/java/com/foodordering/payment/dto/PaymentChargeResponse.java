package com.foodordering.payment.dto;

public class PaymentChargeResponse {
    private String transactionId;
    private String orderId;
    private String status;
    private String processedAt;

    public PaymentChargeResponse() {
    }

    public PaymentChargeResponse(String transactionId, String orderId, String status, String processedAt) {
        this.transactionId = transactionId;
        this.orderId = orderId;
        this.status = status;
        this.processedAt = processedAt;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getProcessedAt() {
        return processedAt;
    }

    public void setProcessedAt(String processedAt) {
        this.processedAt = processedAt;
    }
}
