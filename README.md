# Graph Algorithms

## Overview

Java implementation of four graph algorithms with benchmarking across different graph topologies:

- **Prim's MST** -- minimum spanning tree using a min-heap
- **Kruskal's MST** -- minimum spanning tree using Union-Find
- **Dijkstra's SSSP** -- single-source shortest path using a min-heap
- **DAG Shortest Path** -- shortest path via topological sort (linear time)

## How to Build and Run

Requires Java 17+ and Maven.

```bash
# compile and run tests
mvn test

# package into executable JAR
mvn package

# run benchmarks (outputs CSV to results/tables/)
java -jar target/graph-algorithms-1.0-SNAPSHOT.jar

# generate plots (requires Python 3 with matplotlib and pandas)
mkdir -p results/plots
python3 generate_plots.py
```

## Graph Distributions (V = 5,000)

| Distribution | Type       | Edges                          |
|-------------|------------|--------------------------------|
| Sparse      | Undirected | E = 5V = 25,000                |
| Dense       | Undirected | E = 25% of max = ~3,123,750    |
| Complete    | Undirected | E = V(V-1)/2 = 12,497,500      |
| DAG         | Directed   | E = 5V = 25,000 (acyclic)      |

Edge weights are uniformly distributed in [1, 1000]. A fixed seed (42) is used for reproducibility.

## Benchmark Results

Each benchmark was run 5 times on the same graph instance. Results report mean, median, and standard deviation.

### Prim's vs Kruskal's MST

![Prim vs Kruskal](results/plots/prim_vs_kruskal.png)

Prim's outperforms Kruskal's across all densities. The gap grows with density -- on the Complete graph, Prim's is roughly 9x faster. Kruskal's bottleneck is sorting all edges.

### Dijkstra's Shortest Path

![Dijkstra distributions](results/plots/dijkstra_distributions.png)

Dijkstra's execution time scales with edge count. Sparse and DAG graphs (~25K edges) run in under 10 ms, while the Complete graph (~12.5M edges) takes ~116 ms.

### Dijkstra vs DAG Shortest Path

![Dijkstra vs DAG](results/plots/dijkstra_vs_dag.png)

On the DAG topology, Dijkstra is faster in practice (0.52 ms vs 2.74 ms) despite DAG SP having better theoretical complexity. The overhead of recursive topological sort and JVM warm-up explain the difference at this input size.