package kispay.Fraud_Detection_Service.FraudSettingsDTO;


import java.time.LocalDateTime;

public class FraudSettings {
    private double flaggedTransactionAmount;
    private int transactionsPerMinute;
    private int allowedTransactionsPerDevice;
    private double thresholdDeviation;
    private LocalDateTime updatedAt;

    // Constructors
    public FraudSettings() {}

    public FraudSettings(double flaggedTransactionAmount, int transactionsPerMinute,
                         int allowedTransactionsPerDevice, double thresholdDeviation) {
        this.flaggedTransactionAmount = flaggedTransactionAmount;
        this.transactionsPerMinute = transactionsPerMinute;
        this.allowedTransactionsPerDevice = allowedTransactionsPerDevice;
        this.thresholdDeviation = thresholdDeviation;
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and setters (NO COMMAS after methods)
    public double getFlaggedTransactionAmount() {
        return flaggedTransactionAmount;
    }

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

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}