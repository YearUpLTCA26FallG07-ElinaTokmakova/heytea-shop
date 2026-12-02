package com.pluralsight.models;

import com.pluralsight.models.menu_items.Item;
import java.util.List;

public class Order {
    private List<Item> items;
//    private int orderNumber; // todo String


    public Order(List<Item> items, int orderNumber) {
        this.items = items;
//        this.orderNumber = orderNumber;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

//    public int getOrderNumber() {
//        return orderNumber;
//    }
//
//    public void setOrderNumber(int orderNumber) {
//        this.orderNumber = orderNumber;
//    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public Order(List<Item> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        StringBuilder details = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                details.append(", ");
            }
            details.append(items.get(i));
        }
        return details.toString();
    }
}
