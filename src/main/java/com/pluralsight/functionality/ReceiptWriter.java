package com.pluralsight.functionality;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    private static final DateTimeFormatter FILE_NAME = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    public void save(Order order){

        LocalDateTime now = LocalDateTime.now();

        String fileName = "receipts/" + now.format(FILE_NAME) + ".txt";

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            writer.write("===== Order Details =====");
            writer.newLine();
            writer.write(order.getDescription());
            System.out.println("Receipt saved");
            writer.close();
        } catch (IOException e) {
            System.err.println("Failed to print the receipt!!" + e.getMessage());
        }

    }

}
