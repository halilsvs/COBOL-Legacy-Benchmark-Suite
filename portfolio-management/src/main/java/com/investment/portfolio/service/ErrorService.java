package com.investment.portfolio.service;

import com.investment.portfolio.entity.ErrorLog;
import com.investment.portfolio.model.ErrorSeverity;
import com.investment.portfolio.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Error Service - implements ERRPROC COBOL program functionality
 * Logs errors to ERRLOG table
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ErrorService {

    private final ErrorLogRepository errorLogRepository;

    /**
     * Log error
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logError(String programId, String errorMessage, Exception exception, String userId) {
        logError(programId, "A", ErrorSeverity.ERROR, errorMessage,
                exception != null ? exception.getMessage() : null, userId);
    }

    /**
     * Log error with full details
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logError(String programId, String errorType, ErrorSeverity severity,
                        String errorMessage, String additionalInfo, String userId) {
        try {
            ErrorLog errorLog = ErrorLog.builder()
                .errorTimestamp(LocalDateTime.now())
                .programId(programId)
                .errorType(errorType)
                .errorSeverity(severity)
                .errorCode(generateErrorCode(severity))
                .errorMessage(errorMessage)
                .userId(userId)
                .additionalInfo(additionalInfo)
                .build();

            errorLogRepository.save(errorLog);
            log.error("Error logged: {} - {} - {}", programId, severity, errorMessage);

        } catch (Exception e) {
            log.error("Failed to log error to database", e);
        }
    }

    /**
     * Log system error
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logSystemError(String programId, String errorMessage, String additionalInfo) {
        logError(programId, "S", ErrorSeverity.SEVERE, errorMessage, additionalInfo, "SYSTEM");
    }

    /**
     * Log data error
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logDataError(String programId, String errorMessage, String additionalInfo) {
        logError(programId, "D", ErrorSeverity.ERROR, errorMessage, additionalInfo, "SYSTEM");
    }

    /**
     * Log warning
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logWarning(String programId, String message, String userId) {
        logError(programId, "A", ErrorSeverity.WARNING, message, null, userId);
    }

    /**
     * Generate error code based on severity
     */
    private String generateErrorCode(ErrorSeverity severity) {
        String prefix = switch (severity) {
            case INFO -> "INF";
            case WARNING -> "WRN";
            case ERROR -> "ERR";
            case SEVERE -> "SEV";
            case CRITICAL -> "CRT";
        };
        return String.format("%s%05d", prefix, (int)(Math.random() * 100000));
    }
}
