package com.trovefinance.controller;

import com.trovefinance.dto.ApiResponse;
import com.trovefinance.dto.TradeRequest;
import com.trovefinance.service.TradingSystem;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/trading")
public class TradingController {
    
    @Autowired
    private TradingSystem tradingSystem;
    
    @PostMapping("/buy")
    public ResponseEntity<ApiResponse<Map<String, Object>>> buyAsset(
            @Valid @RequestBody TradeRequest request) {
        try {
            if (request.getAssetName() == null || request.getPrice() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(ApiResponse.error("Asset name and price are required for buying"));
            }
            
            tradingSystem.buyAsset(
                    request.getUserId(),
                    request.getPortfolioId(),
                    request.getAssetId(),
                    request.getAssetName(),
                    request.getQuantity(),
                    request.getPrice()
            );
            
            Map<String, Object> userStats = tradingSystem.getUserStats(request.getUserId());
            return ResponseEntity.ok(ApiResponse.success("Asset purchased successfully", userStats));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PostMapping("/sell")
    public ResponseEntity<ApiResponse<Map<String, Object>>> sellAsset(
            @Valid @RequestBody TradeRequest request) {
        try {
            tradingSystem.sellAsset(
                    request.getUserId(),
                    request.getPortfolioId(),
                    request.getAssetId(),
                    request.getQuantity()
            );
            
            Map<String, Object> userStats = tradingSystem.getUserStats(request.getUserId());
            return ResponseEntity.ok(ApiResponse.success("Asset sold successfully", userStats));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}
