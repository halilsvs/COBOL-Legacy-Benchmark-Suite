package com.investment.portfolio.dto;

import com.investment.portfolio.model.CurrencyCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Position DTO matching COBOL POSREC copybook
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PositionDto {
    private String portfolioId;
    private String investmentId;
    private LocalDate positionDate;
    private BigDecimal quantity;
    private BigDecimal costBasis;
    private BigDecimal marketValue;
    private CurrencyCode currencyCode;
    private LocalDateTime lastMaintDate;
    private String lastMaintUser;
}
