package com.pluralsight.models;

import com.pluralsight.models.menu_items.Item;
import java.util.List;

public class Order {
    private List<Item> items;

    public Order(List<Item> items) {
        this.items = items;
    }
}
