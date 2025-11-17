package graph;

import static org.junit.Assert.*;
import java.util.Set;
import org.junit.Test;

public class GraphStaticTest {
    
    @Test
    public void testEmptyVerticesEmpty() {
        Graph<String> g = Graph.empty();
        assertEquals("expected no vertices in an empty graph", 0, g.vertices().size());
    }

    @Test
    public void testEmptyOnDifferentInstances() {
        Graph<String> g1 = Graph.empty();
        Graph<String> g2 = Graph.empty();
        g1.add("A");
        assertFalse(g1.vertices().isEmpty());
        assertTrue(g2.vertices().isEmpty());
    }
}
