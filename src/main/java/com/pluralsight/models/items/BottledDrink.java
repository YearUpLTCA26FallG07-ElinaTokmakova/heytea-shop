package com.pluralsight.models.items;

import java.math.BigDecimal;

public enum BottledDrink implements Item {
    WATER ("Water", new BigDecimal("2.00")),
    FRESH_GRAPE_JUICE("Fresh Grape Juice", new BigDecimal("4.00")),
    FRESH_GUAVA_JUICE("Fresh Guava Juice", new BigDecimal("5.00"));

    private final String label;
    private final BigDecimal price;

    BottledDrink(String label, BigDecimal price) {
        this.label = label;
        this.price = price;
    }

    @Override
    public String toString() {
        return this.label;
    }

    public String toStringWithPrice() {
        return String.format("""
                %-25s $%.2f""", label, price);
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
