import java.util.List;

public record SearchResult(List<String> route, List<String> visitedOrder, int maxFrontier) {
    // Preserve the original constructor. Zero indicates no frontier measurement was supplied.
    public SearchResult(List<String> route, List<String> visitedOrder) {
        this(route, visitedOrder, 0);
    }
    public boolean found() {
        return !route.isEmpty();
    }

    public int routeLengthInEdges() {
        return route.isEmpty() ? -1 : route.size() - 1;
    }

    public int verticesVisited() {
        return visitedOrder.size();
    }
}
