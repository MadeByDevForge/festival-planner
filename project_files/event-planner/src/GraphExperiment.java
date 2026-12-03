public class GraphExperiment {
    public static void main(String[] args) {
        investigate("Graph A", GraphData.graphA(), "Entrance", "Acoustic Stage", true);
        investigate("Graph B", GraphData.graphB(), "Entrance", "Acoustic Stage", true);
        investigate("Graph B", GraphData.graphB(), "Entrance", "Workshop", true);

        // Replace this with your student ID number specified in the assessment instructions.
        long seed = 3515350;
        SiteGraph generated = GraphData.generatedGraph(seed);
        investigate("Generated graph (seed " + seed + ")", generated, "L0", "L17", true);

        // Run iterative DFS on Graph A to compare with the recursive hand trace.
        SearchResult workshopDfs = GraphData.graphA()
                .depthFirstSearch("Entrance", "Workshop");
        System.out.println("Graph A Workshop visit order: " + workshopDfs.visitedOrder());
        System.out.println("Graph A Workshop route: " + workshopDfs.route());
    }

    private static void investigate(String name, SiteGraph graph,
                                    String start, String goal, boolean visualise) {
        SearchResult bfs = graph.breadthFirstSearch(start, goal);
        SearchResult dfs = graph.depthFirstSearch(start, goal);
        String label = name + ": " + start + " -> " + goal;

        System.out.printf("%n%s%n", label);
        print("BFS", bfs);
        print("DFS", dfs);

        if (visualise) {
            GraphVisualiser.show(graph, bfs, label + " - BFS");
            GraphVisualiser.show(graph, dfs, label + " - DFS");
        }
    }

    private static void print(String algorithm, SearchResult result) {
        System.out.printf("%-4s route=%s, edges=%d, vertices visited=%d, max frontier=%d%n",
                algorithm, result.route(), result.routeLengthInEdges(), result.verticesVisited(), result.maxFrontier());
    }
}
