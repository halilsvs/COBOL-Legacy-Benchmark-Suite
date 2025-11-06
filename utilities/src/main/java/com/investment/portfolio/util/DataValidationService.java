package com.investment.portfolio.util;

import com.investment.portfolio.entity.PortfolioMaster;
import com.investment.portfolio.repository.PortfolioMasterRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Data Validation Service - implements UTLVAL00 COBOL program
 * Validates data integrity across files/tables
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DataValidationService {

    private final PortfolioMasterRepository portfolioRepository;

    /**
     * Validate all portfolios
     */
    public String validateAllPortfolios() {
        log.info("Validating all portfolios");

        List<PortfolioMaster> portfolios = portfolioRepository.findAll();
        int validCount = 0;
        int invalidCount = 0;

        StringBuilder report = new StringBuilder();
        report.append("Portfolio Validation Report\n");
        report.append("===========================\n\n");

        for (PortfolioMaster portfolio : portfolios) {
            boolean isValid = validatePortfolio(portfolio);
            if (isValid) {
                validCount++;
            } else {
                invalidCount++;
                report.append("Invalid: ").append(portfolio.getPortfolioId()).append("\n");
            }
        }

        report.append("\nSummary:\n");
        report.append("Valid Portfolios:   ").append(validCount).append("\n");
        report.append("Invalid Portfolios: ").append(invalidCount).append("\n");

        return report.toString();
    }

    private boolean validatePortfolio(PortfolioMaster portfolio) {
        return portfolio.getPortfolioId() != null &&
               portfolio.getClientId() != null &&
               portfolio.getPortfolioName() != null &&
               portfolio.getCurrencyCode() != null;
    }
}
