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

// Abstract parent class - cannot create objects directly
public abstract class WasteRecord {
    
    //Encapsulation : common attributes
    private int recordId;
    private String date;
    private double quantityKg;
    
    // Constructor called by child classes using super()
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
    
    // Abstract methods implemented by the child classes
    public abstract String getRecordType();

    public abstract String getDetails();
    
}
