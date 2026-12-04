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

    public SignatureTeaOption getSignatureOption() {
        return signatureOption;
    }

    public String getSignatureName() {
        return signatureOption.getDisplayName();
    }

    @Override
    public BigDecimal getTotalPrice() {
        return signatureOption.calculatePrice(getSize());
    }

    @Override
    public String toString() {
        String teaOutput = super.toString();
        return teaOutput.replaceFirst("(?m)^.*$", signatureOption.getDisplayName());
    }
}