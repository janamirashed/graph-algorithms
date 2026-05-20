package graphs;

import java.util.List;
import java.util.ArrayList;

public class Graph {
    // num of vertices, list of edges & check for dir / undir
    private int vertices;
    private List<List<Edge>> adjacencyList;
    private boolean isDirected;

    // constructor
    public Graph(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        this.adjacencyList = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    // adding edge to adj list depending on dir/undir
    public void addEdge(int source, int destination, int weight) {
        if (source < 0 || source >= vertices || destination < 0 || destination >= vertices) {
            throw new IllegalArgumentException("Invalid source or destination vertex");
        }

        // if directed add edge from source to destination
        adjacencyList.get(source).add(new Edge(source, destination, weight));
        // if undirected add edge from destination to source
        if (!isDirected) {
            adjacencyList.get(destination).add(new Edge(destination, source, weight));
        }
    }

    // using vertex we return list of edges that goes out of it
    public List<Edge> getAdjacentEdges(int vertex) {
        if (vertex < 0 || vertex >= vertices) {
            throw new IllegalArgumentException("Invalid vertex");
        }
        return adjacencyList.get(vertex);
    }

    // sum must haves
    public int getVertexCount() {
        return vertices;
    }

    public boolean isDirected() {
        return isDirected;
    }

    public List<List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph{vertices=").append(vertices).append(", directed=").append(isDirected).append("}\n");
        for (int i = 0; i < vertices; i++) {
            sb.append("Vertex ").append(i).append(": ");
            for (Edge edge : adjacencyList.get(i)) {
                sb.append(edge).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}