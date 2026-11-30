package com.pluralsight.models.ingredients;

public enum RegularTopping {
    BROWN_SUGAR_BOBA("Brown Sugar Boba"),
    CRYSTAL_BOBA("Crystal Boba"),
    SAGO_PEARLS("Sago Pearls"),
    MANGO_PUREE("Mango Puree"),
    STRAWBERRY_PUREE("Strawberry Puree"),
    GREEN_GRAPE_PUREE("Green Grape Puree"),
    GRAPERFRUIT_PULP("Grapefruit Pulp"),
    GUAVA_JUICE("Guava Juice"),
    COCONUT_MILK_JELLY("Coconut Milk Jelly");

    private final String label;

    // Constructor
    RegularTopping(String label) {
        this.label = label;
    }

    // Use for printing
    public String getRegularTopping() {
        return this.label;
    }
}
