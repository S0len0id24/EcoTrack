/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wasterecyclingmanager;

/**
 *
 * @author khantsithuhein
 * Parent class for Recycling and Waste Reduction records.
 * Stores common attributes shared by both record types.
 */

public class WasteRecord {
    
    //common attributes
    private int recordId;
    private String date;
    private double quantityKg;
    
    // Constructor 
    public WasteRecord(int recordId, String date, double quantityKg) {
        this.recordId = recordId;
        this.date = date;
        this.quantityKg = quantityKg;
    }
    
    //getters and setters

    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getQuantityKg() {
        return quantityKg;
    }

    public void setQuantityKg(double quantityKg) {
        this.quantityKg = quantityKg;
    }
    
    // Common methods to be overridden by child classes
    public String getRecordType() {
        return "Waste Record";
    }

    public String getDetails() {
        return "";
    }
    
    
    
}
