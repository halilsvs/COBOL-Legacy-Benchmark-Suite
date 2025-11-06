package com.investment.portfolio.service;

import com.investment.portfolio.dto.PortfolioDto;
import com.investment.portfolio.entity.PortfolioMaster;
import com.investment.portfolio.model.PortfolioStatus;
import com.investment.portfolio.repository.PortfolioMasterRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Portfolio Service - implements PORTMSTR COBOL program functionality
 * Handles CRUD operations on portfolios
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class PortfolioService {

    private final PortfolioMasterRepository portfolioRepository;
    private final AuditService auditService;
    private final ValidationService validationService;

    /**
     * Create a new portfolio (PORTADD functionality)
     */
    @Transactional
    public PortfolioDto createPortfolio(PortfolioDto portfolioDto, String userId) {
        log.info("Creating portfolio: {}", portfolioDto.getPortfolioId());

        // Validate portfolio data
        validationService.validatePortfolio(portfolioDto);

        // Check for duplicates
        if (portfolioRepository.existsById(portfolioDto.getPortfolioId())) {
            throw new IllegalArgumentException("Portfolio already exists: " + portfolioDto.getPortfolioId());
        }

        PortfolioMaster portfolio = PortfolioMaster.builder()
            .portfolioId(portfolioDto.getPortfolioId())
            .accountType(portfolioDto.getAccountType())
            .branchId(portfolioDto.getBranchId())
            .clientId(portfolioDto.getClientId())
            .portfolioName(portfolioDto.getPortfolioName())
            .currencyCode(portfolioDto.getCurrencyCode())
            .riskLevel(portfolioDto.getRiskLevel())
            .status(PortfolioStatus.ACTIVE)
            .openDate(LocalDate.now())
            .totalValue(BigDecimal.ZERO)
            .totalCost(BigDecimal.ZERO)
            .lastMaintDate(LocalDateTime.now())
            .lastMaintUser(userId)
            .build();

        portfolio = portfolioRepository.save(portfolio);

        // Audit log
        auditService.logPortfolioOperation("CREATE", portfolio, null, portfolio, userId, "SUCCESS");

        return convertToDto(portfolio);
    }

    /**
     * Read portfolio by ID (PORTREAD functionality)
     */
    @Transactional(readOnly = true)
    public Optional<PortfolioDto> getPortfolio(String portfolioId) {
        log.info("Reading portfolio: {}", portfolioId);
        return portfolioRepository.findById(portfolioId)
            .map(this::convertToDto);
    }

    /**
     * Update portfolio (PORTUPDT functionality)
     */
    @Transactional
    public PortfolioDto updatePortfolio(String portfolioId, PortfolioDto portfolioDto, String userId) {
        log.info("Updating portfolio: {}", portfolioId);

        PortfolioMaster existing = portfolioRepository.findById(portfolioId)
            .orElseThrow(() -> new IllegalArgumentException("Portfolio not found: " + portfolioId));

        PortfolioMaster before = clonePortfolio(existing);

        // Update fields
        existing.setAccountType(portfolioDto.getAccountType());
        existing.setBranchId(portfolioDto.getBranchId());
        existing.setPortfolioName(portfolioDto.getPortfolioName());
        existing.setRiskLevel(portfolioDto.getRiskLevel());
        existing.setStatus(portfolioDto.getStatus());
        existing.setLastMaintUser(userId);

        existing = portfolioRepository.save(existing);

        // Audit log
        auditService.logPortfolioOperation("UPDATE", existing, before, existing, userId, "SUCCESS");

        return convertToDto(existing);
    }

    /**
     * Delete portfolio (PORTDEL functionality)
     */
    @Transactional
    public void deletePortfolio(String portfolioId, String userId) {
        log.info("Deleting portfolio: {}", portfolioId);

        PortfolioMaster portfolio = portfolioRepository.findById(portfolioId)
            .orElseThrow(() -> new IllegalArgumentException("Portfolio not found: " + portfolioId));

        // Soft delete - mark as closed
        portfolio.setStatus(PortfolioStatus.CLOSED);
        portfolio.setCloseDate(LocalDate.now());
        portfolio.setLastMaintUser(userId);

        portfolioRepository.save(portfolio);

        // Audit log
        auditService.logPortfolioOperation("DELETE", portfolio, portfolio, null, userId, "SUCCESS");
    }

    /**
     * Find portfolios by client
     */
    @Transactional(readOnly = true)
    public List<PortfolioDto> getPortfoliosByClient(String clientId) {
        return portfolioRepository.findByClientId(clientId).stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }

    /**
     * Find active portfolios
     */
    @Transactional(readOnly = true)
    public List<PortfolioDto> getActivePortfolios() {
        return portfolioRepository.findByStatus(PortfolioStatus.ACTIVE).stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }

    /**
     * Convert entity to DTO
     */
    private PortfolioDto convertToDto(PortfolioMaster portfolio) {
        return PortfolioDto.builder()
            .portfolioId(portfolio.getPortfolioId())
            .accountType(portfolio.getAccountType())
            .branchId(portfolio.getBranchId())
            .clientId(portfolio.getClientId())
            .portfolioName(portfolio.getPortfolioName())
            .currencyCode(portfolio.getCurrencyCode())
            .riskLevel(portfolio.getRiskLevel())
            .status(portfolio.getStatus())
            .openDate(portfolio.getOpenDate())
            .closeDate(portfolio.getCloseDate())
            .totalValue(portfolio.getTotalValue())
            .totalCost(portfolio.getTotalCost())
            .lastMaintDate(portfolio.getLastMaintDate())
            .lastMaintUser(portfolio.getLastMaintUser())
            .build();
    }

    /**
     * Clone portfolio for audit trail
     */
    private PortfolioMaster clonePortfolio(PortfolioMaster portfolio) {
        return PortfolioMaster.builder()
            .portfolioId(portfolio.getPortfolioId())
            .accountType(portfolio.getAccountType())
            .branchId(portfolio.getBranchId())
            .clientId(portfolio.getClientId())
            .portfolioName(portfolio.getPortfolioName())
            .currencyCode(portfolio.getCurrencyCode())
            .riskLevel(portfolio.getRiskLevel())
            .status(portfolio.getStatus())
            .openDate(portfolio.getOpenDate())
            .closeDate(portfolio.getCloseDate())
            .totalValue(portfolio.getTotalValue())
            .totalCost(portfolio.getTotalCost())
            .lastMaintDate(portfolio.getLastMaintDate())
            .lastMaintUser(portfolio.getLastMaintUser())
            .build();
    }
}
