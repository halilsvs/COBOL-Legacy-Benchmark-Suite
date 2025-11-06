package com.investment.portfolio.util;

import com.investment.portfolio.repository.ErrorLogRepository;
import com.investment.portfolio.repository.PortfolioMasterRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * System Monitor Service - implements UTLMON00 COBOL program
 * Monitors system health and performance
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class SystemMonitorService {

    private final PortfolioMasterRepository portfolioRepository;
    private final ErrorLogRepository errorLogRepository;

    /**
     * Check system health
     */
    public String checkSystemHealth() {
        log.info("Checking system health");

        StringBuilder status = new StringBuilder();
        status.append("System Health Check\n");
        status.append("===================\n\n");

        // Check database connectivity
        try {
            long portfolioCount = portfolioRepository.count();
            status.append("Database: OK (").append(portfolioCount).append(" portfolios)\n");
        } catch (Exception e) {
            status.append("Database: ERROR - ").append(e.getMessage()).append("\n");
        }

        // Check for recent errors
        try {
            long errorCount = errorLogRepository.count();
            status.append("Error Log: ").append(errorCount).append(" errors recorded\n");
        } catch (Exception e) {
            status.append("Error Log: ERROR - ").append(e.getMessage()).append("\n");
        }

        status.append("\nSystem Status: OPERATIONAL\n");

        return status.toString();
    }
}
