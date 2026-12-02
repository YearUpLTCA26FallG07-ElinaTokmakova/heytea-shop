package com.pluralsight.models.tea_options;

public enum RegularTopping {
    BROWN_SUGAR_BOBA("Brown Sugar Boba"),
    CRYSTAL_BOBA("Crystal Boba"),
    SAGO_PEARLS("Sago Pearls"),
    MANGO_PUREE("Mango Puree"),
    STRAWBERRY_PUREE("Strawberry Puree"),
    GREEN_GRAPE_PUREE("Green Grape Puree"),
    GRAPEFRUIT_PULP("Grapefruit Pulp"),
    GUAVA_JUICE("Guava Juice"),
    COCONUT_MILK_JELLY("Coconut Milk Jelly");

    private final String label;

    // Constructor
    RegularTopping(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
