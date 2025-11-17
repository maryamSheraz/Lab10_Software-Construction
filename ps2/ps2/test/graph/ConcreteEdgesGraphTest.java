package graph;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Map;
import java.util.Set;

public class ConcreteEdgesGraphTest {

    private ConcreteEdgesGraph makeGraph() {
        return new ConcreteEdgesGraph();
    }

    @Test
    public void testAddVertex() {
        ConcreteEdgesGraph g = makeGraph();
        assertTrue(g.add("A"));
        assertFalse(g.add("A"));
        assertTrue(g.vertices().contains("A"));
    }

    @Test
    public void testSetAddsVertices() {
        ConcreteEdgesGraph g = makeGraph();
        g.set("X", "Y", 10);
        assertTrue(g.vertices().contains("X"));
        assertTrue(g.vertices().contains("Y"));
    }

    @Test
    public void testSetAddUpdateRemoveEdge() {
        ConcreteEdgesGraph g = makeGraph();

        // add
        int prev = g.set("A", "B", 5);
        assertEquals(0, prev);
        assertEquals(Integer.valueOf(5), g.targets("A").get("B"));

        // update
        prev = g.set("A", "B", 8);
        assertEquals(5, prev);
        assertEquals(Integer.valueOf(8), g.targets("A").get("B"));

        // remove
        prev = g.set("A", "B", 0);
        assertEquals(8, prev);
        assertFalse(g.targets("A").containsKey("B"));
    }

    @Test
    public void testRemoveVertex() {
        ConcreteEdgesGraph g = makeGraph();
        g.set("A", "B", 4);
        g.set("C", "A", 6);

        assertTrue(g.remove("A"));

        Set<String> verts = g.vertices();
        assertFalse(verts.contains("A"));

        assertFalse(g.sources("B").containsKey("A"));
        assertFalse(g.targets("C").containsKey("A"));
    }

    @Test
    public void testSourcesTargets() {
        ConcreteEdgesGraph g = makeGraph();
        g.set("A", "B", 3);
        g.set("C", "B", 9);

        Map<String,Integer> src = g.sources("B");
        assertEquals(2, src.size());
        assertEquals(Integer.valueOf(3), src.get("A"));
        assertEquals(Integer.valueOf(9), src.get("C"));

        Map<String,Integer> tgt = g.targets("A");
        assertEquals(1, tgt.size());
        assertEquals(Integer.valueOf(3), tgt.get("B"));
    }
}
