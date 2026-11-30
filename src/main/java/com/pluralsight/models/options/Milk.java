package com.pluralsight.models.options;

public enum Milk {
    COCONUT("Coconut Milk"),
    PISTACHIO("Pistachio Milk"),
    OAT("Oat Milk"),
    ALMOND("Almond Milk"),
    SOY("Soy Milk"),
    DAIRY("Dairy Milk"),
    NONE("No Milk");

    private final String label;

    // Constructor
    Milk(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
