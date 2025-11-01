package com.trovefinance.config;


import com.trovefinance.service.TradingSystem;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    
    @Bean
    public TradingSystem tradingSystem() {
        return new TradingSystem();
    }
}
