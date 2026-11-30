package com.pluralsight.models.options;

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

        @Override
        public String toString() {
                return this.label;
        }
}
