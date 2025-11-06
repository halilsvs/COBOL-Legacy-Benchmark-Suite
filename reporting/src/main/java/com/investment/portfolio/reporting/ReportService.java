package com.investment.portfolio.reporting;

import com.investment.portfolio.entity.InvestmentPosition;
import com.investment.portfolio.entity.PortfolioMaster;
import com.investment.portfolio.entity.TransactionHistory;
import com.investment.portfolio.repository.InvestmentPositionRepository;
import com.investment.portfolio.repository.PortfolioMasterRepository;
import com.investment.portfolio.repository.TransactionHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Report Service - implements RPTPOS00, RPTAUD00, RPTSTA00 COBOL programs
 * Generates position, audit, and statistics reports
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ReportService {

    private final PortfolioMasterRepository portfolioRepository;
    private final InvestmentPositionRepository positionRepository;
    private final TransactionHistoryRepository transactionRepository;

    /**
     * Generate Position Report (RPTPOS00)
     */
    public String generatePositionReport(LocalDate asOfDate) {
        log.info("Generating position report for date: {}", asOfDate);

        List<PortfolioMaster> portfolios = portfolioRepository.findAll();
        List<InvestmentPosition> positions = positionRepository.findAllPositionsAsOfDate(asOfDate);

        StringBuilder report = new StringBuilder();
        report.append("=".repeat(80)).append("\n");
        report.append("POSITION REPORT - AS OF ").append(asOfDate).append("\n");
        report.append("=".repeat(80)).append("\n\n");

        for (PortfolioMaster portfolio : portfolios) {
            report.append(String.format("Portfolio: %s - %s\n",
                portfolio.getPortfolioId(), portfolio.getPortfolioName()));
            report.append(String.format("Total Value: %s %s\n",
                portfolio.getCurrencyCode(), portfolio.getTotalValue()));
            report.append(String.format("Total Cost:  %s %s\n",
                portfolio.getCurrencyCode(), portfolio.getTotalCost()));
            report.append("-".repeat(80)).append("\n");
        }

        report.append("\n").append("=".repeat(80)).append("\n");
        report.append("END OF POSITION REPORT\n");
        report.append("=".repeat(80)).append("\n");

        return report.toString();
    }

    /**
     * Generate Audit Report (RPTAUD00)
     */
    public String generateAuditReport(LocalDate startDate, LocalDate endDate) {
        log.info("Generating audit report from {} to {}", startDate, endDate);

        List<TransactionHistory> transactions = transactionRepository
            .findByTransactionDateBetween(startDate, endDate);

        StringBuilder report = new StringBuilder();
        report.append("=".repeat(80)).append("\n");
        report.append("AUDIT REPORT\n");
        report.append(String.format("Period: %s to %s\n", startDate, endDate));
        report.append("=".repeat(80)).append("\n\n");

        report.append(String.format("Total Transactions: %d\n", transactions.size()));
        report.append("\n").append("=".repeat(80)).append("\n");
        report.append("END OF AUDIT REPORT\n");
        report.append("=".repeat(80)).append("\n");

        return report.toString();
    }

    /**
     * Generate Statistics Report (RPTSTA00)
     */
    public String generateStatisticsReport() {
        log.info("Generating statistics report");

        long portfolioCount = portfolioRepository.count();
        long positionCount = positionRepository.count();
        long transactionCount = transactionRepository.count();

        StringBuilder report = new StringBuilder();
        report.append("=".repeat(80)).append("\n");
        report.append("STATISTICS REPORT\n");
        report.append("=".repeat(80)).append("\n\n");

        report.append(String.format("Total Portfolios:  %d\n", portfolioCount));
        report.append(String.format("Total Positions:   %d\n", positionCount));
        report.append(String.format("Total Transactions: %d\n", transactionCount));

        report.append("\n").append("=".repeat(80)).append("\n");
        report.append("END OF STATISTICS REPORT\n");
        report.append("=".repeat(80)).append("\n");

        return report.toString();
    }
}
