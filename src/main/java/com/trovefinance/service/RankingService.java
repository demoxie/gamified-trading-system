package com.trovefinance.service;

import com.trovefinance.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RankingService {
    private final Map<String, User> userStore;

    public void updateRankings() {
        List<User> sortedUsers = userStore.values().stream()
                .sorted((u1, u2) -> Integer.compare(u2.getGemCount(), u1.getGemCount()))
                .toList();

        int currentRank = 1;
        Integer previousGemCount = null;
        int usersAtCurrentRank = 0;

        for (User user : sortedUsers) {
            if (previousGemCount == null || user.getGemCount() < previousGemCount) {
                currentRank += usersAtCurrentRank;
                usersAtCurrentRank = 1;
            } else {
                usersAtCurrentRank++;
            }
            user.setRank(currentRank);
            previousGemCount = user.getGemCount();
        }
    }

    public List<User> getTopNUsers(int n) {
        return userStore.values().stream()
                .sorted((u1, u2) -> {
                    int gemCompare = Integer.compare(u2.getGemCount(), u1.getGemCount());
                    if (gemCompare != 0) return gemCompare;
                    return u1.getUsername().compareTo(u2.getUsername());
                })
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<User> getLeaderboard() {
        return userStore.values().stream()
                .sorted((u1, u2) -> {
                    int gemCompare = Integer.compare(u2.getGemCount(), u1.getGemCount());
                    if (gemCompare != 0) return gemCompare;
                    return u1.getUsername().compareTo(u2.getUsername());
                })
                .collect(Collectors.toList());
    }

    public int getUserRank(String userId) {
        User user = userStore.get(userId);
        if (user == null) throw new IllegalArgumentException("User not found");
        return user.getRank();
    }
}
