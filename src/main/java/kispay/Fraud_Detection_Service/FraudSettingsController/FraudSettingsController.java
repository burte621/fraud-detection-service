package kispay.Fraud_Detection_Service.FraudSettingsController;

import kispay.Fraud_Detection_Service.FraudSettingsDTO.FraudSettings;
import kispay.Fraud_Detection_Service.Service.FraudSettingsService;
import kispay.Fraud_Detection_Service.Service.TransactionProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fraud-settings")
public class FraudSettingsController {

    private final FraudSettingsService service;

    public FraudSettingsController(FraudSettingsService service) {
        this.service = service;
    }

    @GetMapping("/get-settings")
    public ResponseEntity<FraudSettings> getSettings() {
        System.out.println("✅ GET /api/fraud-settings/get-settings called!");
        return ResponseEntity.ok(service.getCurrentSettings());
    }

    @PostMapping("/update-settings")
    public ResponseEntity<FraudSettings> saveSettings(@RequestBody FraudSettings settings) {
        System.out.println("✅ POST /api/fraud-settings/update-settings called!");
        return ResponseEntity.ok(service.saveSettings(settings));
    }
    @Autowired
    private TransactionProducer transactionProducer;

    public void sendSampleTransaction() {
        String sampleJson = "{\"userId\":1,\"amount\":14000.0,\"deviceId\":\"device123\"}";
        transactionProducer.sendTransaction(sampleJson);
    }

}