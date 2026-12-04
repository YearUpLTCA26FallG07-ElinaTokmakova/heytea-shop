package com.pluralsight.models;

import com.pluralsight.models.menu_items.Item;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Item> items;

    public Order(List<Item> items) {
        this.items = (items != null) ? items : new ArrayList<>();
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    /**
     * Used to add Item to the order
     * @param item - Tea, SignatureTea, BottledDrink, IceCream
     */
    public void addItem(Item item) {
        items.add(item);
    }

    /**
     * Removes Item based on its index
     * @param index value subtracted by 1 - customer input
     */
    public void removeItem(int index) {
        items.remove(index);
    }

    /**
     * Formats every item and its toppings on new line with corresponding prices
     * @return String
     */
    public String toString() {
        StringBuilder allItems = new StringBuilder();

        for (int i = 0; i < items.size(); i++) {
            allItems.append(items.get(i).toStringWithPrice());

            // Print new line for all items except the last one
            if (i < items.size() - 1) {
                allItems.append("\n");
            }
        }
        return allItems.toString();
    }

    /**
     * Adds all items total cost
     * @return BigDecimal total price of order
     */
    public BigDecimal getTotalOrderPrice() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item item : items) {
            total = total.add(item.getTotalPrice());
        }
        return total;
    }

    /**
     * Formats total order price with a label – used in cart, receipt, and checkout
     * @return String label TOTAL aligned to the left, price to the right
     */
    public String formatTotalOrderPrice() {
        return String.format("%-39s%7s", "TOTAL", String.format("$%.2f", getTotalOrderPrice()));
    }
}
