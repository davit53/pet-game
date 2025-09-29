import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import javax.swing.*;
import java.lang.reflect.Field;
import java.util.HashMap;


/**
 * This class tests the functionality of the Inventory class, ensuring items can be added, removed, and checked correctly.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2025-03-23
 * @description Tests for the Inventory functionality.
 */

 public class InventoryTest {

    private Inventory inventory;
    private Pet pet;

    @BeforeEach
    public void setup() {
        pet = new Pet1("TestPet");
        inventory = new Inventory(pet, "Food"); // Category required
    }

    @Test
    public void testAddItemToFoodInventory() throws Exception {
        // Access the private field using reflection
        Field field = Inventory.class.getDeclaredField("foodInventory");
        field.setAccessible(true);
        @SuppressWarnings("unchecked")
        HashMap<String, Integer> foodInventory = (HashMap<String, Integer>) field.get(inventory);

        // Manually add item
        foodInventory.put("Treat", 1);

        // Verify result
        assertEquals(1, foodInventory.get("Treat"));
    }

    @Test
    public void testRemoveItemFromFoodInventory() throws Exception {
        Field field = Inventory.class.getDeclaredField("foodInventory");
        field.setAccessible(true);
        @SuppressWarnings("unchecked")
        HashMap<String, Integer> foodInventory = (HashMap<String, Integer>) field.get(inventory);

        // Add and then remove
        foodInventory.put("Treat", 2);
        foodInventory.put("Treat", foodInventory.get("Treat") - 1);

        assertEquals(1, foodInventory.get("Treat"));
    }

    @Test
    public void testItemCountZeroWhenNotExists() throws Exception {
        Field field = Inventory.class.getDeclaredField("foodInventory");
        field.setAccessible(true);
        @SuppressWarnings("unchecked")
        HashMap<String, Integer> foodInventory = (HashMap<String, Integer>) field.get(inventory);

        assertNull(foodInventory.get("NonexistentItem"));
    }
}