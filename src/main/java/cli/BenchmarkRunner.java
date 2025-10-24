package cli;

import algorithms.KruskalAlgorithm;
import algorithms.PrimAlgorithm;
import metrics.PerformanceTracker;
import graph.Graph;
import graph.Edge;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class BenchmarkRunner {
    public static void main(String[] args) {
        try {
            JSONObject input = new JSONObject(new JSONTokener(new FileReader("input.json")));
            JSONArray graphs = input.getJSONArray("graphs");

            JSONObject output = new JSONObject();
            JSONArray resultsArray = new JSONArray();

            for (int i = 0; i < graphs.length(); i++) {
                JSONObject gObj = graphs.getJSONObject(i);
                int id = gObj.getInt("id");
                JSONArray nodes = gObj.getJSONArray("nodes");
                JSONArray edges = gObj.getJSONArray("edges");

                Graph graph = new Graph();

                for (Object node : nodes) {
                    graph.addNode(node.toString());
                }

                for (int j = 0; j < edges.length(); j++) {
                    JSONObject e = edges.getJSONObject(j);
                    graph.addEdge(e.getString("from"), e.getString("to"), e.getInt("weight"));
                }

                JSONObject graphResult = new JSONObject();
                graphResult.put("graph_id", id);

                JSONObject inputStats = new JSONObject();
                inputStats.put("vertices", nodes.length());
                inputStats.put("edges", edges.length());
                graphResult.put("input_stats", inputStats);

                // Prim’s Algorithm
                PerformanceTracker primTracker = new PerformanceTracker();
                PrimAlgorithm prim = new PrimAlgorithm(primTracker);
                primTracker.start();
                List<Edge> primMST = prim.run(graph);
                primTracker.stop();

                JSONObject primJson = new JSONObject();
                primJson.put("mst_edges", edgesToJson(primMST));
                primJson.put("total_cost", prim.getTotalCost(primMST));
                primJson.put("operations_count", primTracker.getOperations());
                primJson.put("execution_time_ms", primTracker.getElapsedMs());
                graphResult.put("prim", primJson);

                // Kruskal’s Algorithm
                PerformanceTracker kruskalTracker = new PerformanceTracker();
                KruskalAlgorithm kruskal = new KruskalAlgorithm(kruskalTracker);
                kruskalTracker.start();
                List<Edge> kruskalMST = kruskal.run(graph);
                kruskalTracker.stop();

                JSONObject kruskalJson = new JSONObject();
                kruskalJson.put("mst_edges", edgesToJson(kruskalMST));
                kruskalJson.put("total_cost", kruskal.getTotalCost(kruskalMST));
                kruskalJson.put("operations_count", kruskalTracker.getOperations());
                kruskalJson.put("execution_time_ms", kruskalTracker.getElapsedMs());
                graphResult.put("kruskal", kruskalJson);

                resultsArray.put(graphResult);
            }

            output.put("results", resultsArray);

            try (FileWriter file = new FileWriter("output.json")) {
                file.write(output.toString(4));
            }

            System.out.println("Benchmark complete! Results saved to output.json");

        } catch (IOException e) {
            System.err.println("File error: " + e.getMessage());
        }
    }

    private static JSONArray edgesToJson(List<Edge> edges) {
        JSONArray array = new JSONArray();
        for (Edge e : edges) {
            JSONObject obj = new JSONObject();
            obj.put("from", e.getFrom());
            obj.put("to", e.getTo());
            obj.put("weight", e.getWeight());
            array.put(obj);
        }
        return array;
    }
}
