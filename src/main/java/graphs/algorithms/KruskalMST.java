package graphs.algorithms;

import graphs.*;
import graphs.util.UnionFind;
import java.util.*;

public class KruskalMST {

    public static List<Edge> kruskalMST(Graph graph) {
        int vertices = graph.getVertexCount();
        List<Edge> mstEdges = new ArrayList<>();

        List<Edge> allEdges = new ArrayList<>();
        List<List<Edge>> adjacencyList = graph.getAdjacencyList();

        Set<String> processedEdges = new HashSet<>();
        for (int i = 0; i < vertices; i++) {
            for (Edge edge : adjacencyList.get(i)) {
                String key = Math.min(edge.getSource(), edge.getDestination()) + "-" +
                        Math.max(edge.getSource(), edge.getDestination());

                if (!processedEdges.contains(key)) {
                    allEdges.add(edge);
                    processedEdges.add(key);
                }
            }
        }

        Collections.sort(allEdges);

        UnionFind uf = new UnionFind(vertices);

        for (Edge edge : allEdges) {
            int source = edge.getSource();
            int destination = edge.getDestination();

            if (!uf.isConnected(source, destination)) {
                mstEdges.add(edge);
                uf.union(source, destination);

                if (mstEdges.size() == vertices - 1) {
                    break;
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
        System.out.println("Kruskal's MST Edges:");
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