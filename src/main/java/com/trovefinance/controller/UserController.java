package com.trovefinance.controller;

import com.trovefinance.dto.ApiResponse;
import com.trovefinance.dto.CreateUserRequest;
import com.trovefinance.model.User;
import com.trovefinance.service.TradingSystem;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private TradingSystem tradingSystem;
    
    @PostMapping
    public ResponseEntity<ApiResponse<User>> createUser(@Valid @RequestBody CreateUserRequest request) {
        try {
            User user = tradingSystem.createUser(request.getUserId(), request.getUsername());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("User created successfully", user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<User>> getUser(@PathVariable String userId) {
        try {
            User user = tradingSystem.getUser(userId);
            return ResponseEntity.ok(ApiResponse.success(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/{userId}/stats")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getUserStats(@PathVariable String userId) {
        try {
            Map<String, Object> stats = tradingSystem.getUserStats(userId);
            return ResponseEntity.ok(ApiResponse.success(stats));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/leaderboard")
    public ResponseEntity<ApiResponse<List<User>>> getLeaderboard() {
        List<User> leaderboard = tradingSystem.getLeaderboard();
        return ResponseEntity.ok(ApiResponse.success(leaderboard));
    }
    
    @GetMapping("/top/{n}")
    public ResponseEntity<ApiResponse<List<User>>> getTopUsers(@PathVariable int n) {
        List<User> topUsers = tradingSystem.getTopUsers(n);
        return ResponseEntity.ok(ApiResponse.success(topUsers));
    }
}