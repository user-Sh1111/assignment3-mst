package algorithms;

import graph.Graph;
import graph.Edge;
import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MSTTest {

    @Test
    public void testPrimAndKruskalProduceSameCost() {
        Graph graph = new Graph();
        graph.addNode("A");
        graph.addNode("B");
        graph.addNode("C");
        graph.addNode("D");

        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addEdge("C", "D", 3);
        graph.addEdge("A", "D", 4);
        graph.addEdge("B", "D", 5);

        PerformanceTracker primTracker = new PerformanceTracker();
        PerformanceTracker kruskalTracker = new PerformanceTracker();

        PrimAlgorithm prim = new PrimAlgorithm(primTracker);
        KruskalAlgorithm kruskal = new KruskalAlgorithm(kruskalTracker);

        List<Edge> primMST = prim.run(graph);
        List<Edge> kruskalMST = kruskal.run(graph);

        int primCost = prim.getTotalCost(primMST);
        int kruskalCost = kruskal.getTotalCost(kruskalMST);

        assertEquals(primCost, kruskalCost, "MST total cost should match");

        assertEquals(graph.getVertices().size() - 1, primMST.size(), "MST must have V-1 edges");
        assertEquals(graph.getVertices().size() - 1, kruskalMST.size(), "MST must have V-1 edges");
        
        assertTrue(primCost > 0);
        assertTrue(kruskalCost > 0);
    }
}
