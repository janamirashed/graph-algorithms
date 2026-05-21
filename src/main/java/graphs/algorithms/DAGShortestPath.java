package graphs.algorithms;

import graphs.*;
import java.util.*;

public class DAGShortestPath {

    public static Map<Integer, Integer> findShortestPath(Graph graph, int source) {
        int vertices = graph.getVertexCount();
        Stack<Integer> topologicalOrder = new Stack<>();
        boolean[] visited = new boolean[vertices];

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                topologicalSort(graph, i, visited, topologicalOrder);
            }
        }

        int[] distances = new int[vertices];
        for (int i = 0; i < vertices; i++) {
            distances[i] = Integer.MAX_VALUE;
        }
        distances[source] = 0;

        while (!topologicalOrder.isEmpty()) {
            int vertex = topologicalOrder.pop();

            if (distances[vertex] == Integer.MAX_VALUE) {
                continue;
            }

            List<Edge> adjacentEdges = graph.getAdjacentEdges(vertex);
            for (Edge edge : adjacentEdges) {
                int neighbor = edge.getDestination();
                int weight = edge.getWeight();

                if (distances[vertex] + weight < distances[neighbor]) {
                    distances[neighbor] = distances[vertex] + weight;
                }
            }
        }

        Map<Integer, Integer> result = new HashMap<>();
        for (int i = 0; i < vertices; i++) {
            result.put(i, distances[i] == Integer.MAX_VALUE ? -1 : distances[i]);
        }

        return result;
    }

    private static void topologicalSort(Graph graph, int vertex, boolean[] visited, Stack<Integer> stack) {
        visited[vertex] = true;

        List<Edge> adjacentEdges = graph.getAdjacentEdges(vertex);
        for (Edge edge : adjacentEdges) {
            int neighbor = edge.getDestination();
            if (!visited[neighbor]) {
                topologicalSort(graph, neighbor, visited, stack);
            }
        }
        stack.push(vertex);
    }

    public static void printSolution(Map<Integer, Integer> distances) {
        System.out.println("DAG Shortest Paths:");
        System.out.println("Vertex | Distance");
        System.out.println("-------|----------");

        for (Map.Entry<Integer, Integer> entry : distances.entrySet()) {
            int vertex = entry.getKey();
            int distance = entry.getValue();

            if (distance == -1) {
                System.out.println(String.format("  %d    | UNREACHABLE", vertex));
            } else {
                System.out.println(String.format("  %d    | %d", vertex, distance));
            }
        }
    }

}