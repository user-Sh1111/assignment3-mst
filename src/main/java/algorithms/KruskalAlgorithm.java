package algorithms;

import graph.Edge;
import graph.Graph;
import metrics.PerformanceTracker;
import java.util.*;

public class KruskalAlgorithm {

    private final PerformanceTracker tracker;

    public KruskalAlgorithm(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public List<Edge> run(Graph graph) {
        tracker.reset();
        tracker.start();

        List<Edge> edges = new ArrayList<>(graph.getEdges());
        edges.sort(Comparator.comparingInt(Edge::getWeight));

        Map<String, String> parent = new HashMap<>();
        for (String v : graph.getVertices()) parent.put(v, v);

        List<Edge> mstEdges = new ArrayList<>();

        for (Edge edge : edges) {
            tracker.incOps();
            String root1 = find(parent, edge.getFrom());
            String root2 = find(parent, edge.getTo());

            if (!root1.equals(root2)) {
                mstEdges.add(edge);
                parent.put(root1, root2);
            }

            if (mstEdges.size() == graph.getVertices().size() - 1) break;
        }

        tracker.stop();
        return mstEdges;
    }

    private String find(Map<String, String> parent, String node) {
        if (!parent.get(node).equals(node))
            parent.put(node, find(parent, parent.get(node)));
        return parent.get(node);
    }

    public int getTotalCost(List<Edge> mstEdges) {
        return mstEdges.stream().mapToInt(Edge::getWeight).sum();
    }
}
