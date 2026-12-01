/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communitygreenevents;

/**
 *
 * @author bunty
 */
public class EventRegistration {
    
    // Declaring our Data Members
    private String participantName;
    private String emailAddress;
    private int eventId;
    
    // Constructor
    public EventRegistration(String participantName, String emailAddress, int eventId){
        this.participantName = participantName;
        this.emailAddress = emailAddress;
        this.eventId = eventId;
    }
    
    // Getters
    public String getParticipantName(){
        return participantName;
    }
    
    public String getEmailAddress(){
        return emailAddress;
    }
    
    public int getEventId(){
        return eventId;
    }
    
    // Setters
    public void setParticipantName(String participantName){
        this.participantName = participantName;
    }
    
    public void setEmailAddress(String emailAddress){
        this.emailAddress = emailAddress;
    }
    
    public void setEventId(int eventId){
        this.eventId = eventId;
    }
}
