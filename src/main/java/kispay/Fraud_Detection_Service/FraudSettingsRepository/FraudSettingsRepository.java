package kispay.Fraud_Detection_Service.FraudSettingsRepository;

import kispay.Fraud_Detection_Service.FraudSettingsEntity.FraudSettingsEntity;  // Import the ENTITY, not DTO
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface FraudSettingsRepository extends JpaRepository<FraudSettingsEntity, Long> {

    @Query("SELECT f FROM FraudSettingsEntity f ORDER BY f.updatedAt DESC LIMIT 1")
    Optional<FraudSettingsEntity> findLatest();
}