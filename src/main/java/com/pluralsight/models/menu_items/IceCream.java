package com.pluralsight.models.menu_items;

import java.math.BigDecimal;

public enum IceCream implements Side{
    JASMINE_VANILLA("Jasmine Vanilla Ice Cream"),
    SALTED_CREAM_BLACK_TEA("Salted Cream Black Tea Ice Cream");

    private final String label;
    private final BigDecimal price = new BigDecimal("5.00");

    IceCream(String label) {
        this.label = label;
    }

    /**
     * Used for menu display
     * @return
     */
    @Override
    public String toString() {
        return String.format("""
                %-36s $%.2f""", label, price);
    }

    public String toStringWithPrice() {
        return String.format("""
                %-40s $%.2f""", label, price);
    }

    @Override
    public BigDecimal getTotalPrice() {
        return price;
    }
}
