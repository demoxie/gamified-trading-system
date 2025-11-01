package com.trovefinance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TradeRequest {
    @NotBlank(message = "User ID is required")
    private String userId;
    
    @NotBlank(message = "Portfolio ID is required")
    private String portfolioId;
    
    @NotBlank(message = "Asset ID is required")
    private String assetId;
    
    private String assetName;
    
    @NotNull(message = "Quantity is required")
    @Positive(message = "Quantity must be positive")
    private Integer quantity;
    
    private BigDecimal price;
}
