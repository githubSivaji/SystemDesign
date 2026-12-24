package model;

public class Merchant {

    private final String merchantId;
    private String merchantName;
    private String email;
    private String phone;
    private boolean active;

    public Merchant(
            String merchantId,
            String merchantName,
            String email,
            String phone) {

        this.merchantId = merchantId;
        this.merchantName = merchantName;
        this.email = email;
        this.phone = phone;
        this.active = true;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }
}