package kispay.Fraud_Detection_Service.Service;


import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TransactionProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic = "transactions";

    public TransactionProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendTransaction(String transactionJson) {
        kafkaTemplate.send(topic, transactionJson);
        System.out.println("📤 Transaction sent to Kafka: " + transactionJson);
    }
}
