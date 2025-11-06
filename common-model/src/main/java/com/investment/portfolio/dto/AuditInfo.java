package com.investment.portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Audit information DTO matching COBOL AUDITLOG copybook
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditInfo {
    private LocalDateTime timestamp;
    private String systemId;
    private String userId;
    private String programName;
    private String terminalId;
    private String auditType;    // TRAN, USER, SYST
    private String action;        // CREATE, UPDATE, DELETE, INQUIRE, LOGIN
    private String status;        // SUCC, FAIL, WARN
    private String keyInfo;
    private String beforeImage;
    private String afterImage;
    private String message;
}
