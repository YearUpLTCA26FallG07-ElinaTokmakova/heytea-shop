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
    private static final DateTimeFormatter receiptNameFmt =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"); // Format of receipt file name
    private static final DateTimeFormatter dateFmt =
            DateTimeFormatter.ofPattern("yyyy-MM-dd"); // Format of receipt file name
    private static final DateTimeFormatter timeFmt =
            DateTimeFormatter.ofPattern("HH:mm:ss"); // Format of receipt file name
    /**
     * Writes receipt for current order to .txt file in "receipts" folder
     * @param order to print in receipt
     */
    public static void saveReceipt(Order order) {
        if (order == null) {
            System.out.println("Could not save receipt. Your order is empty.");
            return;
        }

        List<String> data = createDateAndTime();
        String receiptName = data.get(0);
        String date = data.get(1);
        String time = data.get(2);

        String filePath = directory + "/" + receiptName + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            writer.write("""
                                    heytea
                        106 Lafayette St, New York, NY 10013
                                (917) 388-2011
                    ----------------------------------------------""");
            writer.newLine();
            writer.write("Receipt #: " + receiptName);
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
        LocalDateTime current = LocalDateTime.now();

        String receiptName = current.format(receiptNameFmt);
        String dateString = current.format(dateFmt);
        String timeString = current.format(timeFmt);

        List<String> data = new ArrayList<>();
        data.add(receiptName);
        data.add(dateString);
        data.add(timeString);

        return data;
    }}