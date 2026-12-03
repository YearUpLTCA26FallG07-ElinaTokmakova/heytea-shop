package com.pluralsight.models.menu_items;

import java.math.BigDecimal;

public enum IceCream implements Side{
    JASMINE_VANILLA("Jasmine Vanilla"),
    SALTED_CREAM_BLACK_TEA("Salted Cream Black Tea");

    private final String label;
    private final BigDecimal price = new BigDecimal("5.00");

    IceCream(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label + " Ice Cream";
    }

    public String toStringWithPrice() {
        return String.format("""
                %-36s $%.2f""", label, price);
    }

    @Override
    public BigDecimal getTotalPrice() {
        return price;
    }
}
