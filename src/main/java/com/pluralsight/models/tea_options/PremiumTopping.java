package com.pluralsight.models.tea_options;

public enum PremiumTopping {
    ORIGINAL("Original Cloud"),
    PISTACHIO("Pistachio Cloud"),
    PECAN("Pecan Cloud"),
    STRAWBERRY("Strawberry Cloud"),
    GUAVA("Guava Cloud"),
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
