package com.pluralsight.models.options;

public enum DrinkSize {
    SMALL("Small (12oz / 355ml)"),
    MEDIUM("Medium (16oz / 475ml)"),
    LARGE("Large (20oz / 590ml)");

    private final String label;

    // Constructor
    DrinkSize(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
