package graph;

import static org.junit.Assert.*;
import java.util.Map;
import java.util.Set;
import org.junit.Test;

public class GraphInstanceTest {

    // CHANGE THIS WHEN TESTING THE OTHER IMPLEMENTATION
    private Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph<String>();
        // return new ConcreteEdgesGraph<String>();
    }

    @Test
    public void testInitialVerticesEmpty() {
        Graph<String> g = emptyInstance();
        assertTrue(g.vertices().isEmpty());
    }

    @Test
    public void testAddVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertTrue(g.vertices().contains("A"));
    }

    @Test
    public void testAddVertexDuplicate() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertFalse(g.add("A"));
    }

    @Test
    public void testRemoveVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.remove("A"));
        assertFalse(g.remove("A"));
    }

    @Test
    public void testSetAddsVertices() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        assertTrue(g.vertices().contains("A"));
        assertTrue(g.vertices().contains("B"));
    }

    @Test
    public void testSetAddEdge() {
        Graph<String> g = emptyInstance();
        int prev = g.set("A", "B", 10);
        assertEquals(0, prev);
        assertEquals(Integer.valueOf(10), g.targets("A").get("B"));
    }

    @Test
    public void testSetUpdateEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 3);
        int prev = g.set("A", "B", 7);
        assertEquals(3, prev);
    }

    @Test
    public void testSetRemoveEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 4);
        int prev = g.set("A", "B", 0);
        assertEquals(4, prev);
        assertFalse(g.targets("A").containsKey("B"));
    }

    @Test
    public void testVerticesUnmodifiable() {
        Graph<String> g = emptyInstance();
        g.add("A");
        Set<String> vertices = g.vertices();
        try {
            vertices.add("X");
            fail("vertices() must return unmodifiable set");
        } catch (UnsupportedOperationException e) {
            // expected
        }
    }

    @Test
    public void testSourcesAndTargets() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 1);
        g.set("C", "B", 2);

        Map<String, Integer> sources = g.sources("B");
        assertEquals(2, sources.size());
        assertEquals(Integer.valueOf(1), sources.get("A"));
        assertEquals(Integer.valueOf(2), sources.get("C"));

        Map<String, Integer> targets = g.targets("A");
        assertEquals(Integer.valueOf(1), targets.get("B"));
    }
}
