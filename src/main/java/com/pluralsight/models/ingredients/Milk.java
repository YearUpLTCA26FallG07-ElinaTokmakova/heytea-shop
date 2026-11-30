package com.pluralsight.models.ingredients;

public enum Milk {
    Coconut("Coconut Milk"),
    Pistachio("Pistachio Milk"),
    Oat("Oat Milk"),
    Almond("Almond Milk"),
    Soy("Soy Milk"),
    Dairy("Dairy Milk");

    private final String label;

    // Constructor
    Milk(String label) {
        this.label = label;
    }

    // Use for printing
    public String getMilk() {
        return this.label;
    }
}
