/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communitygreenevents;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author bunty
 */
public class EventFileManager {
    
    private final String EVENTS_FILE = "events.txt";
    private final String REGISTRATIONS_FILE = "registrations.txt";
    
    public void saveEvents(EventManager eventManager){
        try{
            FileWriter writer = new FileWriter(EVENTS_FILE);
            
            for(GreenEvent event : eventManager.getEvents()){
                if(event instanceof CleanupEvent){
                    CleanupEvent cleanup = (CleanupEvent) event;
                    writer.write("Cleanup" + "|" + event.getEventId() + "|" + event.getEventName() + "|" + event.getDate() + "|" + event.getLocation() + "|" + event.getMaxParticipants() + "|" + cleanup.getAreaType() + "\n");                
                }else if(event instanceof TreePlantingEvent){
                    TreePlantingEvent planting = (TreePlantingEvent) event;
                    writer.write("Tree Planting" + "|" + event.getEventId() + "|" + event.getEventName() + "|" + event.getDate() + "|" + event.getLocation() + "|" + event.getMaxParticipants() + "|" + planting.getPlannedTrees() + "\n");                
                }
            }
            writer.close();
        }catch(IOException e){
            System.out.println("Error saving events: " + e.getMessage());
        }
    }
    
    public void saveRegistrations(EventManager eventManager){
        try{
            FileWriter writer = new FileWriter(REGISTRATIONS_FILE);
            
            for(EventRegistration registration : eventManager.getRegistrations()){
                writer.write(registration.getParticipantName() + "|" + registration.getEmailAddress() + "|" + registration.getEventId() + "\n");
            }
            writer.close();
        }catch(IOException e){
            System.out.println("Error saving the registrations: " + e.getMessage());
        }
    }
    
   public void loadEvents(EventManager eventManager){
       try{
           Scanner scanner = new Scanner(new File(EVENTS_FILE));
           
           while(scanner.hasNextLine()){
               String line = scanner.nextLine();
               String[] data = line.split("\\|");
               
               int eventId = Integer.parseInt(data[1]);
               String eventName = data[2];
               String date = data[3];
               String location = data[4];
               int maxParticipants = Integer.parseInt(data[5]);
               
               if(data[0].equals("Cleanup")){
                   String areaType = data[6];
                   CleanupEvent event = new CleanupEvent(eventId, eventName, date, location, maxParticipants, areaType);
                   eventManager.addEvent(event);
               }else if(data[0].equals("Tree Planting")){
                   int plannedTrees = Integer.parseInt(data[6]);
                   
                   TreePlantingEvent event = new TreePlantingEvent(eventId, eventName, date, location, maxParticipants, plannedTrees);
                   eventManager.addEvent(event);
               }  
           }
           scanner.close();
       }catch(IOException e){
           System.out.println("There was en error loading the events: " + e.getMessage());
       }
   }
   
   public void loadRegistrations(EventManager eventManager){
       try{
           Scanner scanner = new Scanner(new File(REGISTRATIONS_FILE));
           
           while(scanner.hasNextLine()){
               String line = scanner.nextLine();
               String[] data = line.split("\\|");
               String participantName = data[0];
               String emailAddress = data[1];
               int eventId = Integer.parseInt(data[2]);
               
               EventRegistration registration = new EventRegistration(participantName, emailAddress, eventId);
               
               eventManager.addRegistration(registration);
           }
           scanner.close();
       }catch(IOException e){
           System.out.println("Error loading registrations: " + e.getMessage());
       }
   }
}
