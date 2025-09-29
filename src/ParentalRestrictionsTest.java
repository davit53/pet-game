import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalTime;

/**
 * This class tests the functionality of the ParentalRestrictions class, ensuring settings can be loaded from an existing file correctly.
 * It uses JUnit 5 for testing.
 * 
 * @author Yvonne
 * @date 2025-04-03
 * @description Tests for the ParentalRestrictions functionality.
 */


public class ParentalRestrictionsTest {
    // Path to the file used for testing
    private static final String FILE_PATH = "src/csvFiles/parentalRestrictions.txt";

    @BeforeEach
    public void setUp() throws IOException {
        Files.deleteIfExists(Paths.get(FILE_PATH));
    }

    @Test
    public void testLoadFromExistingFile() {
        parentalRestrictions pr = new parentalRestrictions();
        pr.loadSettings();  

        assertEquals(LocalTime.of(10, 0), pr.getStartTime());
        assertEquals(LocalTime.of(20, 0), pr.getEndTime());
        assertFalse(pr.isEnabled());
    }

    @AfterEach

    public void tearDown() throws IOException {
        Files.deleteIfExists(Paths.get(FILE_PATH));
    }
}
