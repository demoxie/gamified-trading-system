package com.trovefinance.service;


import com.trovefinance.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class GamificationService {
    private static final int GEMS_PER_TRADE = 1;
    private static final int MILESTONE_5_TRADES = 5;
    private static final int MILESTONE_5_BONUS = 5;
    private static final int MILESTONE_10_TRADES = 10;
    private static final int MILESTONE_10_BONUS = 10;
    private static final int STREAK_THRESHOLD = 3;

    public void awardGemsForTrade(User user) {
        user.addGems(GEMS_PER_TRADE);
        user.incrementTradeCount();
        user.incrementStreak();

        int tradeCount = user.getTradeCount();
        if (tradeCount == MILESTONE_5_TRADES) {
            user.addGems(MILESTONE_5_BONUS);
        } else if (tradeCount == MILESTONE_10_TRADES) {
            user.addGems(MILESTONE_10_BONUS);
        }

        int streak = user.getConsecutiveTradeStreak();
        if (streak > 0 && streak % STREAK_THRESHOLD == 0) {
            user.addGems(STREAK_THRESHOLD);
        }
    }

    public void resetStreak(User user) {
        user.resetStreak();
    }

    public int calculateTotalGems(User user) {
        return user.getGemCount();
    }
}
