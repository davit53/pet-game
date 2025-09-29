import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class tests the functionality of the Pet's angry state, ensuring the pet becomes angry when happiness is zero and not angry when happiness is above zero.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2025-03-20
 * @description Tests for the Pet angry state functionality.
 */

public class PetAngryStateTest {
    /**
     * This is a mock class for testing purposes, extending the Pet class.
     * It implements the abstract methods with empty bodies.
     */
    private class TestPet extends Pet {
        public TestPet() {
            super("AngryBoi", "img.png", 100, 100, 100, 100, 100, 1, 0);
        }

        public void feed(String food) {}
        public void giveGift(String gift) {}
        public void visitVet() {}
        public void play() {}
        public void exercise() {}
    }
    @Test

    public void testPetBecomesAngryWhenHappinessIsZero() {
        Pet pet = new TestPet();
        pet.setHappiness(0);       // directly set to zero
        pet.updateState();         // should trigger anger logic

        assertTrue(pet.isAngry(), "Pet should be angry when happiness is 0.");
    }

    @Test
    public void testPetNotAngryAboveZeroHappiness() {
        Pet pet = new TestPet();
        pet.setHappiness(20);
        pet.updateState();

        assertFalse(pet.isAngry(), "Pet should not be angry with happiness > 0.");
    }
}
