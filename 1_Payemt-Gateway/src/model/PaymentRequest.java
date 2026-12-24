package model;

import enums.PaymentType;

import java.math.BigDecimal;
import java.util.UUID;

public class PaymentRequest {
    private final String userId;
    private final String merchantId;
    private final BigDecimal amount;
    private final PaymentType paymentType;
    private final String idempotencyKey;

   public  PaymentRequest(String userId, String merchantId, BigDecimal amount, PaymentType paymentType, String idempotency101) {
        this.userId = userId;
        this.merchantId = merchantId;
        this.amount = amount;
        this.paymentType = paymentType;
        this.idempotencyKey = UUID.randomUUID().toString();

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
    public String getIdempotencyKey() {
        return idempotencyKey;
    }


}
