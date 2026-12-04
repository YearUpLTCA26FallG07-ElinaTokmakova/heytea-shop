package com.pluralsight.models;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Receipt {
    private static final String directory = "receipts"; // Where new receipt file is saved
    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmm"); // Formate of receipt file name

    /**
     * Writes receipt for current order to .txt file in "receipts" folder
     * @param order to include in receipt
     */
    public static void saveReceipt(Order order) {
        if (order == null) {
            System.out.println("Could not save receipt. Your order is empty.");
            return;
        }

        List<String> data = createDateAndTime();
        String receiptNumber = data.get(0);
        String date = data.get(1);
        String time = data.get(2);

        String filePath = directory + "/" + receiptNumber + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            writer.write("""
                                    heytea
                        106 Lafayette St, New York, NY 10013
                                (917) 388-2011
                    ----------------------------------------------""");
            writer.newLine();
            writer.write("Receipt #: " + receiptNumber);
            writer.newLine();
            writer.write(date + "  " + time);
            writer.newLine();
            writer.write("----------------------------------------------");
            writer.newLine();
            writer.write(order.toString());
            writer.newLine();
            writer.write("----------------------------------------------");
            writer.newLine();
            writer.write(order.formatTotalOrderPrice());
            writer.newLine();
            writer.write(String.format("%-39s%7s", "CASH PAID", String.format("$%.2f", order.getTotalOrderPrice())));
            writer.newLine();
            writer.write("----------------------------------------------");
            writer.newLine();
            writer.newLine();
            writer.write(String.format("%35s", "Thank you for visiting!"));
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Could not save receipt. Please try again");
        }
    }

    /**
     * Creates receipt number, date and time for the current moment
     * @return list with Strings – receipt number, date, and time
     */
    private static List<String> createDateAndTime() {
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();

        String dateString = date.toString();
        String timeString = String.format("%02d:%02d", time.getHour(), time.getMinute());
        String receiptNumber = dateString + "-" + timeString; // e.g. 2026-12-03-18:01

        List<String> data = new ArrayList<>();
        data.add(receiptNumber);
        data.add(dateString);
        data.add(timeString);

        return data;
    }}