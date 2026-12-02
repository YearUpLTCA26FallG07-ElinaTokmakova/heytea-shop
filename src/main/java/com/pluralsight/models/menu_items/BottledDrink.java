package com.pluralsight.models.menu_items;

import java.math.BigDecimal;

public enum BottledDrink implements Item {
    WATER ("Water (12oz/355ml)", new BigDecimal("2.00")),
    FRESH_GRAPE_JUICE("Fresh Grape Juice (12oz/355ml)", new BigDecimal("4.00")),
    FRESH_GUAVA_JUICE("Fresh Guava Juice (12oz/355ml)", new BigDecimal("5.00"));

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
                %-33s $%.2f""", label, price);
    }

    @Override
    public BigDecimal getPrice() {
        return price;
    }
}
