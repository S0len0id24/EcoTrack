/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wasterecyclingmanager;

/**
 *
 * @author khantsithuhein
 * Stores and manages recycling and waste reduction records.
 */

import java.io.IOException;
import java.util.ArrayList;

public class WasteManager implements RecordOperations {
    
    //For Add Record GUI
    
    // List to store all waste records
    private ArrayList<WasteRecord> records;
    
    // Used to save and load records
    private WasteFileManager fileManager = new WasteFileManager();

    // Create an empty list
    public WasteManager() {
        records = new ArrayList<>();
    }
    
    // Add a new record to the list
    @Override
    public boolean addRecord(WasteRecord record) {

        // Check if the record ID already exists
        for (WasteRecord r : records) {
            if (r.getRecordId() == record.getRecordId()) {
                return false;
            }
        }

        // Add the record if the ID is new
        records.add(record);
        return true;
    }
    
    // Get all saved records
    @Override
    public ArrayList<WasteRecord> getRecords() {
        return new ArrayList<>(records);
    }
    
    // Find a record by its ID
    @Override
    public WasteRecord searchRecord(int recordId) {

        // Check each record in the list
        for (WasteRecord r : records) {

            if (r.getRecordId() == recordId) {
                return r;
            }
        }

        // Return null if no record is found
        return null;
    }
    
    // Delete a record by its ID
    @Override
    public boolean deleteRecord(int recordId) {

        // Find the record first
        WasteRecord record = searchRecord(recordId);

        // Delete the record if found
        if (record != null) {
            records.remove(record);
            return true;
        }

        // Return false if the record is not found
        return false;
    }
    
    
    // For Statistics GUI
    
    // Calculate total recycled waste in kg
    public double getTotalRecycled() {

        double total = 0;

        for (WasteRecord r : records) {
            if (r.getRecordType().equals("Recycling")) {
                total += r.getQuantityKg();
            }
        }

        return total;
    }
    
    // Calculate total reduced waste in kg
    public double getTotalReduced() {

        double total = 0;

        for (WasteRecord r : records) {
            if (r.getRecordType().equals("Waste Reduction")) {
                total += r.getQuantityKg();
            }
        }

        return total;
    }
    
    
    // For File Handling

    // Save records to the text file
    public void saveToFile() throws IOException {
        fileManager.saveRecords(records);
    }

    // Load records from the text file
    public void loadFromFile() throws IOException {
        records = fileManager.loadRecords();
    }
}
