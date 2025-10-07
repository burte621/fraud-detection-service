package kispay.Fraud_Detection_Service.FraudSettingsEntity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_settings")
public class FraudSettingsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "flagged_transaction_amount")
    private double flaggedTransactionAmount;

    @Column(name = "transactions_per_minute")
    private int transactionsPerMinute;

    @Column(name = "allowed_transactions_per_device")
    private int allowedTransactionsPerDevice;

    @Column(name = "threshold_deviation")
    private double thresholdDeviation;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors, getters, and setters
    public FraudSettingsEntity() {}

    public FraudSettingsEntity(double flaggedTransactionAmount, int transactionsPerMinute,
                               int allowedTransactionsPerDevice, double thresholdDeviation) {
        this.flaggedTransactionAmount = flaggedTransactionAmount;
        this.transactionsPerMinute = transactionsPerMinute;
        this.allowedTransactionsPerDevice = allowedTransactionsPerDevice;
        this.thresholdDeviation = thresholdDeviation;
        this.updatedAt = LocalDateTime.now();
    }

    // Add all getters and setters here...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getFlaggedTransactionAmount() { return flaggedTransactionAmount; }
    public void setFlaggedTransactionAmount(double flaggedTransactionAmount) {
        this.flaggedTransactionAmount = flaggedTransactionAmount;
    }

    public int getTransactionsPerMinute() {
        return transactionsPerMinute;
    }

    public void setTransactionsPerMinute(int transactionsPerMinute) {
        this.transactionsPerMinute = transactionsPerMinute;
    }

    public int getAllowedTransactionsPerDevice() {
        return allowedTransactionsPerDevice;
    }

    public void setAllowedTransactionsPerDevice(int allowedTransactionsPerDevice) {
        this.allowedTransactionsPerDevice = allowedTransactionsPerDevice;
    }

    public double getThresholdDeviation() {
        return thresholdDeviation;
    }

    public void setThresholdDeviation(double thresholdDeviation) {
        this.thresholdDeviation = thresholdDeviation;
    }

    // ... include all other getters/setters
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}