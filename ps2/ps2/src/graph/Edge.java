package graph;

/**
 * Immutable weighted directed edge.
 *
 * Abstraction Function (AF):
 *   AF(this) = a directed edge from 'source' to 'target' with weight 'weight'.
 *
 * Representation Invariant (RI):
 *   - source != null
 *   - target != null
 *   - weight >= 0
 *
 * Rep Exposure:
 *   - All fields are private and final.
 *   - No setters.
 *   - Returned values are immutable (String + int).
 *   => therefore no rep exposure.
 */
public class Edge {

    private final String source;
    private final String target;
    private final int weight;

    /**
     * Create a new Edge.
     * @param source - source vertex label (non-null)
     * @param target - target vertex label (non-null)
     * @param weight - nonnegative weight
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Edge(String source, String target, int weight) {
        if (source == null)
            throw new IllegalArgumentException("source cannot be null");
        if (target == null)
            throw new IllegalArgumentException("target cannot be null");
        if (weight < 0)
            throw new IllegalArgumentException("weight cannot be negative");

        this.source = source;
        this.target = target;
        this.weight = weight;

        checkRep();
    }

    /**
     * Check representation invariant.
     */
    private void checkRep() {
        assert source != null : "source must not be null";
        assert target != null : "target must not be null";
        assert weight >= 0 : "weight must be non-negative";
    }

    /**
     * @return source vertex of this edge
     */
    public String getSource() {
        return source;
    }

    /**
     * @return target vertex of this edge
     */
    public String getTarget() {
        return target;
    }

    /**
     * @return weight of this edge
     */
    public int getWeight() {
        return weight;
    }

    /**
     * @return a readable representation: "A -> B (10)"
     */
    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
}
