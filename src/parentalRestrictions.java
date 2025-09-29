import java.io.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * This class manages the parental control settings, including start time, end
 * time, and restriction status.
 * It provides methods to set, save, and load the settings.
 * 
 * @author Elvis Thai
 */
public class parentalRestrictions {

    private LocalTime startTime;
    private LocalTime endTime;
    private boolean isEnabled;
    private static final String FILE_NAME = "src/csvFiles/parentalRestrictions.txt";

    /**
     * Default constructor initializing with default values.
     */
    public parentalRestrictions() {
        this.startTime = LocalTime.of(15, 0);
        this.endTime = LocalTime.of(18, 0);
        this.isEnabled = false;
    }

    /**
     * Set the parental control restrictions.
     * 
     * @param startTime The start time for the restrictions.
     * @param endTime   The end time for the restrictions.
     * @param isEnabled The status of the restrictions (enabled or disabled).
     */
    public void setRestrictions(LocalTime startTime, LocalTime endTime, boolean isEnabled) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.isEnabled = isEnabled;
    }

    /**
     * Save the current settings (start time, end time, enabled status) to a text
     * file.
     */
    public void saveSettings() {
        //try to write all the settings to our parental restrictions file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write("startTime=" + formatLocalTime(startTime) + "\n");
            writer.write("endTime=" + formatLocalTime(endTime) + "\n");
            writer.write("enabled=" + isEnabled + "\n");
            System.out.println("Parental restrictions saved to text file.");
        } catch (IOException e) {
            //if something goes wrong catch exception and print error message
            System.err.println("Error saving parental restrictions: " + e.getMessage());
        }
    }

    /**
     * Load the parental control settings from the text file.
     */
    public void loadSettings() {
        //try to load the settings from our file to update our instance variables of this object
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("startTime=")) {
                    startTime = parseLocalTime(line.split("=")[1]);
                } else if (line.startsWith("endTime=")) {
                    endTime = parseLocalTime(line.split("=")[1]);
                } else if (line.startsWith("enabled=")) {
                    isEnabled = Boolean.parseBoolean(line.split("=")[1]);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading parental restrictions: " + e.getMessage());
        }
    }

    /**
     * Helper method to format LocalTime as HH:mm so it's always formatted when we
     * save our file
     */
    private String formatLocalTime(LocalTime time) {
        return time.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    /**
     * Helper method to parse a string to LocalTime HH:mm so we can use when we load
     * from our file
     */
    private LocalTime parseLocalTime(String timeString) {
        return LocalTime.parse(timeString, DateTimeFormatter.ofPattern("HH:mm"));
    }

    //getter methods for instance variables
    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public boolean isEnabled() {
        return isEnabled;
    }
}
