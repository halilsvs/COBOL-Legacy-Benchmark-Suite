package com.investment.portfolio.entity;

import com.investment.portfolio.model.CurrencyCode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Investment Position entity matching DB2 INVESTMENT_POSITIONS table
 */
@Entity
@Table(name = "INVESTMENT_POSITIONS", indexes = {
    @Index(name = "IDX_POSITIONS_DATE", columnList = "positionDate, portfolioId")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@IdClass(InvestmentPosition.InvestmentPositionId.class)
public class InvestmentPosition {

    @Id
    @Column(name = "portfolio_id", length = 8, nullable = false)
    private String portfolioId;

    @Id
    @Column(name = "investment_id", length = 10, nullable = false)
    private String investmentId;

    @Id
    @Column(name = "position_date", nullable = false)
    private LocalDate positionDate;

    @Column(name = "quantity", precision = 18, scale = 4)
    private BigDecimal quantity;

    @Column(name = "cost_basis", precision = 18, scale = 2)
    private BigDecimal costBasis;

    @Column(name = "market_value", precision = 18, scale = 2)
    private BigDecimal marketValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "currency_code", length = 3)
    private CurrencyCode currencyCode;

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

    /**
     * Composite key class for InvestmentPosition
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class InvestmentPositionId implements Serializable {
        private String portfolioId;
        private String investmentId;
        private LocalDate positionDate;
    }
}
