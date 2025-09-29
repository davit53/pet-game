
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class tests the functionality of the Pet1 class, ensuring the pet's fullness and health are correctly modified through feeding and exercise.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2023-04-30
 * @description Tests for the Pet1 functionality.
 */

 public class Pet1Test {

    @Test
    public void testFeedIncreasesFullness() {
        Pet1 pet = new Pet1("Achiatchi", "pet1.png", 70, 100, 100, 100, 100, 1, 0);
        int originalFullness = pet.getFullness(); // should be 100
        pet.setFullness(50);
        pet.feed("Treat"); // Treat = 5
        assertTrue(pet.getFullness() > 50);
    }

    @Test
    public void testExerciseReducesSleepAndIncreasesHealth() {
        Pet1 pet = new Pet1("Achiatchi", "pet1.png", 70, 100, 100, 100, 100, 1, 0);
        pet.setSleep(80);
        pet.setFullness(80);
        pet.setHealth(60);

        int initSleep = pet.getSleep();
        int initHealth = pet.getHealth();

        pet.exercise();

        assertTrue(pet.getSleep() < initSleep);
        assertTrue(pet.getHealth() > initHealth);
    }
}