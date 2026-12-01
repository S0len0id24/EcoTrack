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
    // Recycling specific attribute (Encapsulation like private)
    private String materialType;

    // Initialise common attributes using the parent constructor
    // and store the material type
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
    
    // Implement abstract methods from the parent class (WasteRecord)
    
    // Return the record type to identify recycling records
    @Override
    public String getRecordType() {
        return "Recycling";
    }

    // Return the specific material used in a recycling record
    @Override
    public String getDetails() {
        return materialType;
    }
}
