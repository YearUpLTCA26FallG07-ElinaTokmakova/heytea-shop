package com.pluralsight.models.tea_options;

import java.math.BigDecimal;

public enum TeaSize {
    SMALL("Small",
            "(12oz / 355ml)",
            new BigDecimal("4.00"), // Base price
            new BigDecimal("0.75"), // Milk price
            new BigDecimal("0.25"), // Extra milk price
            new BigDecimal("2.00"), // Foam price
            new BigDecimal("0.50")), // Extra foam price
    MEDIUM("Medium",
            "(16oz / 475ml)",
            new BigDecimal("4.75"),
            new BigDecimal("1.25"),
            new BigDecimal("0.50"),
            new BigDecimal("2.50"),
            new BigDecimal("0.75")),
    LARGE("Large",
            "(20oz / 590ml)",
            new BigDecimal("5.50"),
            new BigDecimal("1.50"),
            new BigDecimal("0.75"),
            new BigDecimal("3.00"),
            new BigDecimal("1.00"));

    private final String label;
    private final BigDecimal priceBase;
    private final BigDecimal priceMilk;
    private final BigDecimal priceExtraMilk;
    private final BigDecimal pricePremiumTopping;
    private final BigDecimal priceExtraPremiumTopping;


    // Constructor


    TeaSize(String label, String units, BigDecimal priceBase, BigDecimal priceMilk, BigDecimal priceExtraMilk, BigDecimal pricePremiumTopping, BigDecimal priceExtraPremiumTopping) {
        this.label = label;
        this.priceBase = priceBase;
        this.priceMilk = priceMilk;
        this.priceExtraMilk = priceExtraMilk;
        this.pricePremiumTopping = pricePremiumTopping;
        this.priceExtraPremiumTopping = priceExtraPremiumTopping;
    }

    public String getLabel() {
        return label;
    }

    public BigDecimal getPriceBase() {
        return priceBase;
    }

    public BigDecimal getPriceMilk() {
        return priceMilk;
    }

    public BigDecimal getPriceExtraMilk() {
        return priceExtraMilk;
    }

    public BigDecimal getPricePremiumTopping() {
        return pricePremiumTopping;
    }

    public BigDecimal getPriceExtraPremiumTopping() {
        return priceExtraPremiumTopping;
    }

    public String toMenuOption() {
        return String.format("%-35s%7s", label, String.format("$%.2f", getPriceBase()));
    }

    @Override
    public String toString() {
        return String.format("%-37s%7s", label, String.format("$%.2f", getPriceBase()));
    }
}
