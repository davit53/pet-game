import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class tests the functionality of special stat updates for different pets, ensuring the special stats are correctly modified.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2025-04-01
 * @description Tests for the Pet special stat functionality.
 */

public class PetSpecialStatsTest {

    @Test
    public void testPet2GiveInsulin() {
        Pet2 pet2 = new Pet2("Anotchi", "img.png", 100, 50, 130, 100, 80, 2, 0);
        pet2.setSpecialStat(60);
        pet2.giveInsulin("Simple Insulin");
        assertTrue(pet2.getSpecialStat() > 60);
    }

    @Test
    public void testPet3GiveMelatonin() {
        Pet3 pet3 = new Pet3("Ginjirotchi", "img.png", 130, 80, 70, 100, 100, 3, 0);
        pet3.setSpecialStat(50);
        pet3.giveMelatonin("Strong Melatonin");
        assertTrue(pet3.getSpecialStat() > 50);
    }
}
