package graphs;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class GraphTest {

    @Test
    void testUndirectedGraphCreation() {
        Graph graph = new Graph(5, false);
        assertEquals(5, graph.getVertexCount());
        assertFalse(graph.isDirected());
    }

    @Test
    void testDirectedGraphCreation() {
        Graph graph = new Graph(4, true);
        assertEquals(4, graph.getVertexCount());
        assertTrue(graph.isDirected());
    }

    @Test
    void testAddUndirectedEdge() {
        Graph graph = new Graph(3, false);
        graph.addEdge(0, 1, 10);

        List<Edge> edges0 = graph.getAdjacentEdges(0);
        List<Edge> edges1 = graph.getAdjacentEdges(1);

        assertEquals(1, edges0.size());
        assertEquals(1, edges1.size());
        assertEquals(1, edges0.get(0).getDestination());
        assertEquals(0, edges1.get(0).getDestination());
        assertEquals(10, edges0.get(0).getWeight());
    }

    @Test
    void testAddDirectedEdge() {
        Graph graph = new Graph(3, true);
        graph.addEdge(0, 1, 5);

        List<Edge> edges0 = graph.getAdjacentEdges(0);
        List<Edge> edges1 = graph.getAdjacentEdges(1);

        assertEquals(1, edges0.size());
        assertEquals(0, edges1.size());
    }

    @Test
    void testInvalidVertex() {
        Graph graph = new Graph(3, false);
        assertThrows(IllegalArgumentException.class, () -> graph.addEdge(0, 5, 1));
        assertThrows(IllegalArgumentException.class, () -> graph.addEdge(-1, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> graph.getAdjacentEdges(10));
    }

    @Test
    void testMultipleEdgesFromSameVertex() {
        Graph graph = new Graph(4, false);
        graph.addEdge(0, 1, 3);
        graph.addEdge(0, 2, 7);
        graph.addEdge(0, 3, 1);

        List<Edge> edges = graph.getAdjacentEdges(0);
        assertEquals(3, edges.size());
    }
}