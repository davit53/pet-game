import org.junit.jupiter.api.Test;
import java.io.File;
import java.util.HashMap;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class tests the functionality of saving and loading a game state, ensuring the data is correctly persisted and retrieved.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2025-03-31
 * @description Tests for the LoadSave functionality.
 */

public class LoadSaveTest {

    @Test
    public void testSaveAndLoadRoundTrip() {
        Pet1 pet = new Pet1("Buddy", "img.png", 70, 100, 100, 100, 100, 1, 0);
        pet.setHealth(90);
        pet.setHappiness(80);
        pet.setFullness(70);
        pet.setSleep(60);
        pet.setSpecialStat(50);
        
        String file = "test_save.csv";
        loadSave.saveGame(pet, file);
        HashMap<String, String> loaded = loadSave.loadGame(file);

        assertEquals("70", loaded.get("petHealth"));
        assertEquals("70", loaded.get("petFullness"));

        new File(file).delete(); // clean up
    }
}
