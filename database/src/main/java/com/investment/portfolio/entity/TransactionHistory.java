package com.investment.portfolio.entity;

import com.investment.portfolio.model.CurrencyCode;
import com.investment.portfolio.model.TransactionStatus;
import com.investment.portfolio.model.TransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Transaction History entity matching DB2 TRANSACTION_HISTORY table
 */
@Entity
@Table(name = "TRANSACTION_HISTORY", indexes = {
    @Index(name = "IDX_TRANS_HIST_PORT", columnList = "portfolioId, transactionDate"),
    @Index(name = "IDX_TRANS_HIST_DATE", columnList = "transactionDate, portfolioId")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionHistory {

    @Id
    @Column(name = "transaction_id", length = 20, nullable = false)
    private String transactionId;

    @Column(name = "portfolio_id", length = 8)
    private String portfolioId;

    @Column(name = "transaction_date")
    private LocalDate transactionDate;

    @Column(name = "transaction_time")
    private LocalTime transactionTime;

    @Column(name = "investment_id", length = 10)
    private String investmentId;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", length = 2)
    private TransactionType transactionType;

    @Column(name = "quantity", precision = 18, scale = 4)
    private BigDecimal quantity;

    @Column(name = "price", precision = 18, scale = 4)
    private BigDecimal price;

    @Column(name = "amount", precision = 18, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "currency_code", length = 3)
    private CurrencyCode currencyCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 1)
    private TransactionStatus status;

    @Column(name = "process_date")
    private LocalDateTime processDate;

    @Column(name = "process_user", length = 8)
    private String processUser;

    @PrePersist
    protected void onCreate() {
        if (transactionId == null) {
            transactionId = generateTransactionId();
        }
        if (processDate == null) {
            processDate = LocalDateTime.now();
        }
    }

    private String generateTransactionId() {
        LocalDateTime now = LocalDateTime.now();
        String timestamp = String.format("%04d%02d%02d%02d%02d%02d",
            now.getYear(), now.getMonthValue(), now.getDayOfMonth(),
            now.getHour(), now.getMinute(), now.getSecond());
        String sequence = String.format("%06d", (int)(Math.random() * 1000000));
        return timestamp + sequence;
    }
}
