package com.pluralsight.models.tea_options;

import java.math.BigDecimal;

public enum Milk {
    COCONUT("Coconut Milk"),
    OAT("Oat Milk"),
    ALMOND("Almond Milk"),
    PISTACHIO("Pistachio Milk"),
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
