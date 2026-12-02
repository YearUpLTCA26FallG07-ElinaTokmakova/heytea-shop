package com.pluralsight.models.tea_options;

public enum TeaSize {
    SMALL("Small (12oz / 355ml)"),
    MEDIUM("Medium (16oz / 475ml)"),
    LARGE("Large (20oz / 590ml)");

    private final String label;

    // Constructor
    TeaSize(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
