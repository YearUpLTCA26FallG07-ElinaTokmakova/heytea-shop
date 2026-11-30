package com.pluralsight.models.ingredients;

public enum Ice {
    REGULAR("Regular Ice"),
    LESS("Less Ice"),
    NONE("No Ice");

    private final String label;

    Ice(String label) {
        this.label = label;
    }

    // Use for printing
    public String getIce() {
        return this.label;
    }
}
