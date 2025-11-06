package com.investment.portfolio.repository;

import com.investment.portfolio.entity.PortfolioMaster;
import com.investment.portfolio.model.PortfolioStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Portfolio Master operations
 */
@Repository
public interface PortfolioMasterRepository extends JpaRepository<PortfolioMaster, String> {

    /**
     * Find portfolios by client ID
     */
    List<PortfolioMaster> findByClientId(String clientId);

    /**
     * Find portfolios by client ID and status
     */
    List<PortfolioMaster> findByClientIdAndStatus(String clientId, PortfolioStatus status);

    /**
     * Find active portfolios
     */
    List<PortfolioMaster> findByStatus(PortfolioStatus status);

    /**
     * Find portfolio by ID (with custom query for demonstration)
     */
    @Query("SELECT p FROM PortfolioMaster p WHERE p.portfolioId = :portfolioId")
    Optional<PortfolioMaster> findPortfolioById(@Param("portfolioId") String portfolioId);

    /**
     * Check if portfolio exists and is active
     */
    boolean existsByPortfolioIdAndStatus(String portfolioId, PortfolioStatus status);

    /**
     * Find portfolios by branch
     */
    List<PortfolioMaster> findByBranchId(String branchId);
}
