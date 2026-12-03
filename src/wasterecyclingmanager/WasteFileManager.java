/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wasterecyclingmanager;

import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author khantsithuhein
 * Saves waste records to a text file and reads them back.
 */

public class WasteFileManager {
    // Name of the file used to store records
    private String fileName = "wasteRecords.txt";

    // Save all records to the text file
    public void saveRecords(ArrayList<WasteRecord> records) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            // Write each record as one line
            for (WasteRecord r : records) {

                writer.write(r.getRecordId() + "|" +
                             r.getRecordType() + "|" +
                             r.getDate() + "|" +
                             r.getQuantityKg() + "|" +
                             r.getDetails());

                writer.newLine();
            }
        }
    }
    
    // Read saved records from the text file
    public ArrayList<WasteRecord> loadRecords() throws IOException {

        ArrayList<WasteRecord> records = new ArrayList<>();

        // Return an empty list if the file does not exist
        File file = new File(fileName);

        if (!file.exists()) {
            return records;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            // Read the file line by line
            while ((line = reader.readLine()) != null) {

                // Split the line into separate values
                String[] parts = line.split("\\|", 5);

                if (parts.length != 5) {
                    throw new IOException("Invalid record in file.");
                }

                int recordId = Integer.parseInt(parts[0]);
                String type = parts[1];
                String date = parts[2];
                double quantityKg = Double.parseDouble(parts[3]);
                String details = parts[4];

                // Create the correct record type
                if (type.equals("Recycling")) {

                    records.add(new RecyclingRecord(
                            recordId, date, quantityKg, details));

                } else if (type.equals("Waste Reduction")) {

                    records.add(new ReductionRecord(
                            recordId, date, quantityKg, details));

                } else {
                    throw new IOException("Unknown record type.");
                }
            }
        } catch (NumberFormatException e) {
            throw new IOException("Invalid number in file.", e);
        }

        return records;
    }
      
}
