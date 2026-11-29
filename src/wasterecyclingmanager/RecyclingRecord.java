/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wasterecyclingmanager;

/**
 *
 * @author khantsithuhein
 * Child class for recycling records and link to parent WasteRecord.java.
 * Stores recyclable material information.
 */

public class RecyclingRecord extends WasteRecord {
    // Recycling specific attribute
    private String materialType;

    // Constructor
    public RecyclingRecord(int recordId, String date, double quantityKg, String materialType) {
        super(recordId, date, quantityKg);
        this.materialType = materialType;
    }

    // Getter
    public String getMaterialType() {
        return materialType;
    }

    // Setter
    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }
    
    // Override methods for recycling records
    //These two are written regarding to ViewRecordsGUI.
    @Override
    public String getRecordType() {
        return "Recycling";
    }

    @Override
    public String getDetails() {
        return materialType;
    }
    
    
    
}
