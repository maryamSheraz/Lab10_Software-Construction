package graph;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Map;
import graph.ConcreteVerticesGraph;


public class ConcreteVerticesGraphTest {

    private ConcreteVerticesGraph<String> makeGraph() {
        return new ConcreteVerticesGraph<>();
    }

    @Test
    public void testAddVertex() {
        ConcreteVerticesGraph<String> g = makeGraph();
        assertTrue(g.add("A"));
        assertFalse(g.add("A"));
        assertTrue(g.vertices().contains("A"));
    }

    @Test
    public void testSetAddsVertices() {
        ConcreteVerticesGraph<String> g = makeGraph();
        g.set("A", "B", 5);
        assertTrue(g.vertices().contains("A"));
        assertTrue(g.vertices().contains("B"));
    }

    @Test
    public void testSetAddUpdateRemoveEdge() {
        ConcreteVerticesGraph<String> g = makeGraph();

        // add edge
        int prev = g.set("A", "B", 3);
        assertEquals(0, prev);
        assertEquals(Integer.valueOf(3), g.targets("A").get("B"));

        // update edge
        prev = g.set("A", "B", 10);
        assertEquals(3, prev);
        assertEquals(Integer.valueOf(10), g.targets("A").get("B"));

        // remove edge
        prev = g.set("A", "B", 0);
        assertEquals(10, prev);
        assertFalse(g.targets("A").containsKey("B"));
    }

    @Test
    public void testRemoveVertexRemovesEdges() {
        ConcreteVerticesGraph<String> g = makeGraph();
        g.set("A", "B", 5);
        g.set("C", "A", 2);

        assertTrue(g.remove("A"));

        assertFalse(g.vertices().contains("A"));
        assertFalse(g.sources("B").containsKey("A"));
        assertFalse(g.targets("C").containsKey("A"));
    }

    @Test
    public void testSourcesTargets() {
        ConcreteVerticesGraph<String> g = makeGraph();
        g.set("A", "B", 4);
        g.set("C", "B", 7);

        Map<String,Integer> src = g.sources("B");
        assertEquals(2, src.size());
        assertEquals(Integer.valueOf(4), src.get("A"));
        assertEquals(Integer.valueOf(7), src.get("C"));

        Map<String,Integer> tgt = g.targets("A");
        assertEquals(Integer.valueOf(4), tgt.get("B"));
    }
}
