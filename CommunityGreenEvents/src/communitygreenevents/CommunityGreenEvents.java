/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package communitygreenevents;

/**
 *
 * @author bunty
 */
public class CommunityGreenEvents {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        EventManager eventManager = new EventManager();
        
        GreenEventsGUI gui = new GreenEventsGUI(eventManager);
        gui.setVisible(true);
    }
    
}
