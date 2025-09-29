import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class tests the functionality of giving a gift to a pet and ensuring its happiness is updated correctly.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2025-03-31
 * @description Tests for the GiftItemUpdatesHappiness functionality.
 */

public class GiftItemUpdatesHappinessTest {
    private Pet3 pet;
    private Items items;

    @BeforeEach
    /**
     * Sets up the test environment by creating a new Pet3 instance and an Items instance.
     */
    public void setup() {
        // Initialize a new pet and items for each test
        pet = new Pet3("TestPet", "test.png", 130, 80, 70, 100, 100, 3, 0);
        items = new Items();
    }

    @Test
    /**
     * Tests that giving a gift to the pet increases its happiness.
     * The test checks if the happiness value is updated correctly after giving a gift.
     */
    public void testGiveGiftIncreasesHappiness() {
        String gift = "Ball";
        int giftValue = items.getGiftValue(gift);
        // Set initial happiness to a known value
        pet.setHappiness(50);
        pet.giveGift(gift);
        // Check if the happiness increased by the gift value
        assertEquals(50 + giftValue, pet.getHappiness(), "Happiness should increase by the gift value.");
    }
}
