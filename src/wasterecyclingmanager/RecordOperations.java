/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package wasterecyclingmanager;

import java.util.ArrayList;

/**
 *
 * @author khantsithuhein
 * Methods for adding, viewing, searching and deleting records.
 */

public interface RecordOperations {

    // Save a new record
    boolean addRecord(WasteRecord record);

    // Get all saved records
    ArrayList<WasteRecord> getRecords();

    // Find a record by ID
    WasteRecord searchRecord(int recordId);

    // Delete a record by ID
    boolean deleteRecord(int recordId);

}