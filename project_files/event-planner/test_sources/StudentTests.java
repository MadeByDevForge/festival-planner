import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

/**
 * Add your own focused tests here (or create additional test classes).
 * The examples below are deliberately incomplete.
 */
public class StudentTests {

    @Test
    void exampleHeightTestToComplete() {
        EventTree tree = new EventTree();
        // TODO Task 2: add events and replace this placeholder with a meaningful assertion.
        assertEquals(0, tree.height());
    }

    @Test
    void sortingTestsToComplete() {
        // TODO Task 5: test normal ordering and ties in start time/audience/title.
        assertTrue(true);
    }
    @Test
    void workshopPreservesEventDetails() {
        LocalDateTime start = LocalDateTime.of(2026, 7, 18, 10, 0);
        Workshop workshop = new Workshop("W1", "Pottery", start, 45, 20, "Craft Tent", "Alex");

        assertEquals(20, workshop.getExpectedAudience());
        assertEquals(start.plusMinutes(45), workshop.getEndTime());
        assertEquals("Alex", workshop.getFacilitator());
        assertEquals("10:00 Pottery (workshop with Alex, Craft Tent)",
                workshop.toString());
    }

    @Test
    void performancePreservesEventDetails() {
        LocalDateTime start = LocalDateTime.of(2026, 7, 18, 12, 0);
        Performance performance = new Performance("P1", "Amber Sky", start, 30, 120, "Main Stage", "Test Artist");

        assertEquals(120, performance.getExpectedAudience());
        assertEquals(start.plusMinutes(30), performance.getEndTime());
        assertEquals("Test Artist", performance.getArtist());
        assertEquals("12:00 Amber Sky (performance with Test Artist, Main Stage)",
                performance.toString());
    }
}
