import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TreeExperiment {
    public static void main(String[] args) {
        runExperiment("Ordering A - chronological", EventData.chronological());
        runExperiment("Ordering B", EventData.orderingB());
        runExperiment("Ordering C", EventData.orderingC());

        // Small examples of the supplied operations. You may adapt this code for your experiment.
        EventTree demo = buildTree(EventData.orderingC());
        FestivalEvent extra = new Performance("X1", "Late Addition",
                EventData.chronological().getFirst().getStartTime().plusMinutes(15),
                30, 80, "Acoustic Stage", "Guest Artist");
        demo.add(extra);
        demo.remove(extra);
    }

    private static EventTree buildTree(List<FestivalEvent> events) {
        EventTree tree = new EventTree();
        for (FestivalEvent event : events) tree.add(event);
        return tree;
    }

    private static void runExperiment(String label, List<FestivalEvent> events) {
        EventTree tree = buildTree(events);
        System.out.println("\n=== " + label + " ===");
        System.out.println("Size: " + tree.size());
        System.out.println("Height: " + tree.height());
        System.out.println(tree.sideways());

        LocalDate festivalDate = events.getFirst().getStartTime().toLocalDate();

        printSearch(tree, festivalDate.atTime(10, 0), "Amber Sky");
        printSearch(tree, festivalDate.atTime(13, 30), "Harbour");
        printSearch(tree, festivalDate.atTime(17, 0), "Open Water");
        printSearch(tree, festivalDate.atTime(17, 15), "Not Scheduled");
    }

        private static void printSearch(EventTree tree, LocalDateTime startTime, String title) {
            EventTree.SearchResult result = tree.find(startTime, title);
            System.out.println("Search for " + title + " at " + startTime.toLocalTime() +
                    ": found = " + (result.event() != null) +
                    ", nodes visited = " + result.nodesVisited());
        }
}
