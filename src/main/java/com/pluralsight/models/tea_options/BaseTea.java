package com.pluralsight.models.tea_options;

import java.math.BigDecimal;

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
