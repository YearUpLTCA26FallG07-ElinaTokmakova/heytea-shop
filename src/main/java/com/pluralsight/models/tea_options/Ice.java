package com.pluralsight.models.tea_options;

public enum Ice {
    REGULAR("Regular Ice"),
    LESS("Less Ice"),
    NONE("No Ice");

    private final String label;

    Ice(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
