package kispay.Fraud_Detection_Service.Service;

import kispay.Fraud_Detection_Service.FraudSettingsDTO.FraudSettings;
import kispay.Fraud_Detection_Service.FraudSettingsDTO.FraudCheckResult;
import kispay.Fraud_Detection_Service.FraudSettingsDTO.TransactionRequest;
import kispay.Fraud_Detection_Service.FraudSettingsEntity.TransactionEntity;
import kispay.Fraud_Detection_Service.FraudSettingsRepository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FraudDetectionService {

    private final FraudSettingsService fraudSettingsService;
    private final TransactionRepository transactionRepository;
    private final TransactionProducer transactionProducer;

    public FraudDetectionService(
            FraudSettingsService fraudSettingsService,
            TransactionRepository transactionRepository,
            TransactionProducer transactionProducer
    ) {
        this.fraudSettingsService = fraudSettingsService;
        this.transactionRepository = transactionRepository;
        this.transactionProducer = transactionProducer;
    }

    public FraudCheckResult checkForFraud(TransactionRequest transaction) {
        FraudSettings rules = fraudSettingsService.getCurrentSettings();
        FraudCheckResult result = new FraudCheckResult();

        System.out.println("🔍 Checking fraud rules for transaction: ETB" + transaction.getAmount());
        System.out.println("📋 Active rules: Amount Threshold=ETB" + rules.getFlaggedTransactionAmount() +
                ", TPM=" + rules.getTransactionsPerMinute() +
                ", Device Limit=" + rules.getAllowedTransactionsPerDevice() +
                ", Deviation=" + rules.getThresholdDeviation());

        // 🎯 RULE 1: Amount Threshold Check
        if (transaction.getAmount().doubleValue() > rules.getFlaggedTransactionAmount()) {
            result.setSuspicious(true);
            result.addReason("🚨 Transaction amount " + transaction.getAmount() + " ETB exceeds threshold " + rules.getFlaggedTransactionAmount());
        }

        // 🎯 RULE 2: Transactions Per Minute Check
        int recentTransactions = transactionRepository.countTransactionsSince(transaction.getUserId(), LocalDateTime.now().minusMinutes(1));
        if (recentTransactions >= rules.getTransactionsPerMinute()) {
            result.setSuspicious(true);
            result.addReason("⚡ User exceeded " + rules.getTransactionsPerMinute() + " transactions/min limit (current: " + recentTransactions + ")");
        }

        // 🎯 RULE 3: Device Transaction Limit Check
        int deviceTransactions = transactionRepository.countTransactionsByDevice(transaction.getDeviceId());
        if (deviceTransactions >= rules.getAllowedTransactionsPerDevice()) {
            result.setSuspicious(true);
            result.addReason("📱 Device exceeded " + rules.getAllowedTransactionsPerDevice() + " transactions limit (current: " + deviceTransactions + ")");
        }

        // 🎯 RULE 4: Statistical Deviation Check
        double userAvg = transactionRepository.getUserAverageTransaction(transaction.getUserId());
        if (userAvg > 0) {
            double deviation = Math.abs(transaction.getAmount().doubleValue() - userAvg) / userAvg;
            if (deviation > rules.getThresholdDeviation()) {
                result.setSuspicious(true);
                result.addReason("📊 Transaction deviates " + String.format("%.1f", deviation * 100) + "% from user's average " + String.format("%.2f", userAvg) + " ETB");
            }
        }

        // ✅ Determine transaction status
        result.setTransactionStatus(result.isSuspicious() ? "REJECTED" : "APPROVED");

        // 💾 Save to DB
        saveTransaction(transaction, result.isSuspicious());

        // 📤 Send to Kafka
        String transactionJson = "{\"userId\":" + transaction.getUserId() +
                ",\"amount\":" + transaction.getAmount() +
                ",\"deviceId\":\"" + transaction.getDeviceId() + "\"}";
        transactionProducer.sendTransaction(transactionJson);

        System.out.println("✅ Fraud check completed: " + (result.isSuspicious() ? "SUSPICIOUS" : "CLEAN"));
        return result;
    }

    private void saveTransaction(TransactionRequest transaction, boolean isSuspicious) {
        TransactionEntity entity = new TransactionEntity();
        entity.setUserId(transaction.getUserId());
        entity.setDeviceId(transaction.getDeviceId());
        entity.setAmount(transaction.getAmount());
        entity.setMerchant(transaction.getMerchant());
        entity.setSuspicious(isSuspicious);
        entity.setCreatedAt(LocalDateTime.now());

        transactionRepository.save(entity);
        System.out.println("💾 Transaction saved to database");
    }
}
