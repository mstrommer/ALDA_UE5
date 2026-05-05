package at.ac.hcw;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents a directed graph implemented with an adjacency list.
 * Nodes are managed by name and store their traversal state directly,
 * allowing classic DFS-based algorithms to be implemented without
 * additional helper structures.
 */
public class Graph {
    private final Map<String, Node> nodes = new LinkedHashMap<>();

    /**
     * Creates a node with the given name if it does not already exist.
     *
     * @param name the name of the node
     * @return the existing or newly created node
     */
    public Node addNode(String name) {
        return nodes.computeIfAbsent(name, Node::new);
    }

    /**
     * Adds a directed edge {@code from -> to}.
     * The direction matters because only {@code from} stores {@code to}
     * as an outgoing neighbor.
     *
     * @param from the start node of the directed edge
     * @param to the target node of the directed edge
     */
    public void addEdge(String from, String to) {
        Node fromNode = addNode(from);
        Node toNode = addNode(to);
        fromNode.addNeighbor(toNode);
    }

    /**
     * Returns the node with the given name or {@code null} if it does not exist.
     *
     * @param name the name of the requested node
     * @return the node or {@code null} if no such node exists
     */
    public Node getNode(String name) {
        return nodes.get(name);
    }

    /**
     * Returns all nodes in insertion order.
     *
     * @return an unmodifiable view of all nodes in the graph
     */
    public Collection<Node> getNodes() {
        return Collections.unmodifiableCollection(nodes.values());
    }

    /**
     * Returns the number of nodes in the graph.
     *
     * @return the number of nodes
     */
    public int size() {
        return nodes.size();
    }

    /**
     * Resets the traversal state of all nodes so the graph can be processed
     * again with DFS.
     */
    public void resetTraversalState() {
        for (Node node : nodes.values()) {
            node.setColor(NodeColor.WHITE);
            node.setDiscoveryTime(0);
            node.setFinishTime(0);
        }
    }

}
