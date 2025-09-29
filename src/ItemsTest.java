import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class tests the functionality of the Items class, ensuring the correct values for food, gifts, and melatonin items.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2023-03-24
 * @description Tests for the Items functionality.
 */

public class ItemsTest {

    @Test
    public void testFoodValueIsCorrect() {
        Items items = new Items();
        assertEquals(5, items.getFoodValue("Treat"));
        assertEquals(25, items.getFoodValue("Pet Food"));
    }

    @Test
    public void testGiftValueIsCorrect() {
        Items items = new Items();
        assertEquals(10, items.getGiftValue("Ball"));
    }

    @Test
    public void testMelatoninValue() {
        Items items = new Items();
        assertEquals(15, items.getMelatoninValue("Simple Melatonin"));
        assertEquals(45, items.getMelatoninValue("Strong Melatonin"));
    }
}
