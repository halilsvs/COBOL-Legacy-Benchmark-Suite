package com.investment.portfolio.repository;

import com.investment.portfolio.entity.TransactionHistory;
import com.investment.portfolio.model.TransactionStatus;
import com.investment.portfolio.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository for Transaction History operations
 */
@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, String> {

    /**
     * Find all transactions for a portfolio
     */
    List<TransactionHistory> findByPortfolioId(String portfolioId);

    /**
     * Find transactions by portfolio and date range
     */
    List<TransactionHistory> findByPortfolioIdAndTransactionDateBetween(
        String portfolioId, LocalDate startDate, LocalDate endDate);

    /**
     * Find transactions by status
     */
    List<TransactionHistory> findByStatus(TransactionStatus status);

    /**
     * Find transactions by type
     */
    List<TransactionHistory> findByTransactionType(TransactionType type);

    /**
     * Find transactions by portfolio and type
     */
    List<TransactionHistory> findByPortfolioIdAndTransactionType(
        String portfolioId, TransactionType type);

    /**
     * Find pending transactions
     */
    @Query("SELECT t FROM TransactionHistory t WHERE t.status = 'PENDING' " +
           "ORDER BY t.transactionDate, t.transactionTime")
    List<TransactionHistory> findPendingTransactions();

    /**
     * Count transactions by portfolio
     */
    long countByPortfolioId(String portfolioId);

    /**
     * Find transactions for a specific investment
     */
    List<TransactionHistory> findByPortfolioIdAndInvestmentId(
        String portfolioId, String investmentId);

    /**
     * Find transactions by date
     */
    List<TransactionHistory> findByTransactionDate(LocalDate date);
}
