package at.ac.hcw;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a node in a directed graph.
 * Outgoing edges are stored as entries in the adjacency list.
 * The node also stores metadata required for depth-first search.
 */
public class Node {
    private final String name;
    private final List<Node> neighbors = new ArrayList<>();
    private NodeColor color = NodeColor.WHITE;
    private int discoveryTime;
    private int finishTime;

    /**
     * Creates a node with the given name.
     *
     * @param name the name of the node
     */
    public Node(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the node.
     *
     * @return the node name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns all outgoing neighbors of this node.
     *
     * @return an unmodifiable view of the node's adjacency list
     */
    public List<Node> getNeighbors() {
        return Collections.unmodifiableList(neighbors);
    }

    /**
     * Returns the current color of the node used by DFS.
     *
     * @return the current traversal color
     */
    public NodeColor getColor() {
        return color;
    }

    /**
     * Sets the color of the node used by DFS.
     *
     * @param color the new traversal color
     */
    public void setColor(NodeColor color) {
        this.color = color;
    }

    /**
     * Returns the discovery time of the node during DFS.
     *
     * @return the discovery time
     */
    public int getDiscoveryTime() {
        return discoveryTime;
    }

    /**
     * Sets the discovery time of the node during DFS.
     *
     * @param discoveryTime the discovery time
     */
    public void setDiscoveryTime(int discoveryTime) {
        this.discoveryTime = discoveryTime;
    }

    /**
     * Returns the finish time of the node during DFS.
     *
     * @return the finish time
     */
    public int getFinishTime() {
        return finishTime;
    }

    /**
     * Sets the finish time of the node during DFS.
     *
     * @param finishTime the finish time
     */
    public void setFinishTime(int finishTime) {
        this.finishTime = finishTime;
    }

    void addNeighbor(Node neighbor) {
        if (!neighbors.contains(neighbor)) {
            neighbors.add(neighbor);
        }
    }
}
