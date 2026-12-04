package com.pluralsight.models.tea_options;

import java.math.BigDecimal;
import java.util.List;

public enum SignatureTeaOption {
    COCONUT_MANGO_BOOM(
            "Coconut Mango Boom",
            BaseTea.JASMINE_GREEN,
            Milk.COCONUT,
            false,
            PremiumTopping.NONE,
            false,
            List.of(
                    RegularTopping.SAGO_PEARLS,
                    RegularTopping.MANGO_PUREE,
                    RegularTopping.COCONUT_MILK_JELLY
            )
    ),
    GUAVA_GREEN_GRAPE(
            "Guava Green Grape",
            BaseTea.WHITE,
            Milk.COCONUT,
            false,
            PremiumTopping.GUAVA,
            false,
            List.of(
                    RegularTopping.GUAVA_JUICE,
                    RegularTopping.GREEN_GRAPE_PUREE
            )
    ),
    BROWN_SUGAR_BOBA(
            "Brown Sugar Boba",
            BaseTea.BLACK,
            Milk.COCONUT,
            false,
            PremiumTopping.ORIGINAL,
            false,
            List.of(RegularTopping.BROWN_SUGAR_BOBA)
    ),
    GRAPEFRUIT_OOLONG_TEA(
            "Grapefruit Oolong Tea",
            BaseTea.OOLONG,
            Milk.ALMOND,
            false,
            PremiumTopping.ORIGINAL,
            false,
            List.of(
                    RegularTopping.SAGO_PEARLS,
                    RegularTopping.GRAPEFRUIT_PULP
            )
    );

    private final String displayName;
    private final BaseTea baseTea;
    private final Milk milk;
    private final boolean extraMilk;
    private final PremiumTopping premiumTopping;
    private final boolean extraFoam;
    private final List<RegularTopping> regularToppings;

    SignatureTeaOption(
            String displayName,
            BaseTea baseTea,
            Milk milk,
            boolean extraMilk,
            PremiumTopping premiumTopping,
            boolean extraFoam,
            List<RegularTopping> regularToppings
    ) {
        this.displayName = displayName;
        this.baseTea = baseTea;
        this.milk = milk;
        this.extraMilk = extraMilk;
        this.premiumTopping = premiumTopping;
        this.extraFoam = extraFoam;
        this.regularToppings = regularToppings;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BaseTea getBaseTea() {
        return baseTea;
    }

    public Milk getMilk() {
        return milk;
    }

    public boolean isExtraMilk() {
        return extraMilk;
    }

    public PremiumTopping getPremiumTopping() {
        return premiumTopping;
    }

    public boolean isExtraFoam() {
        return extraFoam;
    }

    public List<RegularTopping> getRegularToppings() {
        return regularToppings;
    }

    public BigDecimal calculatePrice(TeaSize size) {
        BigDecimal price = size.getPriceBase();
        if (milk != Milk.NONE) {
            price = price.add(size.getPriceMilk());
            if (extraMilk) {
                price = price.add(size.getPriceExtraMilk());
            }
        }
        if (premiumTopping != PremiumTopping.NONE) {
            price = price.add(size.getPricePremiumTopping());
            if (extraFoam) {
                price = price.add(size.getPriceExtraPremiumTopping());
            }
        }
        return price;
    }

    public String toMenuOption() {
        String priceLabel = String.format("from $%.2f", calculatePrice(TeaSize.SMALL));
        return String.format("%-31s%11s", displayName, priceLabel);
    }

    public String toSizeMenuOption(TeaSize size) {
        String priceLabel = String.format("$%.2f", calculatePrice(size));
        return String.format("%-35s%7s", size.getLabel(), priceLabel);
    }

    @Override
    public String toString() {
        return displayName;
    }
}