package graph;

import java.util.*;

public class ConcreteEdgesGraph<L> implements Graph<L> {

    /**
     * AF(this) = graph with these vertices and Edge objects.
     * RI:
     *   - vertices != null
     *   - edges != null
     *   - each edge has valid endpoints in vertices
     *   - weights > 0
     */
    private final Set<L> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();

    private void checkRep() {
        assert vertices != null;
        assert edges != null;
        for (Edge e : edges) {
            assert vertices.contains((L)e.getSource());
            assert vertices.contains((L)e.getTarget());
            assert e.getWeight() > 0;
        }
    }

    @Override
    public boolean add(L vertex) {
        if (vertices.contains(vertex)) return false;
        vertices.add(vertex);
        checkRep();
        return true;
    }

    @Override
    public int set(L source, L target, int weight) {
        add(source);
        add(target);

        for (Edge e : edges) {
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                int prev = e.getWeight();
                edges.remove(e);
                if (weight > 0)
                    edges.add(new Edge((String)source, (String)target, weight));
                checkRep();
                return prev;
            }
        }

        if (weight > 0)
            edges.add(new Edge((String)source, (String)target, weight));

        checkRep();
        return 0;
    }

    @Override
    public boolean remove(L vertex) {
        if (!vertices.contains(vertex)) return false;

        vertices.remove(vertex);

        edges.removeIf(e ->
            e.getSource().equals(vertex) ||
            e.getTarget().equals(vertex)
        );

        checkRep();
        return true;
    }

    @Override
    public Set<L> vertices() {
        return Collections.unmodifiableSet(vertices);
    }

    @Override
    public Map<L, Integer> sources(L target) {
        Map<L,Integer> result = new HashMap<>();
        for (Edge e : edges)
            if (e.getTarget().equals(target))
                result.put((L)e.getSource(), e.getWeight());
        return Collections.unmodifiableMap(result);
    }

    @Override
    public Map<L, Integer> targets(L source) {
        Map<L,Integer> result = new HashMap<>();
        for (Edge e : edges)
            if (e.getSource().equals(source))
                result.put((L)e.getTarget(), e.getWeight());
        return Collections.unmodifiableMap(result);
    }

    @Override
    public String toString() {
        return "Vertices: " + vertices + "\nEdges: " + edges;
    }
}
