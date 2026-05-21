package graphs.algorithms;

import graphs.*;
import java.util.*;

public class Dijkstra {

    public static Map<Integer, Integer> dijkstra(Graph graph, int source) {
        int vertices = graph.getVertexCount();

        int[] distances = new int[vertices];
        for (int i = 0; i < vertices; i++) {
            distances[i] = Integer.MAX_VALUE;
        }
        distances[source] = 0;

        boolean[] visited = new boolean[vertices];

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        minHeap.offer(new int[] { 0, source });

        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int currentDist = current[0];
            int currentVertex = current[1];

            if (visited[currentVertex]) {
                continue;
            }

            visited[currentVertex] = true;

            List<Edge> adjacentEdges = graph.getAdjacentEdges(currentVertex);
            for (Edge edge : adjacentEdges) {
                int neighbor = edge.getDestination();
                int weight = edge.getWeight();

                if (!visited[neighbor] && distances[currentVertex] + weight < distances[neighbor]) {
                    distances[neighbor] = distances[currentVertex] + weight;
                    minHeap.offer(new int[] { distances[neighbor], neighbor });
                }
            }
        }

        Map<Integer, Integer> result = new HashMap<>();
        for (int i = 0; i < vertices; i++) {
            result.put(i, distances[i] == Integer.MAX_VALUE ? -1 : distances[i]);
        }

        return result;
    }

    public static void printSolution(Map<Integer, Integer> distances) {
        System.out.println("Dijkstra's Shortest Paths:");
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