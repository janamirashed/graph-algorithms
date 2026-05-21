package graphs.algorithms;

import graphs.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class KruskalMSTTest {

    @Test
    void testSimpleMST() {
        Graph graph = new Graph(4, false);
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 3, 3);
        graph.addEdge(0, 3, 10);

        List<Edge> mst = KruskalMST.kruskalMST(graph);

        assertEquals(3, mst.size());
        assertEquals(6, KruskalMST.getTotalWeight(mst));
    }

    @Test
    void testTriangleMST() {
        Graph graph = new Graph(3, false);
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 2);
        graph.addEdge(0, 2, 3);

        List<Edge> mst = KruskalMST.kruskalMST(graph);

        assertEquals(2, mst.size());
        assertEquals(3, KruskalMST.getTotalWeight(mst));
    }

    @Test
    void testPrimAndKruskalSameWeight() {
        Graph graph = new Graph(5, false);
        graph.addEdge(0, 1, 2);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 4);
        graph.addEdge(2, 4, 5);
        graph.addEdge(3, 4, 6);

        List<Edge> primMst = PrimMST.primMST(graph, 0);
        List<Edge> kruskalMst = KruskalMST.kruskalMST(graph);

        assertEquals(PrimMST.getTotalWeight(primMst), KruskalMST.getTotalWeight(kruskalMst));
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

        List<Edge> mst = KruskalMST.kruskalMST(graph);

        assertEquals(4, mst.size());
    }

    @Test
    void testSingleEdge() {
        Graph graph = new Graph(2, false);
        graph.addEdge(0, 1, 7);

        List<Edge> mst = KruskalMST.kruskalMST(graph);

        assertEquals(1, mst.size());
        assertEquals(7, KruskalMST.getTotalWeight(mst));
    }
}
