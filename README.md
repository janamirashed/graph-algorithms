<div align="center">

# Graph Algorithms Benchmark

**Java implementations of Prim's, Kruskal's, Dijkstra's, and DAG shortest path — benchmarked across sparse, dense, complete, and DAG topologies with Matplotlib plots.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

</div>

---

## Overview

Four graph algorithms benchmarked across four graph distributions (V = 5,000) with 5 runs per configuration. Results are exported to CSV and visualized as Matplotlib plots showing mean, median, and standard deviation. A fixed seed (42) ensures reproducibility.

---

## Algorithms

| Algorithm | Type | Complexity |
|-----------|------|------------|
| Prim's MST | Min-heap | O(E log V) |
| Kruskal's MST | Union-Find | O(E log E) |
| Dijkstra's SSSP | Min-heap | O(E log V) |
| DAG Shortest Path | Topological sort | O(V + E) |

---

## Benchmark Results

### Prim's vs Kruskal's MST

![Prim vs Kruskal](results/plots/prim_vs_kruskal.png)

Prim's outperforms Kruskal's across all densities. On the complete graph (~12.5M edges), Prim's is ~9x faster — Kruskal's bottleneck is sorting all edges upfront.

### Dijkstra's Shortest Path

![Dijkstra distributions](results/plots/dijkstra_distributions.png)

Execution time scales with edge count. Sparse and DAG graphs (~25K edges) run under 10ms; the complete graph (~12.5M edges) takes ~116ms.

### Dijkstra vs DAG Shortest Path

![Dijkstra vs DAG](results/plots/dijkstra_vs_dag.png)

Dijkstra runs faster in practice (0.52ms vs 2.74ms) despite DAG SP having better theoretical complexity — recursive topological sort overhead and JVM warm-up explain the gap at this input size.

---

## Graph Distributions

| Distribution | Type | Edges |
|-------------|------|-------|
| Sparse | Undirected | E = 5V = 25,000 |
| Dense | Undirected | E = 25% of max ≈ 3,123,750 |
| Complete | Undirected | E = V(V−1)/2 = 12,497,500 |
| DAG | Directed | E = 5V = 25,000 (acyclic) |

---

## Running Locally

**Prerequisites:** Java 17+, Maven, Python 3 with `matplotlib` and `pandas`

```bash
# Run benchmarks (outputs CSV to results/tables/)
mvn package
java -jar target/graph-algorithms-1.0-SNAPSHOT.jar

# Generate plots
mkdir -p results/plots
python3 generate_plots.py
```

---

## Author

Jana Rashed — [GitHub](https://github.com/janamirashed) · [LinkedIn](https://www.linkedin.com/in/jana-rashed/) · [Portfolio](https://janamirashed.github.io/my-portfolio/)
