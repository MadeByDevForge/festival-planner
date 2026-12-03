import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Add your own focused tests here (or create additional test classes).
 * The examples below are deliberately incomplete.
 */
public class StudentTests {

    @Test
    void singleEventHasHeightOne() {
        EventTree tree = new EventTree();
        tree.add(new Performance("E1", "Noon Show",
                LocalDateTime.of(2026, 7, 18, 12, 0),
                30, 100, "Stage A", "Test Artist"));

        assertEquals(1, tree.height());
    }
    @Test
    void emptyTreeHasHeightZero() {
        EventTree tree = new EventTree();
        assertEquals(0, tree.height());
    }

    @Test
    void heightUsesDeeperBranch() {
        EventTree tree = new EventTree();

        tree.add(new Performance("P1", "Heavy at High Noon",
                LocalDateTime.of(2026, 7, 18, 12, 0),
                45, 160, "Main Stage", "Black Diamond Heavies"));

        tree.add(new Performance("P2", "Fuzz Days",
                LocalDateTime.of(2026, 7, 18, 10, 0),
                30, 80, "Raw Stage", "The Black Keys"));

        tree.add(new Performance("P3", "Smell the Feedback",
                LocalDateTime.of(2026, 7, 18, 9, 0),
                25, 60, "Raw Stage", "Fu Manchu"));

        tree.add(new Performance("P4", "Desert Rock Sessions",
                LocalDateTime.of(2026, 7, 18, 13, 0),
                50, 200, "Main Stage", "Queens of the Stone Age"));

        assertEquals(3, tree.height());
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

    @Test
    void findCountsNodesForHitAndMiss() {
        EventTree tree = new EventTree();
        var events = EventData.chronological();
        FestivalEvent target = events.getLast();

        tree.add(events.getFirst());
        tree.add(target);

        EventTree.SearchResult hit = tree.find(target.getStartTime(), target.getTitle());
        assertSame(target, hit.event());
        assertEquals(2, hit.nodesVisited());

        EventTree.SearchResult miss = tree.find(
                target.getStartTime().plusMinutes(15), "Not Scheduled");
        assertNull(miss.event());
        assertEquals(2, miss.nodesVisited());
    }

    @Test
    void bothSearchesStopAtStartWhenItIsTheGoal() {
        SiteGraph graph = GraphData.graphA();

        for (SearchResult result : List.of(
                graph.breadthFirstSearch("Entrance", "Entrance"),
                graph.depthFirstSearch("Entrance", "Entrance"))) {
            assertTrue(result.found());
            assertEquals(0, result.routeLengthInEdges());
            assertEquals(1, result.verticesVisited());
            assertEquals(1, result.maxFrontier());
        }
    }
}
