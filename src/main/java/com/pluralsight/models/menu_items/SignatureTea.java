package com.pluralsight.models.menu_items;

import com.pluralsight.models.tea_options.*;

import java.math.BigDecimal;
import java.util.ArrayList;

public class SignatureTea extends Tea {

    private final SignatureTeaOption signatureOption;

    public SignatureTea(SignatureTeaOption signatureOption, TeaSize size, Sugar sugar, Ice ice) {
        super
                (
                size,
                signatureOption.getBaseTea(),
                signatureOption.getMilk(),
                signatureOption.isExtraMilk(),
                signatureOption.getPremiumTopping(),
                signatureOption.isExtraFoam(),
                new ArrayList<>(signatureOption.getRegularToppings()),
                sugar,
                ice
        );
        this.signatureOption = signatureOption;
    }

    /**
     * Returns total price based on size
     * @return Big Decimal
     */
    @Override
    public BigDecimal getTotalPrice() {
        return signatureOption.calculatePrice(getSize());
    }

    /**
     * Formats every item and its toppings on new line with corresponding prices
     */
    @Override
    public String toStringWithPrice() {
        StringBuilder drink = new StringBuilder();

        // Add name and size
        drink.append(signatureOption.getDisplayName());
        drink.append(String.format("%n  %-36s", getSize()));

        // Check if milk and extra milk need to be added
        if (getMilk() != Milk.NONE) {
            drink.append(String.format("%n  %-37s%7s", getMilk(), String.format("$%.2f", getSize().getPriceMilk())));
            if (isExtraMilk()) {
                drink.append(String.format("%n  %-37s%7s", "Extra milk", String.format("$%.2f", getSize().getPriceExtraMilk())));
            }
        }

        // Check if foam and extra foam need to be added
        if (getFoam() != PremiumTopping.NONE) {
            drink.append(String.format("%n  %-37s%7s", getFoam(), String.format("$%.2f", getSize().getPricePremiumTopping())));
            if (isExtraFoam()) {
                drink.append(String.format("%n  %-37s%7s", "Extra foam", String.format("$%.2f", getSize().getPriceExtraPremiumTopping())));
            }
        }

        // Check if regular toppings need to be added
        if (getRegularToppings() != null && !getRegularToppings().isEmpty()) {
            for (RegularTopping topping : getRegularToppings()) {
                if (topping != null) {
                    drink.append(String.format("%n  %s", topping));
                }
            }
        }

        // Sugar and ice
        drink.append(String.format("%n  %s", getSugar()));
        drink.append(String.format("%n  %s", getIce()));

        return drink.toString();
    }
}