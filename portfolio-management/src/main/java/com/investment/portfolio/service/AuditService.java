package com.investment.portfolio.service;

import com.investment.portfolio.entity.AuditLog;
import com.investment.portfolio.entity.PortfolioMaster;
import com.investment.portfolio.entity.TransactionHistory;
import com.investment.portfolio.repository.AuditLogRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Audit Service - implements AUDPROC COBOL program functionality
 * Logs all operations to audit trail
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class AuditService {

    private final AuditLogRepository auditLogRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Log portfolio operation
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logPortfolioOperation(String action, PortfolioMaster portfolio,
                                     PortfolioMaster before, PortfolioMaster after,
                                     String userId, String status) {
        try {
            AuditLog auditLog = AuditLog.builder()
                .timestamp(LocalDateTime.now())
                .systemId("PORTMGMT")
                .userId(userId)
                .programName("PORTMSTR")
                .terminalId("WEB")
                .auditType("TRAN")
                .action(action)
                .status(status.equals("SUCCESS") ? "SUCC" : "FAIL")
                .keyInfo(portfolio.getPortfolioId())
                .beforeImage(before != null ? serializeObject(before) : null)
                .afterImage(after != null ? serializeObject(after) : null)
                .message(String.format("Portfolio %s: %s", action, portfolio.getPortfolioId()))
                .build();

            auditLogRepository.save(auditLog);
            log.debug("Audit log created for portfolio operation: {}", action);

        } catch (Exception e) {
            log.error("Failed to create audit log", e);
            // Don't throw - audit logging shouldn't break main operation
        }
    }

    /**
     * Log transaction operation
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logTransactionOperation(TransactionHistory transaction, String userId, String status) {
        try {
            AuditLog auditLog = AuditLog.builder()
                .timestamp(LocalDateTime.now())
                .systemId("PORTMGMT")
                .userId(userId)
                .programName("PORTTRAN")
                .terminalId("WEB")
                .auditType("TRAN")
                .action("PROCESS")
                .status(status.equals("SUCCESS") ? "SUCC" : "FAIL")
                .keyInfo(transaction.getTransactionId())
                .afterImage(serializeObject(transaction))
                .message(String.format("Transaction %s: %s",
                    transaction.getTransactionType(), transaction.getTransactionId()))
                .build();

            auditLogRepository.save(auditLog);
            log.debug("Audit log created for transaction: {}", transaction.getTransactionId());

        } catch (Exception e) {
            log.error("Failed to create audit log", e);
        }
    }

    /**
     * Log user operation
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logUserOperation(String action, String userId, String details, String status) {
        try {
            AuditLog auditLog = AuditLog.builder()
                .timestamp(LocalDateTime.now())
                .systemId("PORTMGMT")
                .userId(userId)
                .programName("SECURITY")
                .terminalId("WEB")
                .auditType("USER")
                .action(action)
                .status(status.equals("SUCCESS") ? "SUCC" : "FAIL")
                .message(details)
                .build();

            auditLogRepository.save(auditLog);
            log.debug("Audit log created for user operation: {}", action);

        } catch (Exception e) {
            log.error("Failed to create audit log", e);
        }
    }

    /**
     * Log system operation
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logSystemOperation(String programName, String action, String details, String status) {
        try {
            AuditLog auditLog = AuditLog.builder()
                .timestamp(LocalDateTime.now())
                .systemId("PORTMGMT")
                .userId("SYSTEM")
                .programName(programName)
                .terminalId("BATCH")
                .auditType("SYST")
                .action(action)
                .status(status.equals("SUCCESS") ? "SUCC" : "FAIL")
                .message(details)
                .build();

            auditLogRepository.save(auditLog);
            log.debug("Audit log created for system operation: {}", action);

        } catch (Exception e) {
            log.error("Failed to create audit log", e);
        }
    }

    /**
     * Serialize object to JSON string
     */
    private String serializeObject(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            log.error("Failed to serialize object", e);
            return obj.toString();
        }
    }
}
