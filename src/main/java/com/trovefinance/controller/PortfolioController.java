package com.trovefinance.controller;


import com.trovefinance.dto.AddAssetRequest;
import com.trovefinance.dto.ApiResponse;
import com.trovefinance.dto.CreatePortfolioRequest;
import com.trovefinance.model.Asset;
import com.trovefinance.model.Portfolio;
import com.trovefinance.service.TradingSystem;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/portfolios")
public class PortfolioController {
    
    @Autowired
    private TradingSystem tradingSystem;
    
    @PostMapping
    public ResponseEntity<ApiResponse<Portfolio>> createPortfolio(
            @Valid @RequestBody CreatePortfolioRequest request) {
        try {
            Portfolio portfolio = tradingSystem.createPortfolio(
                    request.getPortfolioId(),
                    request.getUserId(),
                    request.getInitialBalance()
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Portfolio created successfully", portfolio));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/{portfolioId}")
    public ResponseEntity<ApiResponse<Portfolio>> getPortfolio(@PathVariable String portfolioId) {
        try {
            Portfolio portfolio = tradingSystem.getPortfolio(portfolioId);
            return ResponseEntity.ok(ApiResponse.success(portfolio));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PostMapping("/{portfolioId}/assets")
    public ResponseEntity<ApiResponse<String>> addAsset(
            @PathVariable String portfolioId,
            @Valid @RequestBody AddAssetRequest request) {
        try {
            Asset asset = new Asset(
                    request.getAssetId(),
                    request.getName(),
                    request.getQuantity(),
                    request.getPrice()
            );
            tradingSystem.addAssetToPortfolio(portfolioId, asset);
            return ResponseEntity.ok(ApiResponse.success("Asset added successfully", null));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @DeleteMapping("/{portfolioId}/assets/{assetId}")
    public ResponseEntity<ApiResponse<String>> removeAsset(
            @PathVariable String portfolioId,
            @PathVariable String assetId) {
        try {
            tradingSystem.removeAssetFromPortfolio(portfolioId, assetId);
            return ResponseEntity.ok(ApiResponse.success("Asset removed successfully", null));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/{portfolioId}/insights")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getPortfolioInsights(
            @PathVariable String portfolioId) {
        try {
            Map<String, Object> insights = tradingSystem.getPortfolioInsights(portfolioId);
            return ResponseEntity.ok(ApiResponse.success(insights));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}