package com.investment.portfolio.repository;

import com.investment.portfolio.entity.InvestmentPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository for Investment Position operations
 */
@Repository
public interface InvestmentPositionRepository extends JpaRepository<InvestmentPosition, InvestmentPosition.InvestmentPositionId> {

    /**
     * Find all positions for a portfolio
     */
    List<InvestmentPosition> findByPortfolioId(String portfolioId);

    /**
     * Find positions for a portfolio on a specific date
     */
    List<InvestmentPosition> findByPortfolioIdAndPositionDate(String portfolioId, LocalDate positionDate);

    /**
     * Find position for a specific investment
     */
    Optional<InvestmentPosition> findByPortfolioIdAndInvestmentIdAndPositionDate(
        String portfolioId, String investmentId, LocalDate positionDate);

    /**
     * Find latest position for an investment
     */
    @Query("SELECT p FROM InvestmentPosition p WHERE p.portfolioId = :portfolioId " +
           "AND p.investmentId = :investmentId ORDER BY p.positionDate DESC")
    List<InvestmentPosition> findLatestPosition(@Param("portfolioId") String portfolioId,
                                                 @Param("investmentId") String investmentId);

    /**
     * Find all positions as of a date
     */
    @Query("SELECT p FROM InvestmentPosition p WHERE p.positionDate = :date")
    List<InvestmentPosition> findAllPositionsAsOfDate(@Param("date") LocalDate date);

    /**
     * Delete positions older than a specific date
     */
    void deleteByPositionDateBefore(LocalDate date);
}
