package com.trovefinance.service;

import com.trovefinance.model.Asset;
import com.trovefinance.model.Portfolio;
import com.trovefinance.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class TradingService {
    private final GamificationService gamificationService;
    private final RankingService rankingService;
    public void buyAsset(User user, Portfolio portfolio, String assetId, String assetName,
                         int quantity, BigDecimal price) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");

        BigDecimal totalCost = price.multiply(BigDecimal.valueOf(quantity));
        if (portfolio.getCashBalance().compareTo(totalCost) < 0) {
            throw new IllegalArgumentException("Insufficient funds to buy assets");
        }

        portfolio.deductCash(totalCost);

        if (portfolio.hasAsset(assetId)) {
            Asset existingAsset = portfolio.getAsset(assetId);
            existingAsset.addQuantity(quantity);
        } else {
            Asset newAsset = new Asset(assetId, assetName, quantity, price);
            portfolio.addAsset(newAsset);
        }

        gamificationService.awardGemsForTrade(user);
        rankingService.updateRankings();
    }

    public void sellAsset(User user, Portfolio portfolio, String assetId, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        if (!portfolio.hasAsset(assetId)) throw new IllegalArgumentException("Asset not found in portfolio");

        Asset asset = portfolio.getAsset(assetId);
        if (asset.getQuantity() < quantity) {
            throw new IllegalArgumentException("Insufficient asset quantity to sell");
        }

        BigDecimal proceeds = asset.getPrice().multiply(BigDecimal.valueOf(quantity));
        asset.reduceQuantity(quantity);

        if (asset.getQuantity() == 0) {
            portfolio.removeAsset(assetId);
        }

        portfolio.addCash(proceeds);
        gamificationService.awardGemsForTrade(user);
        rankingService.updateRankings();
    }
}