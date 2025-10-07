package kispay.Fraud_Detection_Service.FraudSettingsDTO;



import java.util.ArrayList;
import java.util.List;

public class FraudCheckResult {
    private boolean suspicious;
    private List<String> reasons = new ArrayList<>();
    private String transactionStatus;

    // Constructors
    public FraudCheckResult() {}

    public FraudCheckResult(boolean suspicious, List<String> reasons) {
        this.suspicious = suspicious;
        this.reasons = reasons;
        this.transactionStatus = suspicious ? "REJECTED" : "APPROVED";
    }

    // Getters and setters
    public boolean isSuspicious() { return suspicious; }
    public void setSuspicious(boolean suspicious) {
        this.suspicious = suspicious;
        this.transactionStatus = suspicious ? "REJECTED" : "APPROVED";
    }

    public List<String> getReasons() { return reasons; }
    public void setReasons(List<String> reasons) { this.reasons = reasons; }

    public String getTransactionStatus() { return transactionStatus; }
    public void setTransactionStatus(String transactionStatus) { this.transactionStatus = transactionStatus; }

    // Helper method
    public void addReason(String reason) {
        if (this.reasons == null) {
            this.reasons = new ArrayList<>();
        }
        this.reasons.add(reason);
    }
}