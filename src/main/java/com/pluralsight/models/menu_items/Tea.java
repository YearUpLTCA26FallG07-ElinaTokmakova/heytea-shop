package com.pluralsight.models.menu_items;

import com.pluralsight.models.tea_options.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Tea implements Item {
    private TeaSize size;
    private BaseTea base;
    private Milk milk;
    private boolean extraMilk;
    private PremiumTopping premiumTopping;
    private boolean extraFoam;
    private List<RegularTopping> regularToppings;
    private Sugar sugar;
    private Ice ice;

    public Tea(TeaSize size, BaseTea base, Milk milk, boolean extraMilk, PremiumTopping premiumTopping, boolean extraFoam, List<RegularTopping> regularToppings, Sugar sugar, Ice ice) {
        this.size = size;
        this.base = base;
        this.milk = milk;
        this.extraMilk = extraMilk;
        this.premiumTopping = premiumTopping;
        this.extraFoam = extraFoam;
        this.regularToppings = new ArrayList<>();
        this.sugar = sugar;
        this.ice = ice;
    }

    public TeaSize getSize() {
        return size;
    }

    public void setSize(TeaSize size) {
        this.size = size;
    }

    public BaseTea getBase() {
        return base;
    }

    public void setBase(BaseTea base) {
        this.base = base;
    }

    public Milk getMilk() {
        return milk;
    }

    public void setMilk(Milk milk) {
        this.milk = milk;
    }

    public boolean isExtraMilk() {
        return extraMilk;
    }

    public void setExtraMilk(boolean extraMilk) {
        this.extraMilk = extraMilk;
    }

    public PremiumTopping getFoam() {
        return premiumTopping;
    }

    public void setFoam(PremiumTopping premiumTopping) {
        this.premiumTopping = premiumTopping;
    }

    public boolean isExtraFoam() {
        return extraFoam;
    }

    public void setExtraFoam(boolean extraFoam) {
        this.extraFoam = extraFoam;
    }

    public List<RegularTopping> getRegularToppings() {
        return regularToppings;
    }

    public void setRegularToppings(List<RegularTopping> regularToppings) {
        this.regularToppings = regularToppings;
    }

    public Sugar getSugar() {
        return sugar;
    }

    public void setSugar(Sugar sugar) {
        this.sugar = sugar;
    }

    public Ice getIce() {
        return ice;
    }

    public void setIce(Ice ice) {
        this.ice = ice;
    }

    /**
     * Adds toppings to a list
     */
    public boolean addRegularTopping(RegularTopping regularTopping) {
        if (regularTopping == null) {
            return false;
        }
        if (this.regularToppings == null) {
            this.regularToppings = new ArrayList<>();
        }
        // There can be up to 3 regular toppings for one Tea
        int maxRegularToppings = 3;
        if (this.regularToppings.size() >= maxRegularToppings) {
            return false;
        }
        if (this.regularToppings.contains(regularTopping)) {
            return false;
        }
        return this.regularToppings.add(regularTopping);
    }

    @Override
    public String toString() {
        StringBuilder tea = new StringBuilder();

        // Display title and base price (size) option
        tea.append("Custom Tea");
        tea.append(String.format("%n  %-36s", getSize()));

        // Check whether to display milk and extra milk options
        if (milk != Milk.NONE) {
            tea.append(String.format("%n  %-36s+$%.2f", getMilk(), size.getPriceMilk()));
            if (extraMilk) {
                tea.append(String.format("%n  %-36s+$%.2f", "Extra milk", size.getPriceExtraMilk()));
            }
        }

        // Check whether to display foam and extra foam options
        if (premiumTopping != PremiumTopping.NONE) {
            tea.append(String.format("%n  %-36s+$%.2f", getFoam(), size.getPricePremiumTopping()));
            if (extraFoam) {
                tea.append(String.format("%n  %-36s+$%.2f", "Extra foam", size.getPriceExtraPremiumTopping()));
            }
        }

        // Display sugar option
        tea.append(String.format("%n  %s", sugar));

        // Display ice option
        tea.append(String.format("%n  %s", ice));
        return tea.toString();
//        return String.format("""
//                Custom Tea
//                  %s
//                  %36s+$%.2f
//                  %36s+$%.2f
//                  %36s+$.2f
//                  %36s+$.2f
//                  %s
//                  %s
//                  %s""",
//                getSize(),
//                getMilk(), size.getPriceMilk(),
//                isExtraMilk(),
//                getFoam(),
//                isExtraFoam(),
//                getRegularToppings(),
//                getSugar(),
//                getIce());
    }

    @Override
    public BigDecimal getTotalPrice() {
        return size.getPriceBase()
                .add(size.getPriceMilk())
                .add(size.getPriceExtraMilk())
                .add(size.getPricePremiumTopping())
                .add(size.getPriceExtraPremiumTopping());
    }
}
