import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SortingExperiment {
    public static void main(String[] args) {
        List<FestivalEvent> chronological = EventData.chronological();

        measure("Two-event check", chronological.subList(0, 2));
        measure("Chronological", chronological);
        measure("Reverse chronological", chronological.reversed());
        measure("Ordering C", EventData.orderingC());

        // Compare sorted and shuffled inputs containing the same events at each size.
        for (int size : new int[]{200, 1000}) {
            measure(size + " sorted", EventData.generated(size));
            measure(size + " shuffled", EventData.generatedShuffled(size));
        }

        LocalDateTime discoStart = LocalDateTime.of(2026, 7, 18, 22, 0);

        // Give each Silent Disco a different ID and stage while keeping all sort keys equal.
        for (int size : new int[]{10, 20, 40}) {
            List<FestivalEvent> discos = new ArrayList<>();

            for (int i = 1; i <= size; i++) {
                discos.add(new Performance("D" + i, "Silent Disco", discoStart,
                        30, 100, "Stage " + i, "Test DJ"));
            }

            measure(size + " Silent Discos", discos);
        }
    }

    private static void measure(String label, List<FestivalEvent> input) {
        // Sort a mutable copy so the experiment leaves the original input order intact.
        List<FestivalEvent> events = new ArrayList<>(input);
        long comparisons = FestivalSorter.quickSortAndCount(events);
        System.out.println(label + ": " + comparisons + " comparisons");
    }
}