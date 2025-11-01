package com.trovefinance.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private String userId;
    private String username;
    private int gemCount;
    private int rank;
    private int tradeCount;
    private int consecutiveTradeStreak;

    public void addGems(int gems) {
        this.gemCount += gems;
    }

    public void incrementTradeCount() {
        this.tradeCount++;
    }

    public void incrementStreak() {
        this.consecutiveTradeStreak++;
    }

    public void resetStreak() {
        this.consecutiveTradeStreak = 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(userId, user.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }

    @Override
    public String toString() {
        return "User{userId='" + userId + "', username='" + username + 
               "', gemCount=" + gemCount + ", rank=" + rank + 
               ", tradeCount=" + tradeCount + "}";
    }
}