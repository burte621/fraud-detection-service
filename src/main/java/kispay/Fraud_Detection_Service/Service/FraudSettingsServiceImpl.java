package kispay.Fraud_Detection_Service.Service;

import kispay.Fraud_Detection_Service.FraudSettingsDTO.FraudSettings;
import kispay.Fraud_Detection_Service.FraudSettingsEntity.FraudSettingsEntity;
import kispay.Fraud_Detection_Service.FraudSettingsRepository.FraudSettingsRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class FraudSettingsServiceImpl implements FraudSettingsService {

    private final FraudSettingsRepository repository;

    public FraudSettingsServiceImpl(FraudSettingsRepository repository) {
        this.repository = repository;
    }

    @Override
    public FraudSettings getCurrentSettings() {
        return repository.findLatest()
                .map(this::convertToDto)
                .orElseGet(() -> new FraudSettings(10000.0, 5, 3, 2.0)); // froud values
    }

    @Override
    public FraudSettings saveSettings(FraudSettings settings) {
        FraudSettingsEntity entity = convertToEntity(settings);
        entity.setUpdatedAt(LocalDateTime.now());
        FraudSettingsEntity savedEntity = repository.save(entity);
        return convertToDto(savedEntity);
    }

    private FraudSettings convertToDto(FraudSettingsEntity entity) {
        FraudSettings dto = new FraudSettings();
        dto.setFlaggedTransactionAmount(entity.getFlaggedTransactionAmount());
        dto.setTransactionsPerMinute(entity.getTransactionsPerMinute());
        dto.setAllowedTransactionsPerDevice(entity.getAllowedTransactionsPerDevice());
        dto.setThresholdDeviation(entity.getThresholdDeviation());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }

    private FraudSettingsEntity convertToEntity(FraudSettings dto) {
        FraudSettingsEntity entity = new FraudSettingsEntity();
        entity.setFlaggedTransactionAmount(dto.getFlaggedTransactionAmount());
        entity.setTransactionsPerMinute(dto.getTransactionsPerMinute());
        entity.setAllowedTransactionsPerDevice(dto.getAllowedTransactionsPerDevice());
        entity.setThresholdDeviation(dto.getThresholdDeviation());
        entity.setUpdatedAt(dto.getUpdatedAt());
        return entity;
    }
}