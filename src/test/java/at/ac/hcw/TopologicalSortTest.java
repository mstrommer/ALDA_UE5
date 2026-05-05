package at.ac.hcw;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class TopologicalSortTest {
    @Test
    void sortsDirectedAcyclicGraph() {
        Graph graph = new Graph();
        graph.addEdge("grammar.g", "parser.c");
        graph.addEdge("grammar.g", "lexer.c");
        graph.addEdge("parser.c", "parser.o");
        graph.addEdge("lexer.c", "lexer.o");
        graph.addEdge("parser.o", "libParser.a");
        graph.addEdge("lexer.o", "libParser.a");

        List<Node> order = TopologicalSort.sort(graph);

        assertTrue(indexOf(order, "grammar.g") < indexOf(order, "parser.c"));
        assertTrue(indexOf(order, "grammar.g") < indexOf(order, "lexer.c"));
        assertTrue(indexOf(order, "parser.c") < indexOf(order, "parser.o"));
        assertTrue(indexOf(order, "lexer.c") < indexOf(order, "lexer.o"));
        assertTrue(indexOf(order, "parser.o") < indexOf(order, "libParser.a"));
        assertTrue(indexOf(order, "lexer.o") < indexOf(order, "libParser.a"));
    }

    @Test
    void storesClassicDfsTimesOnNodes() {
        Graph graph = new Graph();
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");

        TopologicalSort.sort(graph);

        Node nodeA = graph.getNode("A");
        Node nodeB = graph.getNode("B");
        Node nodeC = graph.getNode("C");

        assertEquals(NodeColor.BLACK, nodeA.getColor());
        assertEquals(NodeColor.BLACK, nodeB.getColor());
        assertEquals(NodeColor.BLACK, nodeC.getColor());
        assertTrue(nodeA.getDiscoveryTime() < nodeA.getFinishTime());
        assertTrue(nodeB.getDiscoveryTime() < nodeB.getFinishTime());
        assertTrue(nodeC.getDiscoveryTime() < nodeC.getFinishTime());
        assertTrue(nodeA.getDiscoveryTime() < nodeB.getDiscoveryTime());
        assertTrue(nodeB.getDiscoveryTime() < nodeC.getDiscoveryTime());
        assertTrue(nodeC.getFinishTime() < nodeB.getFinishTime());
        assertTrue(nodeB.getFinishTime() < nodeA.getFinishTime());
    }

    @Test
    void throwsForCycles() {
        Graph graph = new Graph();
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "A");

        assertThrows(IllegalStateException.class, () -> TopologicalSort.sort(graph));
    }

    private int indexOf(List<Node> order, String name) {
        for (int i = 0; i < order.size(); i++) {
            if (order.get(i).getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }
}
