package com.pluralsight.models.tea_options;

public enum Sugar {
    EXTRA("Extra Sweet"),
    REGULAR("Regular Sugar (Recommended)"),
    LESS("Less Sugar"),
    MINIMAL("Minimal Sugar"),
    SWEETENER("Sugar-Free Sweetener (0-Cal)"),
    NONE("No Sugar");

    private final String label;

    Sugar(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
