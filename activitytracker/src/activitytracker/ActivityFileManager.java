
package activitytracker;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ActivityFileManager {

    private static final String FILE_NAME = "activities.txt";

    // Save all activities to the text file
    public void saveActivities(ActivityManager manager) {

        try {

            PrintWriter writer = new PrintWriter(
                    new FileWriter(FILE_NAME));

            for (int i = 0; i < manager.getActions().size(); i++) {

                SustainableAction action = manager.getActions().get(i);

                if (action instanceof TransportAction) {

                    TransportAction transport = (TransportAction) action;

                    writer.println("TRANSPORT,"
                            + action.getActionId() + ","
                            + action.getDate() + ","
                            + action.getDescription() + ","
                            + transport.getTransportType() + ","
                            + transport.getDistanceKm());

                } else if (action instanceof EnergySavingAction) {

                    EnergySavingAction energy = (EnergySavingAction) action;

                    writer.println("ENERGY,"
                            + action.getActionId() + ","
                            + action.getDate() + ","
                            + action.getDescription() + ","
                            + energy.getActivityType() + ","
                            + energy.getHoursSaved());
                }
            }

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving activities: " + e.getMessage());

        }
    }

    // Load activities from the text file
    public void loadActivities(ActivityManager manager) {

        try {

            BufferedReader reader = new BufferedReader(
                    new FileReader(FILE_NAME));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[1]);
                String date = data[2];
                String description = data[3];

                if (data[0].equals("TRANSPORT")) {

                    TransportAction action = new TransportAction(
                            id, date, description,
                            data[4], Double.parseDouble(data[5]));

                    manager.addAction(action);

                } else if (data[0].equals("ENERGY")) {

                    EnergySavingAction action = new EnergySavingAction(
                            id, date, description,
                            data[4], Double.parseDouble(data[5]));

                    manager.addAction(action);
                }
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("No previous activity file found.");

        }
    }
}
