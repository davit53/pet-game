import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

/**
 * @author Gabriel Rovis-Palmer
 * @date March 27, 2025
 * @description This class will implement the loading to and saving from csv files
 */

public class loadSave{

    /**
     * The method implements the load game feature
     */
    public static HashMap<String,String> loadGame(String filename){
        String seperater = ",";  
        HashMap<String, String> petStats = new HashMap<>();

        //create a new buffered reader and string arrays for the keys and values
        try (BufferedReader br =new BufferedReader(new FileReader(filename))) {
            String line;
            String[] keys = null;
            String[] values = null;

            //if the line isn't null, fill the keys array with all the keys, seperated by commans
            if ((line =br.readLine()) != null) {
                keys = line.split(seperater);
            }

            //if the line isnt null, fill the values array with all the keys
            if ((line = br.readLine()) != null) {
                values = line.split(seperater);
            }

            //Load all key-value pairs into the hashmap
            if (keys !=null && values != null) {
                for (int i =0;i < 9;i++) {
                    petStats.put(keys[i],values[i]);
                }
            }
        } catch (IOException e) {
        }
        return petStats;
    }


    /*
     * This method will implement the save game feature
     */
    public static void saveGame(Pet pet, String filename) {
        //create a new buffered reader and keys array with the standard header values
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            String[] keys = {"petName", "petFullness","petSleep", "petHappiness", "petSpecialStat", "petHealth","petImage", "petType", "gameScore"};

            //For every key in the keys array, add it to a new string (header) with commas where they need to be
            StringBuilder header = new StringBuilder();
            for (String key : keys) {
                header.append(key).append(",");
            }

            //delete the last comma
            if (header.length() >0) {
                header.deleteCharAt(header.length()-1);
            }

            //put the header in the csv file
            writer.write(header.toString());
            writer.newLine();
    
            //append all vaues to the 'values' string with the commas
            StringBuilder values = new StringBuilder();
            values.append(pet.getName()).append(",");
            values.append(pet.getFullness()).append(",");
            values.append(pet.getSleep()).append(",");
            values.append(pet.getHappiness()).append(",");
            values.append(pet.getSpecialStat()).append(",");
            values.append(pet.getHealth()).append(",");
            values.append(pet.getSprite()).append(",");
            values.append(pet.getType()).append(',');
            values.append(pet.getScore());

            //write the values string to the csv file
            writer.write(values.toString());
            writer.newLine();
    
        } catch (IOException e) {
            System.out.println("Error writing");
        }
    }

}

