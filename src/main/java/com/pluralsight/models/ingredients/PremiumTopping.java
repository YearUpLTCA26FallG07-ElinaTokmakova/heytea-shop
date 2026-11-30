package com.pluralsight.models.ingredients;

public enum PremiumTopping {
    ORIGINAL("Original Cloud"),
    PISTACHIO("Pistachio Cloud"),
    PECAN("Pecan Cloud)"),
    STRAWBERRY("Strawberry Cloud"),
    GUAVA("Guava Cloud"),
    NULL("No Foam");

    private final String label;

    // Constructor
    PremiumTopping(String label) {
        this.label = label;
    }

    // Use for printing
    public String getPremiumTopping() {
        return this.label;
    }
}
