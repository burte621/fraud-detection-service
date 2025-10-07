package kispay.Fraud_Detection_Service.FraudSettingsEntity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class TransactionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String deviceId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    private String merchant;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "is_suspicious")
    private boolean isSuspicious;

    // Constructors
    public TransactionEntity() {}

    public TransactionEntity(Long userId, String deviceId, BigDecimal amount, String merchant) {
        this.userId = userId;
        this.deviceId = deviceId;
        this.amount = amount;
        this.merchant = merchant;
        this.createdAt = LocalDateTime.now();
        this.isSuspicious = false;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getMerchant() { return merchant; }
    public void setMerchant(String merchant) { this.merchant = merchant; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isSuspicious() { return isSuspicious; }
    public void setSuspicious(boolean suspicious) { isSuspicious = suspicious; }
}