import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class tests the functionality of feeding a pet and ensuring its fullness is updated correctly.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2025-03-28
 * @description Tests for the FeedItemUpdatesFullness functionality.
 */

public class FeedItemUpdatesFullnessTest {
    // This class tests the functionality of feeding a pet and updating its fullness
    private Pet1 pet;
    private Items items;

    @BeforeEach
    // This method is called before each test to set up the initial state
    public void setup() {
        pet = new Pet1("TestPet", "test.png", 70, 100, 100, 100, 100, 1, 0);
        // Initialize the pet with a name, image, and initial stats
        items = new Items();
    }

    @Test
    // This test checks if the fullness of the pet increases when fed
    public void testFeedIncreasesFullness() {
        String food = "Treat";
        int initialFullness = pet.getFullness();
        int foodValue = items.getFoodValue(food);
        // Get the value of the food item
        pet.setFullness(initialFullness - foodValue); // make room for increase
        pet.feed(food);
        // Feed the pet with the food item
        assertEquals(initialFullness, pet.getFullness(), "Fullness should increase by the value of the food item.");
    }
}
