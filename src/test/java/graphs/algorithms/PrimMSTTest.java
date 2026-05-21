package graphs.algorithms;

import graphs.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class PrimMSTTest {

    @Test
    void testSimpleMST() {
        Graph graph = new Graph(4, false);
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 3, 3);
        graph.addEdge(0, 3, 10);

        List<Edge> mst = PrimMST.primMST(graph, 0);

        assertEquals(3, mst.size());
        assertEquals(6, PrimMST.getTotalWeight(mst));
    }

    @Test
    void testTriangleMST() {
        Graph graph = new Graph(3, false);
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 2);
        graph.addEdge(0, 2, 3);

        List<Edge> mst = PrimMST.primMST(graph, 0);

        assertEquals(2, mst.size());
        assertEquals(3, PrimMST.getTotalWeight(mst));
    }

    @Test
    void testMSTEdgeCount() {
        Graph graph = new Graph(5, false);
        graph.addEdge(0, 1, 2);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 4);
        graph.addEdge(2, 4, 5);
        graph.addEdge(3, 4, 6);

        List<Edge> mst = PrimMST.primMST(graph, 0);

        assertEquals(4, mst.size());
    }

    @Test
    void testMSTPicksLighterEdge() {
        Graph graph = new Graph(3, false);
        graph.addEdge(0, 1, 10);
        graph.addEdge(0, 2, 1);
        graph.addEdge(1, 2, 5);

        List<Edge> mst = PrimMST.primMST(graph, 0);

        assertEquals(6, PrimMST.getTotalWeight(mst));
    }

    @Test
    void testSingleEdge() {
        Graph graph = new Graph(2, false);
        graph.addEdge(0, 1, 7);

        List<Edge> mst = PrimMST.primMST(graph, 0);

        assertEquals(1, mst.size());
        assertEquals(7, PrimMST.getTotalWeight(mst));
    }
}
