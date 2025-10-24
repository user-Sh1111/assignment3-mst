# Assignment 3: Optimization of a City Transportation Network (Minimum Spanning Tree)

## Objective
This project applies **Prim’s** and **Kruskal’s** algorithms to optimize a city’s transportation network. The goal is to determine the minimum set of roads that connect all city districts with the lowest possible total construction cost. Both algorithms are implemented, tested, and compared in terms of efficiency and performance.

---

## Project Description
The city transportation system is modeled as a **weighted undirected graph**, where:
- Vertices represent **city districts**.
- Edges represent **potential roads**.
- Edge weights represent **construction costs**.

The algorithms compute the **Minimum Spanning Tree (MST)**, ensuring:
- All districts are connected.
- The total cost of roads is minimized.
- No cycles are formed.

---

## Implementation Overview

### Core Components

| Package | File | Description |
|----------|------|-------------|
| `algorithms` | `PrimAlgorithm.java` | Implementation of Prim’s algorithm for MST computation. |
| `algorithms` | `KruskalAlgorithm.java` | Implementation of Kruskal’s algorithm for MST computation. |
| `graph` | `Graph.java`, `Edge.java` | Custom data structures for representing the weighted graph. |
| `model` | `MSTResult.java` | Data model used to store MST results (edges, total cost, performance metrics). |
| `metrics` | `PerformanceTracker.java` | Tracks execution time and operation count during algorithm execution. |
| `cli` | `BenchmarkRunner.java` | Main program that loads graph data from a JSON file, executes both algorithms, and saves results to `output.json`. |

---

## Input and Output Format

### Input (example: `input.json`)
```json
{
  "graphs": [
    {
      "id": 1,
      "nodes": ["A", "B", "C", "D"],
      "edges": [
        {"from": "A", "to": "B", "weight": 4},
        {"from": "A", "to": "C", "weight": 3},
        {"from": "B", "to": "C", "weight": 1},
        {"from": "B", "to": "D", "weight": 2},
        {"from": "C", "to": "D", "weight": 5}
      ]
    }
  ]
}
````

### Output (example: `output.json`)

```json
{
  "results": [{
    "graph_id": 1,
    "input_stats": {
      "vertices": 4,
      "edges": 5
    },
    "prim": {
      "mst_edges": [
        {"from": "A", "to": "C", "weight": 3},
        {"from": "C", "to": "B", "weight": 1},
        {"from": "B", "to": "D", "weight": 2}
      ],
      "total_cost": 6,
      "execution_time_ms": 1,
      "operations_count": 4
    },
    "kruskal": {
      "mst_edges": [
        {"from": "B", "to": "C", "weight": 1},
        {"from": "B", "to": "D", "weight": 2},
        {"from": "A", "to": "C", "weight": 3}
      ],
      "total_cost": 6,
      "execution_time_ms": 8,
      "operations_count": 3
    }
  }]
}
```

---

## Testing

Automated testing verifies both correctness and performance of the algorithms.
Tests are implemented using **JUnit 5**.

### Correctness Tests

* The total cost of the MST is identical for Prim’s and Kruskal’s algorithms.
* Each MST contains exactly `V - 1` edges.
* The MST is acyclic and connects all vertices.
* Disconnected graphs are handled properly (no MST produced).

### Performance Tests

* Execution time and operation counts are non-negative.
* Results are consistent and reproducible across runs.
* Performance differences between algorithms are observed for graphs of different sizes and densities.

---

## Results and Analysis

| Graph ID | Vertices | Edges | MST Cost | Prim Time (ms) | Kruskal Time (ms) | Prim Ops | Kruskal Ops |
| -------- | -------- | ----- | -------- | -------------- | ----------------- | -------- | ----------- |
| 1        | 4        | 5     | 6        | 1              | 8                 | 4        | 3           |

**Summary:**

* Both algorithms produced identical MST costs (`6`).
* Prim’s algorithm was slightly faster for this dataset.
* Kruskal’s algorithm required fewer operations but higher runtime due to sorting overhead.

---

## Discussion and Conclusion

Both Prim’s and Kruskal’s algorithms yield the same optimal total cost for the MST, confirming correctness.
However, their efficiency depends on graph structure:

* **Prim’s algorithm** performs better on **dense graphs** because it incrementally builds the MST using priority queues.
* **Kruskal’s algorithm** is generally faster for **sparse graphs**, where sorting a smaller set of edges is more efficient.

From an implementation perspective, both algorithms demonstrate stable performance and produce reproducible results. For large-scale, dense city networks, Prim’s algorithm is generally preferable.

---

## Repository Structure

```
assignment3-mst/
│
├── pom.xml
├── README.md
├── input.json
├── output.json
├── .gitignore
└── src/
    ├── main/java/
    │   ├── algorithms/
    │   ├── graph/
    │   ├── model/
    │   ├── metrics/
    │   └── cli/
    └── test/java/
```

---

## How to Run

1. Compile the project:

   ```bash
   mvn compile
   ```
2. Run the benchmark:

   ```bash
   mvn exec:java -Dexec.mainClass="cli.BenchmarkRunner"
   ```
3. View the results in `output.json`.

---

## Conclusion

This project successfully demonstrates the implementation and comparison of Prim’s and Kruskal’s algorithms for Minimum Spanning Tree construction. Both algorithms produce identical results in terms of MST cost, with observable performance differences depending on the graph type.

```
