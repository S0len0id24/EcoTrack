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

//concrete child class of WasteRecord
public class ReductionRecord extends WasteRecord{
    // Reduction specific attribute(Encapsulation like private)
    private String reductionMethod;

    // Initialise common attributes using the parent constructor
    // and store the reduction method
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
    
    //Implement abstract methods from parent lcass (Waste Record)
    // Return the record type to identify reduction records
    @Override
    public String getRecordType() {
        return "Waste Reduction";
    }

    // Return the specific details of a reduction record
    @Override
    public String getDetails() {
        return reductionMethod;
    }
    
}
