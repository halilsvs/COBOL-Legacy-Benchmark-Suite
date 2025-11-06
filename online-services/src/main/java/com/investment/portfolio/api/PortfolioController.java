package com.investment.portfolio.api;

import com.investment.portfolio.dto.PortfolioDto;
import com.investment.portfolio.service.PortfolioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Portfolio REST Controller - replaces INQPORT CICS program
 * Provides portfolio inquiry and management endpoints
 */
@RestController
@RequestMapping("/api/portfolios")
@Slf4j
@RequiredArgsConstructor
public class PortfolioController {

    private final PortfolioService portfolioService;

    /**
     * Get portfolio by ID (INQPORT inquiry)
     */
    @GetMapping("/{portfolioId}")
    public ResponseEntity<PortfolioDto> getPortfolio(@PathVariable String portfolioId) {
        log.info("GET request for portfolio: {}", portfolioId);
        return portfolioService.getPortfolio(portfolioId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get portfolios by client
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<PortfolioDto>> getPortfoliosByClient(@PathVariable String clientId) {
        log.info("GET request for portfolios by client: {}", clientId);
        List<PortfolioDto> portfolios = portfolioService.getPortfoliosByClient(clientId);
        return ResponseEntity.ok(portfolios);
    }

    /**
     * Get all active portfolios
     */
    @GetMapping("/active")
    public ResponseEntity<List<PortfolioDto>> getActivePortfolios() {
        log.info("GET request for active portfolios");
        List<PortfolioDto> portfolios = portfolioService.getActivePortfolios();
        return ResponseEntity.ok(portfolios);
    }

    /**
     * Create new portfolio
     */
    @PostMapping
    public ResponseEntity<PortfolioDto> createPortfolio(
            @RequestBody PortfolioDto portfolioDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "SYSTEM") String userId) {
        log.info("POST request to create portfolio: {}", portfolioDto.getPortfolioId());
        PortfolioDto created = portfolioService.createPortfolio(portfolioDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update portfolio
     */
    @PutMapping("/{portfolioId}")
    public ResponseEntity<PortfolioDto> updatePortfolio(
            @PathVariable String portfolioId,
            @RequestBody PortfolioDto portfolioDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "SYSTEM") String userId) {
        log.info("PUT request to update portfolio: {}", portfolioId);
        PortfolioDto updated = portfolioService.updatePortfolio(portfolioId, portfolioDto, userId);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete (close) portfolio
     */
    @DeleteMapping("/{portfolioId}")
    public ResponseEntity<Void> deletePortfolio(
            @PathVariable String portfolioId,
            @RequestHeader(value = "X-User-Id", defaultValue = "SYSTEM") String userId) {
        log.info("DELETE request for portfolio: {}", portfolioId);
        portfolioService.deletePortfolio(portfolioId, userId);
        return ResponseEntity.noContent().build();
    }
}
