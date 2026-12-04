package com.pluralsight.models.menu_items;

import java.math.BigDecimal;

public enum BottledDrink implements Side {
    WATER ("Water", new BigDecimal("2.00")),
    FRESH_GRAPE_JUICE("Fresh Grape Juice", new BigDecimal("4.00")),
    FRESH_GUAVA_JUICE("Fresh Guava Juice", new BigDecimal("5.00"));

    private final String label;
    private final BigDecimal price;

    BottledDrink(String label, BigDecimal price) {
        this.label = label;
        this.price = price;
    }

    /**
     * Used for menu display
     * @return String
     */
    @Override
    public String toString() {
        return String.format("""
                %-36s $%.2f""", label, price);
    }

    /**
     * Used for receipt, cart, and checkout
     * @return String
     */
    public String toStringWithPrice() {
        return String.format("""
                %-40s $%.2f""", label, price);
    }

    @Override
    public BigDecimal getTotalPrice() {
        return price;
    }
}
