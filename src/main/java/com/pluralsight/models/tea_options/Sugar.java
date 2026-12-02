package com.pluralsight.models.tea_options;

public enum Sugar {
   REGULAR("Regular Sugar (Recommended)"),
    LESS("Less Sugar"),
    MINIMAL("Minimal Sugar"),
    NONE("No Sugar"),
    EXTRA("Extra Sweet"),
    SWEETENER("Sugar-Free Sweetener (0-Cal)");

   private final String label;

    Sugar(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
