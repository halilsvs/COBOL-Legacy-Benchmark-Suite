package com.investment.portfolio.api;

import com.investment.portfolio.dto.TransactionDto;
import com.investment.portfolio.service.TransactionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * Transaction REST Controller - replaces INQHIST CICS program
 * Provides transaction inquiry and processing endpoints
 */
@RestController
@RequestMapping("/api/transactions")
@Slf4j
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    /**
     * Get transaction history for portfolio (INQHIST inquiry)
     */
    @GetMapping("/portfolio/{portfolioId}")
    public ResponseEntity<List<TransactionDto>> getTransactionHistory(@PathVariable String portfolioId) {
        log.info("GET request for transaction history of portfolio: {}", portfolioId);
        List<TransactionDto> transactions = transactionService.getTransactionHistory(portfolioId);
        return ResponseEntity.ok(transactions);
    }

    /**
     * Get transactions by date range
     */
    @GetMapping("/portfolio/{portfolioId}/range")
    public ResponseEntity<List<TransactionDto>> getTransactionsByDateRange(
            @PathVariable String portfolioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        log.info("GET request for transactions from {} to {} for portfolio: {}",
                startDate, endDate, portfolioId);
        List<TransactionDto> transactions = transactionService.getTransactionsByDateRange(
                portfolioId, startDate, endDate);
        return ResponseEntity.ok(transactions);
    }

    /**
     * Process new transaction
     */
    @PostMapping
    public ResponseEntity<TransactionDto> processTransaction(
            @RequestBody TransactionDto transactionDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "SYSTEM") String userId) {
        log.info("POST request to process transaction: {} for portfolio: {}",
                transactionDto.getTransactionType(), transactionDto.getPortfolioId());
        TransactionDto processed = transactionService.processTransaction(transactionDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(processed);
    }
}
