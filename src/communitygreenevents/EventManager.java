/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communitygreenevents;

/**
 *
 * @author bunty
 */
// Importing an ArrayList Method
import java.util.ArrayList;

public class EventManager {
    
    // Declaring Data Members
    private ArrayList<GreenEvent> events;
    private ArrayList<EventRegistration> registrations;
    
    // Constructor
    public EventManager(){
        this.events = new ArrayList<>();
        this.registrations = new ArrayList<>();
    }
    
    // Add Event Method
    public void addEvent(GreenEvent event){
        events.add(event);
    }
    
    // Add Registration Method
    public void addRegistration(EventRegistration registration){
        registrations.add(registration);
    }
    
    // Search Registration Method
    public EventRegistration searchRegistration(String emailAddress, int eventId){
        for(EventRegistration registration : registrations){
            if(registration.getEmailAddress().equals(emailAddress) && registration.getEventId() == eventId){
                return registration;
            }
        }
        return null;
    }
    
    // Withdraw Registration Method
    public boolean withdrawRegistration(String emailAddress, int eventId){
        EventRegistration registration = searchRegistration(emailAddress, eventId);
        if(registration != null){
            registrations.remove(registration);
            return true;
        }
        return false;
    }
    
    // Count Event Registrations Method
    public int countRegistrations(int eventId){
        int count = 0;
        for(EventRegistration registration : registrations){
            if(registration.getEventId() == eventId){
                count++;
            }
        }
        return count;
    }
    
    // Check Event Availability Method
    public boolean hasAvailableSpaces(int eventId){
        GreenEvent event = searchEvent(eventId);
        if(event == null){
            return false;
        }
        return countRegistrations(eventId) < event.getMaxParticipants();
    }
    
    // Display All Events Method
    public void displayEvents(){
        for (GreenEvent event: events){
            System.out.println(event.displayDetails());
        }
    }
   
    // Search Event by ID Method
    public GreenEvent searchEvent(int eventId){
        for (GreenEvent event: events){
            if (event.getEventId()== eventId){
                return event;
            } 
        }
        
        return null;
    }
    
    // Deleting and Event by ID Method
    public boolean deleteEvent(int eventId){
        GreenEvent event = searchEvent(eventId);
        
        if(event != null){
            return events.remove(event);
        }
        
        return false;
    }
    
    // Get all Event Method
    public ArrayList<GreenEvent> getEvents(){
        return events;
    }
    
    public ArrayList<EventRegistration> getRegistrations(){
        return registrations;
    }
}
