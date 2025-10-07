package kispay.Fraud_Detection_Service.FraudSettingsRepository;


import kispay.Fraud_Detection_Service.FraudSettingsEntity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    // Count transactions for a user in the last X minutes
    @Query("SELECT COUNT(t) FROM TransactionEntity t WHERE t.userId = :userId AND t.createdAt >= :since")
    int countTransactionsSince(@Param("userId") Long userId, @Param("since") LocalDateTime since);

    // Count transactions by device
    @Query("SELECT COUNT(t) FROM TransactionEntity t WHERE t.deviceId = :deviceId")
    int countTransactionsByDevice(@Param("deviceId") String deviceId);

    // Get user's average transaction amount
    @Query("SELECT COALESCE(AVG(t.amount), 0) FROM TransactionEntity t WHERE t.userId = :userId")
    double getUserAverageTransaction(@Param("userId") Long userId);

    // Find transactions by user
    List<TransactionEntity> findByUserId(Long userId);
}