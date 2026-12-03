package com.pluralsight.models.tea_options;

public enum PremiumTopping {
    ORIGINAL("Original Cloud Foam"),
    PISTACHIO("Pistachio Cloud Foam"),
    PECAN("Pecan Cloud Foam"),
    STRAWBERRY("Strawberry Cloud Foam"),
    GUAVA("Guava Cloud Foam"),
    NONE("No Foam");

    private final String label;

    // Constructor
    PremiumTopping(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
