package com.pluralsight.models;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Receipt {
    private static final String directory = "receipts"; // Where new receipt file is saved
    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmm"); // Formate of receipt file name

    /**
     * Saves receipt as .txt file in "receipts" folder
     */
    public static void saveReceipt(Order order) {
        if (order == null) {
            System.out.println("Could not save receipt. Your order is empty.");
            return;
        }
        try {
            LocalDate date = LocalDate.now();
            LocalTime time = LocalTime.now().;
            String filename = date + "-" + time;
            String filepath = directory + "/" + filename + ".txt";

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filepath, false))) {
                writer.write(order.toString());
            }
            System.out.println("Receipt saved to receipts folder.");
        } catch (IOException e) {
            System.out.println("Could not save receipt. Please try again");
        }
    }
}