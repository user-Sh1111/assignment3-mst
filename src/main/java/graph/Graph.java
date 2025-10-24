package graph;

import java.util.*;

public class Graph {
    private final Map<String, List<Edge>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    public void addEdge(String from, String to, int weight) {
        adjacencyList.putIfAbsent(from, new ArrayList<>());
        adjacencyList.putIfAbsent(to, new ArrayList<>());

        adjacencyList.get(from).add(new Edge(from, to, weight));
        adjacencyList.get(to).add(new Edge(to, from, weight)); // Undirected
    }

    public Set<String> getVertices() {
        return adjacencyList.keySet();
    }
    
    public List<Edge> getEdges() {
        List<Edge> edges = new ArrayList<>();
        Set<String> seen = new HashSet<>();

        for (String node : adjacencyList.keySet()) {
            for (Edge edge : adjacencyList.get(node)) {
                String edgeKey = edge.getFrom() + "-" + edge.getTo();
                String reverseKey = edge.getTo() + "-" + edge.getFrom();

                if (!seen.contains(reverseKey)) {
                    edges.add(edge);
                    seen.add(edgeKey);
                }
            }
        }

        return edges;
    }

    public List<Edge> getEdgesFrom(String vertex) {
        return adjacencyList.getOrDefault(vertex, new ArrayList<>());
    }

    public boolean hasVertex(String vertex) {
        return adjacencyList.containsKey(vertex);
    }

    public Map<String, List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }

    public void addNode(String node) {
        adjacencyList.putIfAbsent(node, new ArrayList<>());
    }

}
