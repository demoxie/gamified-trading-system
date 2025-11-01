package com.trovefinance;

import com.trovefinance.model.User;
import com.trovefinance.service.TradingSystem;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class GamifiedTradingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(GamifiedTradingSystemApplication.class, args);
	}

//
//    @PostConstruct
//    public void init() {
//        TradingSystem system = new TradingSystem();
//
//        System.out.println("=== Creating Users ===");
//        User alice = system.createUser("user1", "Alice");
//        User bob = system.createUser("user2", "Bob");
//        User charlie = system.createUser("user3", "Charlie");
//        System.out.println("Created users: Alice, Bob, Charlie\n");
//
//        System.out.println("=== Creating Portfolios ===");
//        system.createPortfolio("portfolio1", "user1", new BigDecimal("10000"));
//        system.createPortfolio("portfolio2", "user2", new BigDecimal("15000"));
//        system.createPortfolio("portfolio3", "user3", new BigDecimal("8000"));
//        System.out.println("Created portfolios with initial cash balances\n");
//
//        System.out.println("=== Alice's Trading Activity ===");
//        system.buyAsset("user1", "portfolio1", "AAPL", "Apple Inc.", 10, new BigDecimal("150"));
//        System.out.println("Alice bought 10 AAPL shares @ $150");
//
//        system.buyAsset("user1", "portfolio1", "GOOGL", "Google", 5, new BigDecimal("200"));
//        System.out.println("Alice bought 5 GOOGL shares @ $200");
//
//        system.sellAsset("user1", "portfolio1", "AAPL", 3);
//        System.out.println("Alice sold 3 AAPL shares");
//
//        system.buyAsset("user1", "portfolio1", "MSFT", "Microsoft", 8, new BigDecimal("100"));
//        System.out.println("Alice bought 8 MSFT shares @ $100");
//
//        system.buyAsset("user1", "portfolio1", "TSLA", "Tesla", 2, new BigDecimal("250"));
//        System.out.println("Alice bought 2 TSLA shares @ $250 - Reached 5 trades milestone!");
//
//        Map<String, Object> aliceStats = system.getUserStats("user1");
//        System.out.println("Alice's Stats: " + aliceStats + "\n");
//
//        System.out.println("=== Bob's Trading Activity ===");
//        system.buyAsset("user2", "portfolio2", "AAPL", "Apple Inc.", 20, new BigDecimal("150"));
//        System.out.println("Bob bought 20 AAPL shares @ $150");
//
//        system.buyAsset("user2", "portfolio2", "AMZN", "Amazon", 3, new BigDecimal("300"));
//        System.out.println("Bob bought 3 AMZN shares @ $300");
//
//        system.buyAsset("user2", "portfolio2", "NFLX", "Netflix", 5, new BigDecimal("180"));
//        System.out.println("Bob bought 5 NFLX shares @ $180 - 3 trade streak!");
//
//        Map<String, Object> bobStats = system.getUserStats("user2");
//        System.out.println("Bob's Stats: " + bobStats + "\n");
//
//        System.out.println("=== Charlie's Trading Activity ===");
//        system.buyAsset("user3", "portfolio3", "MSFT", "Microsoft", 15, new BigDecimal("100"));
//        System.out.println("Charlie bought 15 MSFT shares @ $100");
//
//        Map<String, Object> charlieStats = system.getUserStats("user3");
//        System.out.println("Charlie's Stats: " + charlieStats + "\n");
//
//        System.out.println("=== Full Leaderboard ===");
//        List<User> leaderboard = system.getLeaderboard();
//        for (User user : leaderboard) {
//            System.out.println("Rank " + user.getRank() + ": " + user.getUsername() +
//                    " - " + user.getGemCount() + " gems (" +
//                    user.getTradeCount() + " trades)");
//        }
//        System.out.println();
//
//        System.out.println("=== Top 2 Users ===");
//        List<User> topUsers = system.getTopUsers(2);
//        for (User user : topUsers) {
//            System.out.println(user.getUsername() + ": " + user.getGemCount() + " gems");
//        }
//        System.out.println();
//
//        System.out.println("=== Portfolio Insights ===");
//        Map<String, Object> aliceInsights = system.getPortfolioInsights("portfolio1");
//        System.out.println("Alice's Portfolio: " + aliceInsights);
//
//        Map<String, Object> bobInsights = system.getPortfolioInsights("portfolio2");
//        System.out.println("Bob's Portfolio: " + bobInsights);
//        System.out.println();
//
//        System.out.println("=== Dynamic Price Update ===");
//        System.out.println("Updating AAPL price from $150 to $170...");
//        system.updateAssetPrice("portfolio1", "AAPL", new BigDecimal("170"));
//        system.updateAssetPrice("portfolio2", "AAPL", new BigDecimal("170"));
//
//        Map<String, Object> aliceInsightsAfter = system.getPortfolioInsights("portfolio1");
//        System.out.println("Alice's Portfolio Value After Price Change: " +
//                aliceInsightsAfter.get("totalValue"));
//    }

}
