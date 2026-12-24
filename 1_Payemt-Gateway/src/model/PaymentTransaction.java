package model;

import enums.PaymentStatus;
import enums.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class PaymentTransaction {

    private final String transactionId;
    private final String userId;
    private final String merchantId;
    private final BigDecimal amount;
    private final PaymentType paymentType;

    private PaymentStatus status;
    private int attemptCount;

    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public PaymentTransaction(
            String userId,
            String merchantId,
            BigDecimal amount,
            PaymentType paymentType) {

        this.transactionId = UUID.randomUUID().toString();
        this.userId = userId;
        this.merchantId = merchantId;
        this.amount = amount;
        this.paymentType = paymentType;

        this.status = PaymentStatus.PENDING;
        this.attemptCount = 0;

        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public void incrementAttemptCount() {
        this.attemptCount++;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateStatus(PaymentStatus status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getUserId() {
        return userId;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
