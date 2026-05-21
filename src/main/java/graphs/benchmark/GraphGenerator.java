package graphs.benchmark;

import graphs.*;
import java.util.*;

public class GraphGenerator {
    // for generating random vertices and edges
    // fixed seed for reproducibility
    private static final Random random = new Random(42);

    // sparse graph, tests best-case performance
    // few edges compared to vertices (just barely connected)
    // targets E ~ 5V edges
    public static Graph generateSparseGraph(int vertices) {
        // graph is undirected
        Graph graph = new Graph(vertices, false);
        int targetEdges = 5 * vertices;

        // creating a path graph (practically bare minimum)
        // guarantees the graph is connected
        for (int i = 0; i < vertices - 1; i++) {
            int weight = random.nextInt(1000) + 1;
            graph.addEdge(i, i + 1, weight);
        }

        // a set to store added edges to avoid duplicates
        // pre-populate with the chain edges we already added
        Set<String> addedEdges = new HashSet<>();
        for (int i = 0; i < vertices - 1; i++) {
            addedEdges.add(i + "-" + (i + 1));
        }

        // adding random extra edges until we reach targetEdges
        int edgeCount = vertices - 1;
        while (edgeCount < targetEdges) {
            // choosing two random vertices
            int u = random.nextInt(vertices);
            int v = random.nextInt(vertices);
            // to ensure we don't have a self-loop
            if (u != v) {
                // storing edges in set in the format u-v (where u < v)
                // example: if we have edge (3, 2), we store it as "2-3" to avoid duplicates
                // that eliminates the need to check both (u,v) and (v,u)
                String key = Math.min(u, v) + "-" + Math.max(u, v);
                // if edge hasn't been added yet
                if (!addedEdges.contains(key)) {
                    // give the edge a random weight between 1 and 1000
                    int weight = random.nextInt(1000) + 1;
                    graph.addEdge(u, v, weight);
                    addedEdges.add(key);
                    edgeCount++;
                }
            }
        }

        return graph;
    }

    // dense graph = 25% of all possible edges
    // NOT a complete graph, but still has many edges
    public static Graph generateDenseGraph(int vertices) {
        // get maximum number of edges using complete graph formula
        int maxEdges = (vertices * (vertices - 1)) / 2;
        int targetEdges = maxEdges / 4;

        // graph is undirected
        Graph graph = new Graph(vertices, false);

        // creating a path graph first to guarantee connectivity
        for (int i = 0; i < vertices - 1; i++) {
            int weight = random.nextInt(1000) + 1;
            graph.addEdge(i, i + 1, weight);
        }

        // a set to store added edges to avoid duplicates
        Set<String> addedEdges = new HashSet<>();
        for (int i = 0; i < vertices - 1; i++) {
            addedEdges.add(i + "-" + (i + 1));
        }

        // adding random edges until we reach 25% of max
        int edgeCount = vertices - 1;
        while (edgeCount < targetEdges) {
            int u = random.nextInt(vertices);
            int v = random.nextInt(vertices);
            if (u != v) {
                String key = Math.min(u, v) + "-" + Math.max(u, v);
                if (!addedEdges.contains(key)) {
                    int weight = random.nextInt(1000) + 1;
                    graph.addEdge(u, v, weight);
                    addedEdges.add(key);
                    edgeCount++;
                }
            }
        }

        return graph;
    }

    // completely connected graph, tests worst-case performance
    // every vertex has an edge to every other vertex
    // E = V(V-1)/2
    public static Graph generateCompleteGraph(int vertices) {
        // graph is undirected
        Graph graph = new Graph(vertices, false);

        // for each vertex, go through all other vertices
        // and assign a random weight to each edge
        for (int i = 0; i < vertices; i++) {
            // the i + 1 ensures we don't have a self-loop
            // and don't have duplicate edges
            // ex: if we have edge (0, 2) outer loop i=0 and inner loop j=2
            // then we won't check j=0 because we already have this edge
            for (int j = i + 1; j < vertices; j++) {
                // give the edge a random weight between 1 and 1000
                int weight = random.nextInt(1000) + 1;
                graph.addEdge(i, j, weight);
            }
        }

        return graph;
    }

    // random directed acyclic graph, for testing topological sort
    // edges always go from lower index to higher index
    // this guarantees no cycles
    // targets E ~ 5V edges
    public static Graph generateDAG(int vertices) {
        int targetEdges = 5 * vertices;
        // true because it is a directed graph
        Graph graph = new Graph(vertices, true);

        // for avoiding duplicates of edges
        Set<String> addedEdges = new HashSet<>();
        int edgeCount = 0;

        while (edgeCount < targetEdges) {
            // choose first vertex then choose the second from the remaining
            // guarantees u < v, so no cycles
            int u = random.nextInt(vertices - 1);
            int v = random.nextInt(u + 1, vertices);

            String key = u + "-" + v;
            if (!addedEdges.contains(key)) {
                // give the edge a random weight between 1 and 1000
                int weight = random.nextInt(1000) + 1;
                graph.addEdge(u, v, weight);
                addedEdges.add(key);
                edgeCount++;
            }
        }

        return graph;
    }
}