package com.pluralsight.models.ingredients;

public enum Sugar {
   REGULAR("Regular Sugar"),
    LESS("Less Sugar"),
    MINIMAL("Minimal Sugar"),
    NONE("No Sugar"),
    EXTRA("Extra Sweet"),
    SWEETENER("Sugar-Free Sweetener (0-Cal)");

   private final String label;

    Sugar(String label) {
        this.label = label;
    }

    // Use for printing
    public String getSugar() {
        return this.label;
    }
}
