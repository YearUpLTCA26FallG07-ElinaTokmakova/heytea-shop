package com.pluralsight.models.menu_items;

import java.math.BigDecimal;

public interface Item {
    BigDecimal getTotalPrice();
    String toStringWithPrice();
}

