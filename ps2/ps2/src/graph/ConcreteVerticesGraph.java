package graph;

import java.util.*;

public class ConcreteVerticesGraph<L> implements Graph<L> {

    /**
     * AF(this) = a directed weighted graph where:
     *   vertices = keys of adj
     *   edges = for each source s, adj.get(s).get(t) = weight(s,t)
     *
     * RI:
     *   - adj != null
     *   - no null keys
     *   - no null inner maps
     *   - all weights > 0
     */
    private final Map<L, Map<L, Integer>> adj = new HashMap<>();

    private void checkRep() {
        assert adj != null;
        for (L v : adj.keySet()) assert v != null;
        for (Map<L,Integer> m : adj.values()) {
            assert m != null;
            for (Integer w : m.values()) assert w > 0;
        }
    }

    @Override
    public boolean add(L vertex) {
        if (adj.containsKey(vertex)) return false;
        adj.put(vertex, new HashMap<>());
        checkRep();
        return true;
    }

    @Override
    public int set(L source, L target, int weight) {
        add(source);
        add(target);

        int prev = adj.get(source).getOrDefault(target, 0);

        if (weight == 0) {
            adj.get(source).remove(target);
        } else {
            adj.get(source).put(target, weight);
        }

        checkRep();
        return prev;
    }

    @Override
    public boolean remove(L vertex) {
        if (!adj.containsKey(vertex)) return false;

        adj.remove(vertex);
        for (Map<L,Integer> m : adj.values()) m.remove(vertex);

        checkRep();
        return true;
    }

    @Override
    public Set<L> vertices() {
        return Collections.unmodifiableSet(adj.keySet());
    }

    @Override
    public Map<L, Integer> sources(L target) {
        Map<L,Integer> result = new HashMap<>();
        for (L s : adj.keySet()) {
            Integer w = adj.get(s).get(target);
            if (w != null) result.put(s, w);
        }
        return Collections.unmodifiableMap(result);
    }

    @Override
    public Map<L, Integer> targets(L source) {
        if (!adj.containsKey(source)) return Collections.emptyMap();
        return Collections.unmodifiableMap(adj.get(source));
    }

    @Override
    public String toString() {
        return "Vertices: " + adj.keySet() + "\nEdges: " + adj.toString();
    }
}
