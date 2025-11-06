package com.investment.portfolio.dto;

import com.investment.portfolio.model.CurrencyCode;
import com.investment.portfolio.model.PortfolioStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Portfolio DTO matching COBOL PORTFLIO copybook
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioDto {
    private String portfolioId;
    private String accountType;
    private String branchId;
    private String clientId;
    private String portfolioName;
    private CurrencyCode currencyCode;
    private String riskLevel;
    private PortfolioStatus status;
    private LocalDate openDate;
    private LocalDate closeDate;
    private BigDecimal totalValue;
    private BigDecimal totalCost;
    private LocalDateTime lastMaintDate;
    private String lastMaintUser;
}
