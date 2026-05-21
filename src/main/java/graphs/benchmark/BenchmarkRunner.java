package graphs.benchmark;

import graphs.*;
import graphs.algorithms.*;
import java.util.*;
import java.io.*;

public class BenchmarkRunner {

    private static final int V = 5000;
    private static final int RUNS = 5;
    private static final String RESULTS_DIR = "results";
    private static final String TABLES_DIR = "results/tables";

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   GRAPH ALGORITHMS BENCHMARK RUNNER");
        System.out.println("========================================\n");

        new File(RESULTS_DIR).mkdirs();
        new File(TABLES_DIR).mkdirs();

        Graph sparse = GraphGenerator.generateSparseGraph(V);
        Graph dense = GraphGenerator.generateDenseGraph(V);
        Graph complete = GraphGenerator.generateCompleteGraph(V);
        Graph dag = GraphGenerator.generateDAG(V);

        System.out.println("Graphs generated (V = " + V + ")\n");

        List<String> csvLines = new ArrayList<>();
        csvLines.add("Algorithm,GraphType,Run,Time(ns)");

        System.out.println("=== MST: Prim vs Kruskal (Sparse, Dense, Complete) ===\n");
        benchmarkMST("Sparse", sparse, csvLines);
        benchmarkMST("Dense", dense, csvLines);
        benchmarkMST("Complete", complete, csvLines);

        System.out.println("=== SSSP: Dijkstra on All Distributions ===\n");
        benchmarkDijkstra("Sparse", sparse, csvLines);
        benchmarkDijkstra("Dense", dense, csvLines);
        benchmarkDijkstra("Complete", complete, csvLines);
        benchmarkDijkstra("DAG", dag, csvLines);

        System.out.println("=== SSSP: Dijkstra vs DAG Shortest Path on DAG ===\n");
        benchmarkDijkstraVsDAG(dag, csvLines);

        writeCSV(csvLines);

        System.out.println("\nResults saved to " + TABLES_DIR + "/benchmark_results.csv");
    }

    private static void benchmarkMST(String graphType, Graph graph, List<String> csv) {
        long[] primTimes = new long[RUNS];
        long[] kruskalTimes = new long[RUNS];

        for (int i = 0; i < RUNS; i++) {
            primTimes[i] = timeNano(() -> PrimMST.primMST(graph, 0));
            kruskalTimes[i] = timeNano(() -> KruskalMST.kruskalMST(graph));
            csv.add("Prim," + graphType + "," + (i + 1) + "," + primTimes[i]);
            csv.add("Kruskal," + graphType + "," + (i + 1) + "," + kruskalTimes[i]);
        }

        System.out.println("  " + graphType + ":");
        printStats("    Prim", primTimes);
        printStats("    Kruskal", kruskalTimes);
        System.out.println();
    }

    private static void benchmarkDijkstra(String graphType, Graph graph, List<String> csv) {
        long[] times = new long[RUNS];

        for (int i = 0; i < RUNS; i++) {
            times[i] = timeNano(() -> Dijkstra.dijkstra(graph, 0));
            csv.add("Dijkstra," + graphType + "," + (i + 1) + "," + times[i]);
        }

        System.out.println("  " + graphType + ":");
        printStats("    Dijkstra", times);
        System.out.println();
    }

    private static void benchmarkDijkstraVsDAG(Graph dag, List<String> csv) {
        long[] dijkstraTimes = new long[RUNS];
        long[] dagTimes = new long[RUNS];

        for (int i = 0; i < RUNS; i++) {
            dijkstraTimes[i] = timeNano(() -> Dijkstra.dijkstra(dag, 0));
            dagTimes[i] = timeNano(() -> DAGShortestPath.findShortestPath(dag, 0));
            csv.add("Dijkstra,DAG_comparison," + (i + 1) + "," + dijkstraTimes[i]);
            csv.add("DAGShortestPath,DAG_comparison," + (i + 1) + "," + dagTimes[i]);
        }

        printStats("  Dijkstra", dijkstraTimes);
        printStats("  DAG SP", dagTimes);

        double dijkstraMean = mean(dijkstraTimes);
        double dagMean = mean(dagTimes);
        double speedup = dijkstraMean / dagMean;
        System.out.printf("  Speed-up (Dijkstra / DAG): %.2fx%n%n", speedup);
    }

    private static long timeNano(Runnable task) {
        long start = System.nanoTime();
        task.run();
        return System.nanoTime() - start;
    }

    private static void printStats(String label, long[] times) {
        Arrays.sort(times);
        double avg = mean(times);
        long med = times[times.length / 2];
        double std = stddev(times, avg);
        System.out.printf("%s  ->  mean: %.2f ms | median: %.2f ms | std: %.2f ms%n",
                label, avg / 1e6, med / 1e6, std / 1e6);
    }

    private static double mean(long[] t) {
        long sum = 0;
        for (long v : t) sum += v;
        return (double) sum / t.length;
    }

    private static double stddev(long[] t, double mean) {
        double sum = 0;
        for (long v : t) sum += (v - mean) * (v - mean);
        return Math.sqrt(sum / t.length);
    }

    private static void writeCSV(List<String> lines) {
        String path = TABLES_DIR + "/benchmark_results.csv";
        try (PrintWriter w = new PrintWriter(new FileWriter(path))) {
            for (String line : lines) w.println(line);
        } catch (IOException e) {
            System.err.println("Error writing CSV: " + e.getMessage());
        }
    }
}