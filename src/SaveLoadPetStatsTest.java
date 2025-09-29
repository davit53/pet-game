/**
 * This class tests the functionality of saving and loading pet stats, ensuring the pet's stats are correctly saved to and loaded from a file.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2025-03-31
 * @description Tests for saving and loading Pet stats functionality.
 */

 import org.junit.jupiter.api.Test;
 
 import java.io.File;
 import java.util.HashMap;
 
 import static org.junit.jupiter.api.Assertions.*;
 
 public class SaveLoadPetStatsTest {
 
     @Test
     public void testSaveAndLoadPetStats() {
         Pet1 pet = new Pet1("Buddy", "buddy.png", 70, 100, 100, 100, 100, 1, 0);
         pet.setHealth(50);
         pet.setFullness(60);
         pet.setHappiness(70);
         pet.setSleep(80);
         pet.setSpecialStat(90);
 
         String fileName = "testPetSave.csv";
         loadSave.saveGame(pet, fileName);
 
         HashMap<String, String> stats = loadSave.loadGame(fileName);
 
         assertEquals("Buddy", stats.get("petName"));
         assertEquals("50", stats.get("petHealth"));
         assertEquals("60", stats.get("petFullness"));
         assertEquals("70", stats.get("petHappiness"));
         assertEquals("80", stats.get("petSleep"));
         assertEquals("90", stats.get("petSpecialStat"));
 
         // Clean up test file
         File f = new File(fileName);
         if (f.exists()) {
             f.delete();
         }
     }
 }
  