package com.investment.portfolio.repository;

import com.investment.portfolio.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for Audit Log operations
 */
@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    /**
     * Find audit logs by user
     */
    List<AuditLog> findByUserId(String userId);

    /**
     * Find audit logs by program
     */
    List<AuditLog> findByProgramName(String programName);

    /**
     * Find audit logs by action
     */
    List<AuditLog> findByAction(String action);

    /**
     * Find audit logs by status
     */
    List<AuditLog> findByStatus(String status);

    /**
     * Find audit logs by time range
     */
    List<AuditLog> findByTimestampBetween(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * Find failed operations
     */
    @Query("SELECT a FROM AuditLog a WHERE a.status = 'FAIL' " +
           "ORDER BY a.timestamp DESC")
    List<AuditLog> findFailedOperations();

    /**
     * Find audit logs for a specific key
     */
    List<AuditLog> findByKeyInfoContaining(String keyInfo);

    /**
     * Count operations by user
     */
    long countByUserId(String userId);

    /**
     * Delete old audit logs
     */
    void deleteByTimestampBefore(LocalDateTime timestamp);
}
