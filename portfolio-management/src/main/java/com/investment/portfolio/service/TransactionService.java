package com.investment.portfolio.service;

import com.investment.portfolio.dto.TransactionDto;
import com.investment.portfolio.entity.InvestmentPosition;
import com.investment.portfolio.entity.PortfolioMaster;
import com.investment.portfolio.entity.TransactionHistory;
import com.investment.portfolio.model.PortfolioStatus;
import com.investment.portfolio.model.TransactionStatus;
import com.investment.portfolio.model.TransactionType;
import com.investment.portfolio.repository.InvestmentPositionRepository;
import com.investment.portfolio.repository.PortfolioMasterRepository;
import com.investment.portfolio.repository.TransactionHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Transaction Service - implements PORTTRAN COBOL program functionality
 * Processes BUY, SELL, TRANSFER, and FEE transactions
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionHistoryRepository transactionRepository;
    private final PortfolioMasterRepository portfolioRepository;
    private final InvestmentPositionRepository positionRepository;
    private final AuditService auditService;
    private final ErrorService errorService;

    /**
     * Process a transaction (PORTTRAN functionality)
     */
    @Transactional
    public TransactionDto processTransaction(TransactionDto transactionDto, String userId) {
        log.info("Processing transaction: {} for portfolio: {}",
            transactionDto.getTransactionType(), transactionDto.getPortfolioId());

        try {
            // Validate portfolio exists and is active
            PortfolioMaster portfolio = portfolioRepository.findById(transactionDto.getPortfolioId())
                .orElseThrow(() -> new IllegalArgumentException("Portfolio not found"));

            if (portfolio.getStatus() != PortfolioStatus.ACTIVE) {
                throw new IllegalStateException("Portfolio is not active");
            }

            // Create transaction record
            TransactionHistory transaction = TransactionHistory.builder()
                .portfolioId(transactionDto.getPortfolioId())
                .transactionDate(LocalDate.now())
                .transactionTime(LocalTime.now())
                .investmentId(transactionDto.getInvestmentId())
                .transactionType(transactionDto.getTransactionType())
                .quantity(transactionDto.getQuantity())
                .price(transactionDto.getPrice())
                .amount(transactionDto.getAmount())
                .currencyCode(transactionDto.getCurrencyCode())
                .status(TransactionStatus.PENDING)
                .processUser(userId)
                .build();

            // Process based on transaction type
            switch (transactionDto.getTransactionType()) {
                case BUY:
                    processBuy(transaction, portfolio);
                    break;
                case SELL:
                    processSell(transaction, portfolio);
                    break;
                case TRANSFER:
                    processTransfer(transaction, portfolio);
                    break;
                case FEE:
                    processFee(transaction, portfolio);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown transaction type");
            }

            transaction.setStatus(TransactionStatus.DONE);
            transaction.setProcessDate(LocalDateTime.now());
            transaction = transactionRepository.save(transaction);

            // Update portfolio totals
            updatePortfolioTotals(portfolio);
            portfolioRepository.save(portfolio);

            // Audit log
            auditService.logTransactionOperation(transaction, userId, "SUCCESS");

            return convertToDto(transaction);

        } catch (Exception e) {
            log.error("Transaction processing failed", e);
            errorService.logError("TRNPROC", "Transaction processing failed", e, userId);
            throw e;
        }
    }

    /**
     * Process BUY transaction
     */
    private void processBuy(TransactionHistory transaction, PortfolioMaster portfolio) {
        log.info("Processing BUY for investment: {}", transaction.getInvestmentId());

        // Find or create position
        InvestmentPosition position = positionRepository
            .findByPortfolioIdAndInvestmentIdAndPositionDate(
                transaction.getPortfolioId(),
                transaction.getInvestmentId(),
                transaction.getTransactionDate())
            .orElse(InvestmentPosition.builder()
                .portfolioId(transaction.getPortfolioId())
                .investmentId(transaction.getInvestmentId())
                .positionDate(transaction.getTransactionDate())
                .quantity(BigDecimal.ZERO)
                .costBasis(BigDecimal.ZERO)
                .marketValue(BigDecimal.ZERO)
                .currencyCode(transaction.getCurrencyCode())
                .build());

        // Update position
        position.setQuantity(position.getQuantity().add(transaction.getQuantity()));
        position.setCostBasis(position.getCostBasis().add(transaction.getAmount()));
        position.setMarketValue(position.getMarketValue().add(transaction.getAmount()));
        position.setLastMaintUser(transaction.getProcessUser());

        positionRepository.save(position);

        // Update portfolio
        portfolio.setTotalCost(portfolio.getTotalCost().add(transaction.getAmount()));
        portfolio.setTotalValue(portfolio.getTotalValue().add(transaction.getAmount()));
    }

    /**
     * Process SELL transaction
     */
    private void processSell(TransactionHistory transaction, PortfolioMaster portfolio) {
        log.info("Processing SELL for investment: {}", transaction.getInvestmentId());

        // Find position
        InvestmentPosition position = positionRepository
            .findByPortfolioIdAndInvestmentIdAndPositionDate(
                transaction.getPortfolioId(),
                transaction.getInvestmentId(),
                transaction.getTransactionDate())
            .orElseThrow(() -> new IllegalStateException("Position not found for SELL"));

        // Validate sufficient quantity
        if (position.getQuantity().compareTo(transaction.getQuantity()) < 0) {
            throw new IllegalStateException("Insufficient quantity for SELL");
        }

        // Calculate proportional cost reduction
        BigDecimal costReduction = position.getCostBasis()
            .multiply(transaction.getQuantity())
            .divide(position.getQuantity(), BigDecimal.ROUND_HALF_UP);

        // Update position
        position.setQuantity(position.getQuantity().subtract(transaction.getQuantity()));
        position.setCostBasis(position.getCostBasis().subtract(costReduction));
        position.setMarketValue(position.getMarketValue().subtract(transaction.getAmount()));
        position.setLastMaintUser(transaction.getProcessUser());

        positionRepository.save(position);

        // Update portfolio
        portfolio.setTotalCost(portfolio.getTotalCost().subtract(costReduction));
        portfolio.setTotalValue(portfolio.getTotalValue().subtract(transaction.getAmount()));
    }

    /**
     * Process TRANSFER transaction
     */
    private void processTransfer(TransactionHistory transaction, PortfolioMaster portfolio) {
        log.info("Processing TRANSFER for investment: {}", transaction.getInvestmentId());
        // Transfer logic would involve two portfolios
        // Simplified implementation
        portfolio.setLastMaintDate(LocalDateTime.now());
    }

    /**
     * Process FEE transaction
     */
    private void processFee(TransactionHistory transaction, PortfolioMaster portfolio) {
        log.info("Processing FEE for portfolio: {}", transaction.getPortfolioId());

        // Deduct fee from portfolio
        portfolio.setTotalValue(portfolio.getTotalValue().subtract(transaction.getAmount()));
    }

    /**
     * Update portfolio totals from positions
     */
    private void updatePortfolioTotals(PortfolioMaster portfolio) {
        List<InvestmentPosition> positions = positionRepository.findByPortfolioId(portfolio.getPortfolioId());

        BigDecimal totalCost = positions.stream()
            .map(InvestmentPosition::getCostBasis)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalValue = positions.stream()
            .map(InvestmentPosition::getMarketValue)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        portfolio.setTotalCost(totalCost);
        portfolio.setTotalValue(totalValue);
        portfolio.setLastMaintDate(LocalDateTime.now());
    }

    /**
     * Get transaction history for a portfolio
     */
    @Transactional(readOnly = true)
    public List<TransactionDto> getTransactionHistory(String portfolioId) {
        return transactionRepository.findByPortfolioId(portfolioId).stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }

    /**
     * Get transactions by date range
     */
    @Transactional(readOnly = true)
    public List<TransactionDto> getTransactionsByDateRange(String portfolioId, LocalDate startDate, LocalDate endDate) {
        return transactionRepository.findByPortfolioIdAndTransactionDateBetween(portfolioId, startDate, endDate)
            .stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }

    /**
     * Convert entity to DTO
     */
    private TransactionDto convertToDto(TransactionHistory transaction) {
        return TransactionDto.builder()
            .transactionId(transaction.getTransactionId())
            .portfolioId(transaction.getPortfolioId())
            .transactionDate(transaction.getTransactionDate())
            .transactionTime(transaction.getTransactionTime())
            .investmentId(transaction.getInvestmentId())
            .transactionType(transaction.getTransactionType())
            .quantity(transaction.getQuantity())
            .price(transaction.getPrice())
            .amount(transaction.getAmount())
            .currencyCode(transaction.getCurrencyCode())
            .status(transaction.getStatus())
            .processDate(transaction.getProcessDate())
            .processUser(transaction.getProcessUser())
            .build();
    }
}
