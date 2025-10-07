package kispay.Fraud_Detection_Service.FraudSettingsController;


import kispay.Fraud_Detection_Service.FraudSettingsDTO.TransactionRequest;
import kispay.Fraud_Detection_Service.FraudSettingsDTO.FraudCheckResult;
import kispay.Fraud_Detection_Service.Service.FraudDetectionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fraud-check")
public class FraudDetectionController {

    private final FraudDetectionService fraudDetectionService;

    public FraudDetectionController(FraudDetectionService fraudDetectionService) {
        this.fraudDetectionService = fraudDetectionService;
    }

    @PostMapping
    public FraudCheckResult checkTransaction(@RequestBody TransactionRequest transaction) {
        System.out.println("🔄 Received fraud check request for user: " + transaction.getUserId());
        return fraudDetectionService.checkForFraud(transaction);
    }
}