package com.pluralsight.models;

import com.pluralsight.models.ingredients.*;

import java.math.BigDecimal;
import java.util.List;

public class Drink implements Item {
    private BaseTea base;
    private Milk milk;
    private boolean extraMilk;
    private List<PremiumTopping> premiumToppings;
    private boolean extraFoam;
    private List<RegularTopping> regularToppings;
private Sugar sugar;
    private String ice; // Regular, less, no ice

    @Override
    public BigDecimal getTotalPrice() {
        return null;
    }
}
