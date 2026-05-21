import pandas as pd
import matplotlib.pyplot as plt
import numpy as np

csv_path = "results/tables/benchmark_results.csv"
plots_dir = "results/plots"

df = pd.read_csv(csv_path)
df["Time(ms)"] = df["Time(ns)"] / 1e6

# plot 1: Prim vs Kruskal across graph densities
fig, ax = plt.subplots(figsize=(10, 6))

mst = df[df["Algorithm"].isin(["Prim", "Kruskal"]) & df["GraphType"].isin(["Sparse", "Dense", "Complete"])]
mst_stats = mst.groupby(["Algorithm", "GraphType"])["Time(ms)"].agg(["mean", "std"]).reset_index()

graph_order = ["Sparse", "Dense", "Complete"]
x = np.arange(len(graph_order))
width = 0.35

for i, algo in enumerate(["Prim", "Kruskal"]):
    data = mst_stats[mst_stats["Algorithm"] == algo].set_index("GraphType").loc[graph_order]
    ax.bar(x + i * width, data["mean"], width, yerr=data["std"], label=algo, capsize=5)

ax.set_xlabel("Graph Density")
ax.set_ylabel("Time (ms)")
ax.set_title("Prim's vs Kruskal's MST – Across Graph Densities (V=5000)")
ax.set_xticks(x + width / 2)
ax.set_xticklabels(graph_order)
ax.legend()
ax.grid(axis="y", alpha=0.3)
plt.tight_layout()
plt.savefig(f"{plots_dir}/prim_vs_kruskal.png", dpi=150)
print("Saved: prim_vs_kruskal.png")

# plot 2: Dijkstra across graph densities
fig, ax = plt.subplots(figsize=(10, 6))

dijk = df[(df["Algorithm"] == "Dijkstra") & df["GraphType"].isin(["Sparse", "Dense", "Complete", "DAG"])]
dijk_stats = dijk.groupby("GraphType")["Time(ms)"].agg(["mean", "std"]).reset_index()

graph_order2 = ["Sparse", "Dense", "Complete", "DAG"]
dijk_stats = dijk_stats.set_index("GraphType").loc[graph_order2].reset_index()

bars = ax.bar(dijk_stats["GraphType"], dijk_stats["mean"], yerr=dijk_stats["std"],
              capsize=5, color=["#2196F3", "#FF9800", "#F44336", "#4CAF50"])

ax.set_xlabel("Graph Distribution")
ax.set_ylabel("Time (ms)")
ax.set_title("Dijkstra's Shortest Path – Across All Distributions (V=5000)")
ax.grid(axis="y", alpha=0.3)
plt.tight_layout()
plt.savefig(f"{plots_dir}/dijkstra_distributions.png", dpi=150)
print("Saved: dijkstra_distributions.png")

# plot 3: Dijkstra vs DAG Shortest Path on DAG
fig, ax = plt.subplots(figsize=(8, 6))

comp = df[df["GraphType"] == "DAG_comparison"]
comp_stats = comp.groupby("Algorithm")["Time(ms)"].agg(["mean", "std"]).reset_index()

algo_order = ["Dijkstra", "DAGShortestPath"]
comp_stats = comp_stats.set_index("Algorithm").loc[algo_order].reset_index()

bars = ax.bar(["Dijkstra", "DAG Shortest Path"], comp_stats["mean"], yerr=comp_stats["std"],
              capsize=5, color=["#2196F3", "#4CAF50"])

dijk_mean = comp_stats.loc[comp_stats["Algorithm"] == "Dijkstra", "mean"].values[0]
dag_mean = comp_stats.loc[comp_stats["Algorithm"] == "DAGShortestPath", "mean"].values[0]
speedup = dag_mean / dijk_mean

ax.set_ylabel("Time (ms)")
ax.set_title(f"Dijkstra vs DAG Shortest Path on DAG (V=5000)\nDAG SP / Dijkstra = {speedup:.2f}x")
ax.grid(axis="y", alpha=0.3)
plt.tight_layout()
plt.savefig(f"{plots_dir}/dijkstra_vs_dag.png", dpi=150)
print("Saved: dijkstra_vs_dag.png")

print("\nAll 3 plots saved to results/plots/")
