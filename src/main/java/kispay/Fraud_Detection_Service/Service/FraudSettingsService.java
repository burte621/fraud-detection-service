package kispay.Fraud_Detection_Service.Service;

import kispay.Fraud_Detection_Service.FraudSettingsDTO.FraudSettings;
import org.springframework.stereotype.Service;

@Service
public interface FraudSettingsService {
    FraudSettings getCurrentSettings();
    FraudSettings saveSettings(FraudSettings settings);
}
