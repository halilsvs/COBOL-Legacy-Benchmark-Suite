package com.investment.portfolio.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Audit Log entity for tracking all operations
 */
@Entity
@Table(name = "AUDIT_LOG", indexes = {
    @Index(name = "IDX_AUDIT_TIMESTAMP", columnList = "timestamp"),
    @Index(name = "IDX_AUDIT_USER", columnList = "userId, timestamp")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "system_id", length = 8)
    private String systemId;

    @Column(name = "user_id", length = 8)
    private String userId;

    @Column(name = "program_name", length = 8)
    private String programName;

    @Column(name = "terminal_id", length = 8)
    private String terminalId;

    @Column(name = "audit_type", length = 4)
    private String auditType; // TRAN, USER, SYST

    @Column(name = "action", length = 10)
    private String action; // CREATE, UPDATE, DELETE, INQUIRE, LOGIN

    @Column(name = "status", length = 4)
    private String status; // SUCC, FAIL, WARN

    @Column(name = "key_info", length = 50)
    private String keyInfo;

    @Column(name = "before_image", length = 1000)
    private String beforeImage;

    @Column(name = "after_image", length = 1000)
    private String afterImage;

    @Column(name = "message", length = 200)
    private String message;

    @PrePersist
    protected void onCreate() {
        if (timestamp == null) {
            timestamp = LocalDateTime.now();
        }
    }
}
