package com.trovefinance.service;


import com.trovefinance.model.Asset;
import com.trovefinance.model.Portfolio;
import com.trovefinance.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class TradingSystem {
    private final Map<String, User> users;
    private final Map<String, Portfolio> portfolios;
    private final TradingService tradingService;
    private final GamificationService gamificationService;
    private final RankingService rankingService;

    public TradingSystem() {
        this.users = new HashMap<>();
        this.portfolios = new HashMap<>();
        this.gamificationService = new GamificationService();
        this.rankingService = new RankingService(users);
        this.tradingService = new TradingService(gamificationService, rankingService);
    }

    public User createUser(String userId, String username) {
        if (users.containsKey(userId)) throw new IllegalArgumentException("User already exists");
        User user = User.builder()
                .username(username)
                .userId(userId)
                .build();
        users.put(userId, user);
        rankingService.updateRankings();
        return user;
    }

    public User getUser(String userId) {
        User user = users.get(userId);
        if (user == null) throw new IllegalArgumentException("User not found");
        return user;
    }

    public Portfolio createPortfolio(String portfolioId, String userId, BigDecimal initialBalance) {
        if (!users.containsKey(userId)) throw new IllegalArgumentException("User not found");
        if (portfolios.containsKey(portfolioId)) throw new IllegalArgumentException("Portfolio already exists");
        Portfolio portfolio = Portfolio.builder()
                .portfolioId(portfolioId)
                .userId(userId)
                .cashBalance(initialBalance)
                .build();
        portfolios.put(portfolioId, portfolio);
        return portfolio;
    }

    public Portfolio getPortfolio(String portfolioId) {
        Portfolio portfolio = portfolios.get(portfolioId);
        if (portfolio == null) throw new IllegalArgumentException("Portfolio not found");
        return portfolio;
    }

    public void addAssetToPortfolio(String portfolioId, Asset asset) {
        Portfolio portfolio = getPortfolio(portfolioId);
        portfolio.addAsset(asset);
    }

    public void removeAssetFromPortfolio(String portfolioId, String assetId) {
        Portfolio portfolio = getPortfolio(portfolioId);
        portfolio.removeAsset(assetId);
    }

    public void buyAsset(String userId, String portfolioId, String assetId, 
                        String assetName, int quantity, BigDecimal price) {
        User user = getUser(userId);
        Portfolio portfolio = getPortfolio(portfolioId);
        if (!portfolio.getUserId().equals(userId)) {
            throw new IllegalArgumentException("Portfolio does not belong to user");
        }
        tradingService.buyAsset(user, portfolio, assetId, assetName, quantity, price);
    }

    public void sellAsset(String userId, String portfolioId, String assetId, int quantity) {
        User user = getUser(userId);
        Portfolio portfolio = getPortfolio(portfolioId);
        if (!portfolio.getUserId().equals(userId)) {
            throw new IllegalArgumentException("Portfolio does not belong to user");
        }
        tradingService.sellAsset(user, portfolio, assetId, quantity);
    }

    public Map<String, Object> getUserStats(String userId) {
        User user = getUser(userId);
        Map<String, Object> stats = new HashMap<>();
        stats.put("userId", user.getUserId());
        stats.put("username", user.getUsername());
        stats.put("gemCount", user.getGemCount());
        stats.put("rank", user.getRank());
        stats.put("tradeCount", user.getTradeCount());
        stats.put("consecutiveStreak", user.getConsecutiveTradeStreak());
        return stats;
    }

    public List<User> getLeaderboard() {
        return rankingService.getLeaderboard();
    }

    public List<User> getTopUsers(int n) {
        return rankingService.getTopNUsers(n);
    }

    public void updateAssetPrice(String portfolioId, String assetId, BigDecimal newPrice) {
        Portfolio portfolio = getPortfolio(portfolioId);
        Asset asset = portfolio.getAsset(assetId);
        if (asset != null) {
            asset.setPrice(newPrice);
        }
    }

    public Map<String, Object> getPortfolioInsights(String portfolioId) {
        Portfolio portfolio = getPortfolio(portfolioId);
        Map<String, Object> insights = new HashMap<>();
        insights.put("totalValue", portfolio.calculateTotalValue());
        insights.put("cashBalance", portfolio.getCashBalance());
        insights.put("assetCount", portfolio.getAssets().size());
        
        Optional<Asset> mostValuable = portfolio.getAssets().values().stream()
                .max(Comparator.comparing(Asset::calculateValue));
        mostValuable.ifPresent(asset -> insights.put("mostValuableAsset", asset.getName()));
        
        return insights;
    }
}
