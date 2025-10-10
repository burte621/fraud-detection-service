package kispay.Fraud_Detection_Service.Config;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TransactionConsumer {

    @KafkaListener(topics = "transactions", groupId = "fraud-service")
    public void consumeTransaction(String transactionJson) {
        System.out.println("📥 Transaction received from Kafka: " + transactionJson);
        // You can parse JSON and call your FraudDetectionService here
    }
}
