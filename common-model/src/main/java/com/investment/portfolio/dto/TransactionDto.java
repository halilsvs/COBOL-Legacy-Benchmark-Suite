package com.investment.portfolio.dto;

import com.investment.portfolio.model.CurrencyCode;
import com.investment.portfolio.model.TransactionStatus;
import com.investment.portfolio.model.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Transaction DTO matching COBOL TRNREC copybook
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDto {
    private String transactionId;
    private String portfolioId;
    private LocalDate transactionDate;
    private LocalTime transactionTime;
    private String investmentId;
    private TransactionType transactionType;
    private BigDecimal quantity;
    private BigDecimal price;
    private BigDecimal amount;
    private CurrencyCode currencyCode;
    private TransactionStatus status;
    private LocalDateTime processDate;
    private String processUser;
}
