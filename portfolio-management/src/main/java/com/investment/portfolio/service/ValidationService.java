package com.investment.portfolio.service;

import com.investment.portfolio.dto.PortfolioDto;
import com.investment.portfolio.dto.TransactionDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Validation Service - implements PORTVALD COBOL program functionality
 * Validates portfolio and transaction data
 */
@Service
@Slf4j
public class ValidationService {

    private static final Pattern PORTFOLIO_ID_PATTERN = Pattern.compile("^PORT\\d{4}$");
    private static final Pattern ACCOUNT_PATTERN = Pattern.compile("^\\d{10}$");
    private static final BigDecimal MIN_AMOUNT = new BigDecimal("0.01");
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("999999999.99");

    /**
     * Validate portfolio data
     */
    public void validatePortfolio(PortfolioDto portfolio) {
        List<String> errors = new ArrayList<>();

        // Validate portfolio ID format
        if (portfolio.getPortfolioId() == null ||
            !PORTFOLIO_ID_PATTERN.matcher(portfolio.getPortfolioId()).matches()) {
            errors.add("Invalid portfolio ID format. Expected: PORT#### (e.g., PORT0001)");
        }

        // Validate client ID
        if (portfolio.getClientId() == null || portfolio.getClientId().trim().isEmpty()) {
            errors.add("Client ID is required");
        }

        // Validate portfolio name
        if (portfolio.getPortfolioName() == null || portfolio.getPortfolioName().trim().isEmpty()) {
            errors.add("Portfolio name is required");
        } else if (portfolio.getPortfolioName().length() > 50) {
            errors.add("Portfolio name must not exceed 50 characters");
        }

        // Validate account type
        if (portfolio.getAccountType() == null || portfolio.getAccountType().trim().isEmpty()) {
            errors.add("Account type is required");
        } else {
            List<String> validTypes = List.of("STK", "BND", "MMF", "ETF", "MUT");
            if (!validTypes.contains(portfolio.getAccountType())) {
                errors.add("Invalid account type. Must be one of: " + String.join(", ", validTypes));
            }
        }

        // Validate currency code
        if (portfolio.getCurrencyCode() == null) {
            errors.add("Currency code is required");
        }

        // Validate branch ID
        if (portfolio.getBranchId() == null || portfolio.getBranchId().length() != 2) {
            errors.add("Branch ID must be 2 characters");
        }

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException("Portfolio validation failed: " + String.join("; ", errors));
        }

        log.debug("Portfolio validation passed for: {}", portfolio.getPortfolioId());
    }

    /**
     * Validate transaction data
     */
    public void validateTransaction(TransactionDto transaction) {
        List<String> errors = new ArrayList<>();

        // Validate portfolio ID
        if (transaction.getPortfolioId() == null || transaction.getPortfolioId().trim().isEmpty()) {
            errors.add("Portfolio ID is required");
        }

        // Validate investment ID
        if (transaction.getInvestmentId() == null || transaction.getInvestmentId().trim().isEmpty()) {
            errors.add("Investment ID is required");
        }

        // Validate transaction type
        if (transaction.getTransactionType() == null) {
            errors.add("Transaction type is required");
        }

        // Validate quantity
        if (transaction.getQuantity() == null || transaction.getQuantity().compareTo(BigDecimal.ZERO) <= 0) {
            errors.add("Quantity must be positive");
        }

        // Validate price
        if (transaction.getPrice() == null || transaction.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            errors.add("Price must be positive");
        }

        // Validate amount
        if (transaction.getAmount() == null) {
            errors.add("Amount is required");
        } else {
            if (transaction.getAmount().compareTo(MIN_AMOUNT) < 0) {
                errors.add("Amount must be at least " + MIN_AMOUNT);
            }
            if (transaction.getAmount().compareTo(MAX_AMOUNT) > 0) {
                errors.add("Amount must not exceed " + MAX_AMOUNT);
            }
        }

        // Validate currency code
        if (transaction.getCurrencyCode() == null) {
            errors.add("Currency code is required");
        }

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException("Transaction validation failed: " + String.join("; ", errors));
        }

        log.debug("Transaction validation passed");
    }

    /**
     * Validate portfolio ID format
     */
    public boolean isValidPortfolioId(String portfolioId) {
        return portfolioId != null && PORTFOLIO_ID_PATTERN.matcher(portfolioId).matches();
    }

    /**
     * Validate account number format
     */
    public boolean isValidAccountNumber(String accountNumber) {
        return accountNumber != null && ACCOUNT_PATTERN.matcher(accountNumber).matches();
    }

    /**
     * Validate amount range
     */
    public boolean isValidAmount(BigDecimal amount) {
        return amount != null &&
               amount.compareTo(MIN_AMOUNT) >= 0 &&
               amount.compareTo(MAX_AMOUNT) <= 0;
    }
}
