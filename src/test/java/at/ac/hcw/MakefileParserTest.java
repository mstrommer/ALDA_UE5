package at.ac.hcw;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.junit.jupiter.api.Test;

class MakefileParserTest {
    @Test
    void parsesRulesIntoDependencyGraph() {
        String makefile = """
                app: a.o b.o
                a.o: a.c a.h
                b.o: b.c
                """;

        Graph graph = MakefileParser.parse(
                new ByteArrayInputStream(makefile.getBytes(StandardCharsets.UTF_8))
        );

        assertEquals(6, graph.size());
        assertTrue(containsNeighbor(graph.getNode("a.o"), "app"));
        assertTrue(containsNeighbor(graph.getNode("b.o"), "app"));
        assertTrue(containsNeighbor(graph.getNode("a.c"), "a.o"));
        assertTrue(containsNeighbor(graph.getNode("a.h"), "a.o"));
        assertTrue(containsNeighbor(graph.getNode("b.c"), "b.o"));
    }

    @Test
    void parsesProvidedResourceMakefile() {
        Graph graph = MakefileParser.parseDefaultMakefile();
        List<Node> order = TopologicalSort.sort(graph);

        assertTrue(indexOf(order, "tree.o") < indexOf(order, "libTrees.a"));
        assertTrue(indexOf(order, "element.o") < indexOf(order, "libTrees.a"));
        assertTrue(indexOf(order, "parser.o") < indexOf(order, "libParser.a"));
        assertTrue(indexOf(order, "libTrees.a") < indexOf(order, "treeApp"));
        assertTrue(indexOf(order, "libParser.a") < indexOf(order, "treeApp"));
        assertTrue(indexOf(order, "main.o") < indexOf(order, "treeApp"));
    }

    private boolean containsNeighbor(Node node, String neighborName) {
        for (Node neighbor : node.getNeighbors()) {
            if (neighbor.getName().equals(neighborName)) {
                return true;
            }
        }
        return false;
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
