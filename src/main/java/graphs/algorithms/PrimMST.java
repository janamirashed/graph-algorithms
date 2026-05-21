package graphs.algorithms;

import graphs.*;
import java.util.*;

public class PrimMST {

    public static List<Edge> primMST(Graph graph, int startVertex) {
        int vertices = graph.getVertexCount();
        List<Edge> mstEdges = new ArrayList<>();

        boolean[] inMST = new boolean[vertices];

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        inMST[startVertex] = true;

        List<Edge> adjacentEdges = graph.getAdjacentEdges(startVertex);
        for (Edge edge : adjacentEdges) {
            minHeap.offer(new int[] { edge.getWeight(), edge.getSource(), edge.getDestination() });
        }

        while (!minHeap.isEmpty() && mstEdges.size() < vertices - 1) {
            int[] current = minHeap.poll();
            int weight = current[0];
            int source = current[1];
            int destination = current[2];

            if (inMST[destination]) {
                continue;
            }

            mstEdges.add(new Edge(source, destination, weight));
            inMST[destination] = true;

            List<Edge> newAdjacentEdges = graph.getAdjacentEdges(destination);
            for (Edge edge : newAdjacentEdges) {
                int nextVertex = edge.getDestination();
                if (!inMST[nextVertex]) {
                    minHeap.offer(new int[] { edge.getWeight(), edge.getSource(), edge.getDestination() });
                }
            }
        }

        return mstEdges;
    }

    public static int getTotalWeight(List<Edge> mstEdges) {
        int totalWeight = 0;
        for (Edge edge : mstEdges) {
            totalWeight += edge.getWeight();
        }
        return totalWeight;
    }

    public static void printMST(List<Edge> mstEdges) {
        System.out.println("Prim's MST Edges:");
        System.out.println("Source | Destination | Weight");
        System.out.println("-------|-------------|--------");

        for (Edge edge : mstEdges) {
            System.out.println(String.format("  %d    |      %d      |  %d",
                    edge.getSource(), edge.getDestination(), edge.getWeight()));
        }

        System.out.println("-------|-------------|--------");
        System.out.println("Total MST Weight: " + getTotalWeight(mstEdges));
    }

}