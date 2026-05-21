package graphs.benchmark;

import graphs.*;
import java.util.*;

public class GraphGenerator {
    // for generating random vertices and edges
    private static final Random random = new Random();

    // completetly random graphs tests the average case performance
    public static Graph generateRandomGraph(int vertices, int edges) {
        // graph is undirected
        Graph graph = new Graph(vertices, false);

        // get maximum number of edges using complete graph formula
        int maxEdges = (vertices * (vertices - 1)) / 2;

        // check if the number of edges is valid
        if (edges > maxEdges) {
            throw new IllegalArgumentException(
                    "Number of edges " + edges +
                            "exceeds the maximum possible for " +
                            vertices +
                            " vertices");
        }

        // a set to store added edges to avoid duplicates
        Set<String> addedEdges = new HashSet<>();
        int edgeCount = 0;

        // looping until we have the desired number of edges
        while (edgeCount < edges) {

            // choosing two random vertices
            int u = random.nextInt(vertices);
            int v = random.nextInt(vertices);

            // to ensure we don't have a self-loop
            if (u != v) {
                // storing edges in set in the format u-v (where u < v)
                // example: if we have edge (3, 2), we store it as "2-3" to avoid duplicates
                // that eliminates the need to check both (u,v) and (v,u)
                String edge = Math.min(u, v) + "-" + Math.max(u, v);

                // if edge hasn't been added yet
                if (!addedEdges.contains(edge)) {
                    // give the edge a random weight between 1 and 100
                    int weight = random.nextInt(100) + 1;

                    graph.addEdge(u, v, weight);
                    addedEdges.add(edge);
                    edgeCount++;
                }
            }
        }

        return graph;
    }

    // completely connected graph, tests worst-case performance
    public static Graph generateDenseGraph(int vertices) {
        Graph graph = new Graph(vertices, false);

        // for each vertex, go through all other vertices
        // and assign a random weight to each edge
        for (int i = 0; i < vertices; i++) {
            // the i + 1 ensures we don't have a self-loop
            // and don't have duplicate edges
            // ex: if we have edge (0, 2) outer loop i=0 and inner loop j=2
            // then we won't check j=0 because we already have this edge
            for (int j = i + 1; j < vertices; j++) {
                int weight = random.nextInt(100) + 1;

                graph.addEdge(i, j, weight);
            }
        }

        return graph;
    }

    // sparse graph, tests best-case performance
    // few edges compared to vertices (just barely connected)
    // uses bare minimum connections + a few extra edges
    public static Graph generateSparseGraph(int vertices) {
        Graph graph = new Graph(vertices, false);

        // creating a path graph (practically bare minimum)
        for (int i = 0; i < vertices - 1; i++) {
            int weight = random.nextInt(50) + 1;
            graph.addEdge(i, i + 1, weight);
        }

        // adding the extra few steps + the main path
        // ex: v=50, we have 2 edges (default) + 50/5 = 10 extra edges
        int additionalEdges = Math.max(2, vertices / 5);
        for (int i = 0; i < additionalEdges; i++) {
            int u = random.nextInt(vertices);
            int v = random.nextInt(vertices);

            if (u != v) {
                int weight = random.nextInt(50) + 1;
                graph.addEdge(u, v, weight);
            }
        }
        return graph;
    }

    // random directed acyclic graph, for testing topological sort
    // edges always go from lower index to higher index
    // this guarantees no cycles
    public static Graph generateDAG(int vertices, int edges) {
        // true because it is a directed graph
        Graph graph = new Graph(vertices, true);

        // for avoiding duplicates of edges
        Set<String> addedEdges = new HashSet<>();
        int edgeCount = 0;

        while (edgeCount < edges) {
            // choose first vertex then choose the second from the remaining
            // guarantees u < v, so no cycles and no duplicates
            int u = random.nextInt(vertices);
            int v = random.nextInt(u + 1, vertices);

            String edge = u + "-" + v;
            if (!addedEdges.contains(edge)) {
                int weight = random.nextInt(100) + 1;
                graph.addEdge(u, v, weight);
                addedEdges.add(edge);
                edgeCount++;
            }
        }

        return graph;
    }
}