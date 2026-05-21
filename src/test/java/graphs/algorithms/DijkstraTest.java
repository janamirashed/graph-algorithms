package graphs.algorithms;

import graphs.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

public class DijkstraTest {

    @Test
    void testSimplePath() {
        Graph graph = new Graph(4, false);
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 3, 3);

        Map<Integer, Integer> dist = Dijkstra.dijkstra(graph, 0);

        assertEquals(0, dist.get(0));
        assertEquals(1, dist.get(1));
        assertEquals(3, dist.get(2));
        assertEquals(6, dist.get(3));
    }

    @Test
    void testShortestNotDirect() {
        Graph graph = new Graph(4, false);
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 1);
        graph.addEdge(0, 2, 10);

        Map<Integer, Integer> dist = Dijkstra.dijkstra(graph, 0);

        assertEquals(2, dist.get(2));
    }

    @Test
    void testUnreachableVertex() {
        Graph graph = new Graph(3, false);
        graph.addEdge(0, 1, 5);

        Map<Integer, Integer> dist = Dijkstra.dijkstra(graph, 0);

        assertEquals(0, dist.get(0));
        assertEquals(5, dist.get(1));
        assertEquals(-1, dist.get(2));
    }

    @Test
    void testSingleVertex() {
        Graph graph = new Graph(1, false);

        Map<Integer, Integer> dist = Dijkstra.dijkstra(graph, 0);

        assertEquals(0, dist.get(0));
    }

    @Test
    void testDirectedGraph() {
        Graph graph = new Graph(3, true);
        graph.addEdge(0, 1, 4);
        graph.addEdge(1, 2, 3);

        Map<Integer, Integer> dist = Dijkstra.dijkstra(graph, 0);

        assertEquals(0, dist.get(0));
        assertEquals(4, dist.get(1));
        assertEquals(7, dist.get(2));
    }

    @Test
    void testTriangleGraph() {
        Graph graph = new Graph(3, false);
        graph.addEdge(0, 1, 2);
        graph.addEdge(1, 2, 3);
        graph.addEdge(0, 2, 6);

        Map<Integer, Integer> dist = Dijkstra.dijkstra(graph, 0);

        assertEquals(0, dist.get(0));
        assertEquals(2, dist.get(1));
        assertEquals(5, dist.get(2));
    }
}
