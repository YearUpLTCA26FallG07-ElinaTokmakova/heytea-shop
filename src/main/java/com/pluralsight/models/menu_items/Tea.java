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
        this.regularToppings = regularToppings;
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
    public boolean addToppingToList(RegularTopping regularTopping) {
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

    public String toStringWithPrice() {
        StringBuilder tea = new StringBuilder();

        // Display title
        tea.append("Custom Tea");
        tea.append(String.format("%n  %-36s", getSize()));

        // Check whether to display milk and extra milk options
        if (milk != Milk.NONE) {
            tea.append(String.format("%n  %-37s%7s", getMilk(), String.format("$%.2f", size.getPriceMilk())));
            if (extraMilk) {
                tea.append(String.format("%n  %-37s%7s", "Extra milk", String.format("$%.2f", size.getPriceExtraMilk())));
            }
        }

        // Check whether to display foam and extra foam options
        if (premiumTopping != PremiumTopping.NONE) {
            tea.append(String.format("%n  %-37s%7s", getFoam(), String.format("$%.2f", size.getPricePremiumTopping())));
            if (extraFoam) {
                tea.append(String.format("%n  %-37s%7s", "Extra foam", String.format("$%.2f", size.getPriceExtraPremiumTopping())));
            }
        }

        // Check whether to display regular toppings
        if (!regularToppings.isEmpty() && regularToppings != null) {
            for (RegularTopping topping : regularToppings) {
                if (topping != null) {
                    tea.append(String.format("%n  %s", topping));
                }
            }
        }

        // Display sugar option
        tea.append(String.format("%n  %s", sugar));

        // Display ice option
        tea.append(String.format("%n  %s", ice));

        return tea.toString();
    }

    /**
     * Returns total price
     *
     * @return BigDecimal total price
     */
    @Override
    public BigDecimal getTotalPrice() {
        BigDecimal total = size.getPriceBase();

        // Check to add milk price
        if (milk != Milk.NONE) {
            total = total.add(size.getPriceMilk());

            // Check to add extra milk price
            if (extraMilk) {
                total = total.add(size.getPriceExtraMilk());
            }
        }

        // Check to add premium topping price
        if (premiumTopping != PremiumTopping.NONE) {
            total = total.add(size.getPricePremiumTopping());

            // Check to add extra premium price
            if (extraFoam) {
                total = total.add(size.getPriceExtraPremiumTopping());
            }
        }

        return total;
    }
}
