package algorithms;

import graph.Graph;
import graph.Edge;
import metrics.PerformanceTracker;
import java.util.*;

public class PrimAlgorithm {
    private final PerformanceTracker tracker;

    public PrimAlgorithm(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public List<Edge> run(Graph graph) {
        tracker.reset();
        tracker.start();

        List<Edge> mstEdges = new ArrayList<>();
        Set<String> visited = new HashSet<>();

        String start = graph.getVertices().iterator().next();
        visited.add(start);

        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(Edge::getWeight));
        pq.addAll(graph.getEdgesFrom(start));

        while (!pq.isEmpty() && visited.size() < graph.getVertices().size()) {
            Edge edge = pq.poll();
            tracker.incOps();

            String nextNode = !visited.contains(edge.getFrom()) ? edge.getFrom() : edge.getTo();
            if (visited.contains(nextNode)) continue;

            mstEdges.add(edge);
            visited.add(nextNode);
            pq.addAll(graph.getEdgesFrom(nextNode));
        }

        tracker.stop();
        return mstEdges;
    }

    public int getTotalCost(List<Edge> mstEdges) {
        int total = 0;
        for (Edge e : mstEdges) total += e.getWeight();
        return total;
    }
}
