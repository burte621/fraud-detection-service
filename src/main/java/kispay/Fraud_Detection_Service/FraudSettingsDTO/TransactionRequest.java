package kispay.Fraud_Detection_Service.FraudSettingsDTO;

import java.math.BigDecimal;

public class TransactionRequest {
    private Long userId;
    private String deviceId;
    private BigDecimal amount;
    private String merchant;

    // Constructors
    public TransactionRequest() {}

    public TransactionRequest(Long userId, String deviceId, BigDecimal amount, String merchant) {
        this.userId = userId;
        this.deviceId = deviceId;
        this.amount = amount;
        this.merchant = merchant;
    }



    // Getters and setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getMerchant() { return merchant; }
    public void setMerchant(String merchant) { this.merchant = merchant; }
}