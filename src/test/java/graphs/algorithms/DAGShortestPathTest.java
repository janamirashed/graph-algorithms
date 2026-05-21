package graphs.algorithms;

import graphs.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

public class DAGShortestPathTest {

    @Test
    void testSimpleDAG() {
        Graph graph = new Graph(4, true);
        graph.addEdge(0, 1, 2);
        graph.addEdge(0, 2, 6);
        graph.addEdge(1, 2, 3);
        graph.addEdge(1, 3, 1);
        graph.addEdge(2, 3, 4);

        Map<Integer, Integer> dist = DAGShortestPath.findShortestPath(graph, 0);

        assertEquals(0, dist.get(0));
        assertEquals(2, dist.get(1));
        assertEquals(5, dist.get(2));
        assertEquals(3, dist.get(3));
    }

    @Test
    void testLinearDAG() {
        Graph graph = new Graph(4, true);
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 3, 3);

        Map<Integer, Integer> dist = DAGShortestPath.findShortestPath(graph, 0);

        assertEquals(0, dist.get(0));
        assertEquals(1, dist.get(1));
        assertEquals(3, dist.get(2));
        assertEquals(6, dist.get(3));
    }

    @Test
    void testUnreachableInDAG() {
        Graph graph = new Graph(4, true);
        graph.addEdge(0, 1, 5);
        graph.addEdge(2, 3, 3);

        Map<Integer, Integer> dist = DAGShortestPath.findShortestPath(graph, 0);

        assertEquals(0, dist.get(0));
        assertEquals(5, dist.get(1));
        assertEquals(-1, dist.get(2));
        assertEquals(-1, dist.get(3));
    }

    @Test
    void testDijkstraAndDAGSameResult() {
        Graph graph = new Graph(5, true);
        graph.addEdge(0, 1, 3);
        graph.addEdge(0, 2, 6);
        graph.addEdge(1, 2, 2);
        graph.addEdge(1, 3, 4);
        graph.addEdge(2, 4, 1);
        graph.addEdge(3, 4, 5);

        Map<Integer, Integer> dijkDist = Dijkstra.dijkstra(graph, 0);
        Map<Integer, Integer> dagDist = DAGShortestPath.findShortestPath(graph, 0);

        for (int i = 0; i < 5; i++) {
            assertEquals(dijkDist.get(i), dagDist.get(i));
        }
    }

    @Test
    void testSingleVertex() {
        Graph graph = new Graph(1, true);

        Map<Integer, Integer> dist = DAGShortestPath.findShortestPath(graph, 0);

        assertEquals(0, dist.get(0));
    }
}
