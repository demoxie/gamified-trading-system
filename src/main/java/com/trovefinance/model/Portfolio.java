package com.trovefinance.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Portfolio {
    private String portfolioId;
    private String userId;
    @Builder.Default
    private Map<String, Asset> assets = new HashMap<>();
    private BigDecimal cashBalance;

    public void addAsset(Asset asset) {
        if (assets.containsKey(asset.getAssetId())) {
            Asset existing = assets.get(asset.getAssetId());
            existing.addQuantity(asset.getQuantity());
        } else {
            assets.put(asset.getAssetId(), asset);
        }
    }

    public void removeAsset(String assetId) {
        assets.remove(assetId);
    }

    public Asset getAsset(String assetId) {
        return assets.get(assetId);
    }

    public boolean hasAsset(String assetId) {
        return assets.containsKey(assetId);
    }

    public BigDecimal calculateTotalValue() {
        BigDecimal totalValue = cashBalance;
        for (Asset asset : assets.values()) {
            totalValue = totalValue.add(asset.calculateValue());
        }
        return totalValue;
    }

    public void addCash(BigDecimal amount) {
        this.cashBalance = this.cashBalance.add(amount);
    }

    public void deductCash(BigDecimal amount) {
        if (cashBalance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient cash balance");
        }
        this.cashBalance = this.cashBalance.subtract(amount);
    }

    public Map<String, Asset> getAssets() {
        if (assets == null) {
            assets = new HashMap<>();
        }
        return assets;
    }


    @Override
    public String toString() {
        return "Portfolio{portfolioId='" + portfolioId + "', userId='" + userId + 
               "', cashBalance=" + cashBalance + ", totalValue=" + calculateTotalValue() + 
               ", assets=" + assets.values() + "}";
    }
}