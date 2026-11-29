/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wasterecyclingmanager;

/**
 *
 * @author khantsithuhein
 * Child class for waste reduction records.
 * Stores the method used to reduce waste.
 */

public class ReductionRecord extends WasteRecord{
    // Reduction specific attribute
    private String reductionMethod;

    // Constructor
    public ReductionRecord(int recordId, String date, double quantityKg, String reductionMethod) {
        super(recordId, date, quantityKg);
        this.reductionMethod = reductionMethod;
    }

    // Getter
    public String getReductionMethod() {
        return reductionMethod;
    }

    // Setter
    public void setReductionMethod(String reductionMethod) {
        this.reductionMethod = reductionMethod;
    }
    
    // Override methods for waste reduction records
    //These two are written regarding to ViewRecordsGUI.
    @Override
    public String getRecordType() {
        return "Waste Reduction";
    }

    @Override
    public String getDetails() {
        return reductionMethod;
    }
    
}
