package com.investment.portfolio.entity;

import com.investment.portfolio.model.CurrencyCode;
import com.investment.portfolio.model.PortfolioStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Portfolio Master entity matching DB2 PORTFOLIO_MASTER table
 */
@Entity
@Table(name = "PORTFOLIO_MASTER", indexes = {
    @Index(name = "IDX_PORT_MASTER_CLIENT", columnList = "clientId, status")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioMaster {

    @Id
    @Column(name = "portfolio_id", length = 8, nullable = false)
    private String portfolioId;

    @Column(name = "account_type", length = 2)
    private String accountType;

    @Column(name = "branch_id", length = 2)
    private String branchId;

    @Column(name = "client_id", length = 10)
    private String clientId;

    @Column(name = "portfolio_name", length = 50)
    private String portfolioName;

    @Enumerated(EnumType.STRING)
    @Column(name = "currency_code", length = 3)
    private CurrencyCode currencyCode;

    @Column(name = "risk_level", length = 1)
    private String riskLevel;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 1)
    private PortfolioStatus status;

    @Column(name = "open_date")
    private LocalDate openDate;

    @Column(name = "close_date")
    private LocalDate closeDate;

    @Column(name = "total_value", precision = 18, scale = 2)
    private BigDecimal totalValue;

    @Column(name = "total_cost", precision = 18, scale = 2)
    private BigDecimal totalCost;

    @Column(name = "last_maint_date")
    private LocalDateTime lastMaintDate;

    @Column(name = "last_maint_user", length = 8)
    private String lastMaintUser;

    @PrePersist
    protected void onCreate() {
        lastMaintDate = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        lastMaintDate = LocalDateTime.now();
    }
}
