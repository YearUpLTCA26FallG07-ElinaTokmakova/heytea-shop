package com.pluralsight.models.ingredients;

public enum BaseTea {
        OOLONG("Oolong Tea"),
        JASMINE_GREEN("Jasmine Green Tea"),
        WHITE("White Tea"),
        BLACK("Black Tea");
        private final String label;

        // Constructor
        BaseTea(String label) {
            this.label = label;
        }

        // Use for printing
        public String getBaseTea() {
            return this.label;
        }
}
