<div align="center">

# Graph Algorithms Benchmark

[![CI](https://img.shields.io/github/actions/workflow/status/janamirashed/graph-algorithms/ci.yml?branch=main&style=flat-square&label=CI)](https://github.com/janamirashed/graph-algorithms/actions/workflows/ci.yml)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Maven-3-C71A36?style=flat-square&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![JUnit](https://img.shields.io/badge/JUnit-5-25A162?style=flat-square&logo=junit5&logoColor=white)](https://junit.org/junit5/)
[![Python](https://img.shields.io/badge/Python-3-3776AB?style=flat-square&logo=python&logoColor=white)](https://www.python.org/)

<sub>
<a href="#demo"><b>Demo</b></a> &nbsp;·&nbsp;
<a href="#overview">Overview</a> &nbsp;·&nbsp;
<a href="#algorithms">Algorithms</a> &nbsp;·&nbsp;
<a href="#benchmark-results">Benchmark Results</a> &nbsp;·&nbsp;
<a href="#graph-distributions">Graph Distributions</a> &nbsp;·&nbsp;
<a href="#structure">Structure</a> &nbsp;·&nbsp;
<a href="#run-locally">Run Locally</a>
</sub>

</div>

---

Java implementations of Prim's, Kruskal's, Dijkstra's, and DAG shortest path, benchmarked across sparse, dense, complete, and DAG topologies with Matplotlib plots.

## Overview

Four graph algorithms benchmarked across four graph distributions (`V = 5,000`) with 5 runs per configuration. Results are exported to CSV and visualized as Matplotlib plots showing mean, median, and standard deviation. A fixed seed (`42`) ensures reproducibility.

## Demo

<p align="center">
  <img src="docs/demo.gif" alt="Graph Algorithms Benchmark demo" width="100%">
</p>

<p align="center">
  <sub>Full-resolution 1080p video: <a href="docs/demo.mp4">docs/demo.mp4</a></sub>
</p>

## Algorithms

| Algorithm | Type | Complexity |
| :--- | :--- | :--- |
| Prim's MST | Min-heap | `O(E log V)` |
| Kruskal's MST | Union-Find | `O(E log E)` |
| Dijkstra's SSSP | Min-heap | `O(E log V)` |
| DAG Shortest Path | Topological sort | `O(V + E)` |

## Benchmark Results

### Prim's vs Kruskal's MST

![Prim vs Kruskal](results/plots/prim_vs_kruskal.png)

Prim's outperforms Kruskal's across all densities. On the complete graph (~12.5M edges), Prim's is ~9x faster; Kruskal's bottleneck is sorting all edges upfront.

### Dijkstra's Shortest Path

![Dijkstra distributions](results/plots/dijkstra_distributions.png)

Execution time scales with edge count. Sparse and DAG graphs (~25K edges) run under 10ms; the complete graph (~12.5M edges) takes ~116ms.

### Dijkstra vs DAG Shortest Path

![Dijkstra vs DAG](results/plots/dijkstra_vs_dag.png)

Dijkstra runs faster in practice (0.52ms vs 2.74ms) despite DAG SP having better theoretical complexity; recursive topological sort overhead and JVM warm-up explain the gap at this input size.

## Graph Distributions

| Distribution | Type | Edges |
| :--- | :--- | :--- |
| Sparse | Undirected | `E = 5V = 25,000` |
| Dense | Undirected | `E = 25% of max ≈ 3,123,750` |
| Complete | Undirected | `E = V(V-1)/2 = 12,497,500` |
| DAG | Directed | `E = 5V = 25,000` (acyclic) |

## Structure

<details>
<summary><b>View directory tree</b></summary>

```text
graph-algorithms/
├── .github/workflows/ci.yml
├── docs/
│   ├── demo.gif
│   └── demo.mp4
├── pom.xml
├── generate_plots.py
├── results/
│   ├── plots/                   # Matplotlib benchmark charts
│   └── tables/                  # benchmark_results.csv
└── src/
    ├── main/java/graphs/
    │   ├── algorithms/          # Prim, Kruskal, Dijkstra, DAG shortest path
    │   ├── benchmark/           # BenchmarkRunner & GraphGenerator
    │   └── util/                # UnionFind
    └── test/java/graphs/        # JUnit 5 unit tests
```

</details>

## Run Locally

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

<div align="center">
<sub>
<strong>Jana Rashed</strong> &nbsp;·&nbsp;
<a href="https://github.com/janamirashed">GitHub</a> &nbsp;·&nbsp;
<a href="https://www.linkedin.com/in/jana-rashed/">LinkedIn</a> &nbsp;·&nbsp;
<a href="https://janamirashed.github.io/my-portfolio/">Portfolio</a>
</sub>
</div>
