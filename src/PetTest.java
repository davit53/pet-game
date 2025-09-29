
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// import pet.Pet; // Add the statement for the Pet class.

/**
 * This class tests clamping logic and state transitions in the Pet class.
 * It uses a stub subclass of Pet called TestPet for testing.
 * 
 * @author Yvonne
 * @date 2025-03-24
 * @description Tests for the Pet class functionality.
 */

 public class PetTest {

    /**
     * Stub Pet subclass for testing.
     */
    private class TestPet extends Pet {
        public TestPet() {
            super("TestPet", "test.png", 100, 100, 100, 100, 100, 1, 0);
        }

        public void feed(String food) {}
        public void giveGift(String gift) {}
        public void visitVet() {}
        public void play() {}
        public void exercise() {}
    }

    @Test
    public void testHealthClamping() {
        TestPet pet = new TestPet(); // over max
        pet.setHealth(150);
        assertEquals(100, pet.getHealth());

        pet.setHealth(-10); // under 0
        assertEquals(0, pet.getHealth());
    }

    @Test
    public void testHappinessClamping() {
        TestPet pet = new TestPet();
        pet.setHappiness(999);
        assertEquals(100, pet.getHappiness());

        pet.setHappiness(-1);
        assertEquals(0, pet.getHappiness());
    }

    @Test
    public void testSpecialStatClamping() {
        TestPet pet = new TestPet();
        pet.setSpecialStat(101);
        assertEquals(100, pet.getSpecialStat());

        pet.setSpecialStat(-5);
        assertEquals(0, pet.getSpecialStat());
    }

    @Test
    public void testSleepClamping() {
        TestPet pet = new TestPet();
        pet.setSleep(150);
        assertEquals(100, pet.getSleep());

        pet.setSleep(-1);
        assertEquals(0, pet.getSleep());
    }
    
    @Test
    public void testUpdateStateToDead() {
        TestPet pet = new TestPet();
        pet.setHealth(0);
        pet.updateState();
        assertTrue(pet.isDead());
    }

    @Test
    public void testUpdateStateToAngry() {
        TestPet pet = new TestPet();
        pet.setHappiness(0);
        pet.updateState();
        assertTrue(pet.isAngry());
    }

    @Test
    public void testUpdateStateToHungry() {
        TestPet pet = new TestPet();
        pet.setFullness(0);
        pet.updateState();
        assertTrue(pet.isHungry());
    }

    @Test
    public void testUpdateStateToSleeping() {
        TestPet pet = new TestPet();
        pet.setSleep(0);
        pet.updateState();
        assertTrue(pet.isSleeping());
    }
}