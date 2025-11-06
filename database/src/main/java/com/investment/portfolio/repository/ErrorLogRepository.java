package com.investment.portfolio.repository;

import com.investment.portfolio.entity.ErrorLog;
import com.investment.portfolio.model.ErrorSeverity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for Error Log operations
 */
@Repository
public interface ErrorLogRepository extends JpaRepository<ErrorLog, ErrorLog.ErrorLogId> {

    /**
     * Find errors by program
     */
    List<ErrorLog> findByProgramId(String programId);

    /**
     * Find errors by severity
     */
    List<ErrorLog> findByErrorSeverity(ErrorSeverity severity);

    /**
     * Find errors by date
     */
    List<ErrorLog> findByProcessDate(LocalDate date);

    /**
     * Find errors by date range
     */
    List<ErrorLog> findByProcessDateBetween(LocalDate startDate, LocalDate endDate);

    /**
     * Find recent errors with high severity
     */
    @Query("SELECT e FROM ErrorLog e WHERE e.errorSeverity IN ('ERROR', 'SEVERE', 'CRITICAL') " +
           "ORDER BY e.errorTimestamp DESC")
    List<ErrorLog> findRecentSevereErrors();

    /**
     * Count errors by severity
     */
    long countByErrorSeverity(ErrorSeverity severity);

    /**
     * Find errors by program and date
     */
    List<ErrorLog> findByProgramIdAndProcessDate(String programId, LocalDate date);

    /**
     * Delete old error logs
     */
    void deleteByProcessDateBefore(LocalDate date);
}
