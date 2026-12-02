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
    private PremiumTopping foam;
    private boolean extraFoam;
    private List<RegularTopping> regularToppings;
    private Sugar sugar;
    private Ice ice;
    private BigDecimal priceBase;
    private BigDecimal priceMilk;
    private BigDecimal priceExtraMilk;
    private BigDecimal priceRegularTopping;
    private BigDecimal pricePremiumTopping;
    private BigDecimal priceExtraFoam;
    private final int maxRegularToppings = 3; // Up to 3 regular toppings for one Tea

    public Tea(TeaSize size, BaseTea base, Milk milk, boolean extraMilk, PremiumTopping foam, boolean extraFoam, List<RegularTopping> regularToppings, Sugar sugar, Ice ice) {
        this.size = size;
        this.base = base;
        this.milk = milk;
        this.extraMilk = extraMilk;
        this.foam = foam;
        this.extraFoam = extraFoam;
        this.regularToppings = new ArrayList<>();
        this.sugar = sugar;
        this.ice = ice;
        switch (size) {
            case SMALL -> this.priceBase = new BigDecimal("4.00");
            case MEDIUM -> this.priceBase = new BigDecimal("4.75");
            case LARGE -> this.priceBase = new BigDecimal("5.50");
            default -> throw new IllegalStateException("Something went wrong.");
        }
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
        return foam;
    }

    public void setFoam(PremiumTopping foam) {
        this.foam = foam;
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

    public BigDecimal getPriceBase() {
        return priceBase;
    }

    public void setPriceBase(BigDecimal priceBase) {
        this.priceBase = priceBase;
    }

    public BigDecimal getPriceMilk() {
        return priceMilk;
    }

    public void setPriceMilk(BigDecimal priceMilk) {
        this.priceMilk = priceMilk;
    }

    public BigDecimal getPriceExtraMilk() {
        return priceExtraMilk;
    }

    public void setPriceExtraMilk(BigDecimal priceExtraMilk) {
        this.priceExtraMilk = priceExtraMilk;
    }

    public BigDecimal getPriceRegularTopping() {
        return priceRegularTopping;
    }

    public void setPriceRegularTopping(BigDecimal priceRegularTopping) {
        this.priceRegularTopping = priceRegularTopping;
    }

    public BigDecimal getPricePremiumTopping() {
        return pricePremiumTopping;
    }

    public void setPricePremiumTopping(BigDecimal pricePremiumTopping) {
        this.pricePremiumTopping = pricePremiumTopping;
    }

    public BigDecimal getPriceExtraFoam() {
        return priceExtraFoam;
    }

    public void setPriceExtraFoam(BigDecimal priceExtraFoam) {
        this.priceExtraFoam = priceExtraFoam;
    }

    /**
     * Adds toppings to a list
     */
    public boolean addRegularTopping(RegularTopping topping) {
        if (topping == null) {
            return false;
        }
        if (this.regularToppings == null) {
            this.regularToppings = new ArrayList<>();
        }
        if (this.regularToppings.size() >= maxRegularToppings) {
            return false;
        }
        if (this.regularToppings.contains(topping)) {
            return false;
        }
        return this.regularToppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {
        return priceBase;
    }

    @Override
    public String toString() {
        return "Tea" +
                "\n" + getSize() +
                "\n" + getMilk() +
                "\n" + isExtraMilk() +
                "\n" + getFoam() +
                "\n" + isExtraFoam() +
                "\n" + getRegularToppings() +
                "\n" + getSugar() +
                "\n" + getIce();
    }
}
