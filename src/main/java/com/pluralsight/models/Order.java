package com.pluralsight.models;

import com.pluralsight.models.menu_items.Item;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private List<Item> items;
    private LocalDateTime timePlaced;
//    private int orderNumber; // todo orderNumber as String = txt fileName = timeOrderSaved
    // todo OrderTracker class


    public Order(List<Item> items, LocalDateTime timePlaced) {
        this.items = items;
        this.timePlaced = LocalDateTime.now();
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public LocalDateTime getTimePlaced() {
        return timePlaced;
    }

    public void setTimePlaced(LocalDateTime timePlaced) {
        this.timePlaced = timePlaced;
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

    /**
     * @return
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


    public BigDecimal getTotalOrderPrice() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item item : items) {
            total = total.add(item.getTotalPrice());
        }
        return total;
    }

    public String formatTotalOrderPrice() {
        return String.format("%-39s%7s", "TOTAL", String.format("$%.2f", getTotalOrderPrice()));
    }
}
