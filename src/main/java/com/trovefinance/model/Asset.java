package com.trovefinance.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Asset {
    private String assetId;
    private String name;
    private int quantity;
    private BigDecimal price;

    public void addQuantity(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount must be positive");
        this.quantity += amount;
    }

    public void reduceQuantity(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount must be positive");
        if (amount > this.quantity) throw new IllegalArgumentException("Insufficient quantity");
        this.quantity -= amount;
    }

    public BigDecimal calculateValue() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Asset asset = (Asset) o;
        return Objects.equals(assetId, asset.assetId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assetId);
    }

    @Override
    public String toString() {
        return "Asset{assetId='" + assetId + "', name='" + name + 
               "', quantity=" + quantity + ", price=" + price + 
               ", value=" + calculateValue() + "}";
    }
}
