import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


/**
 * This class tests the functionality of special item restrictions based on pet types, ensuring that each pet type can only take specific items.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2025-03-31
 * @description Tests for special item restrictions based on pet types.
 */

public class SpecialItemsPetTypeRestrictionTest {

    @Test
    public void testPet1CanTakeMedicine() {
        Pet1 pet = new Pet1("Pet1", "p1.png", 70, 100, 100, 100, 100, 1, 0);
        pet.setSpecialStat(50);
        pet.giveMed("Simple Medicine");

        assertTrue(pet.getSpecialStat() > 50, "Pet1's special stat should increase.");
    }

    @Test
    public void testPet2TakesInsulin() {
        Pet2 pet = new Pet2("Pet2", "p2.png", 100, 50, 130, 100, 80, 2, 0);
        pet.setSpecialStat(30);
        pet.giveInsulin("Simple Insulin");

        assertTrue(pet.getSpecialStat() > 30, "Pet2 should be able to take insulin.");
    }

    @Test
    public void testPet3TakesMelatonin() {
        Pet3 pet = new Pet3("Pet3", "p3.png", 130, 80, 70, 100, 100, 3, 0);
        pet.setSpecialStat(60);
        pet.giveMelatonin("Simple Melatonin");

        assertTrue(pet.getSpecialStat() > 60, "Pet3 should be able to take melatonin.");
    }
}

