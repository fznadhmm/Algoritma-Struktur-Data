package AdhimLibrary.graph;

import AdhimLibrary.queue.AdhimQueue;
import AdhimLibrary.stack.AdhimStack;

/**
 * Implementasi Graph berbobot generik berbasis adjacency list manual.
 * Mendukung graf tak berarah (default) maupun berarah (AdhimGraph(true)).
 *
 * Algoritma yang tersedia: BFS, DFS (iteratif), Dijkstra, Shortest Path,
 * Prim MST, dan Kruskal MST (merge sort O(E log E) + Union-Find).
 *
 * @param <T> tipe data label vertex
 */
public class AdhimGraph<T> {

    private static final double INF = Double.POSITIVE_INFINITY;

    private static class Vertex<T> {
        T data;
        AdjEdge<T> adjHead;
        Vertex<T> next;

        boolean visited;
        double dist;
        Vertex<T> parent;
        Vertex<T> ufParent;
        int ufRank;

        Vertex(T data) {
            this.data = data;
        }
    }

    private static class AdjEdge<T> {
        Vertex<T> to;
        double weight;
        AdjEdge<T> next;

        AdjEdge(Vertex<T> to, double weight, AdjEdge<T> next) {
            this.to = to;
            this.weight = weight;
            this.next = next;
        }
    }

    private static class EdgeRecord<T> {
        Vertex<T> from;
        Vertex<T> to;
        double weight;
        EdgeRecord<T> next;

        EdgeRecord(Vertex<T> from, Vertex<T> to, double weight, EdgeRecord<T> next) {
            this.from = from;
            this.to = to;
            this.weight = weight;
            this.next = next;
        }
    }

    private final boolean directed;
    private Vertex<T> vertexHead;
    private Vertex<T> vertexTail;
    private EdgeRecord<T> edgeHead;
    private int vertexCount;
    private int edgeCount;

    public AdhimGraph() {
        this(false);
    }

    public AdhimGraph(boolean directed) {
        this.directed = directed;
        this.vertexHead = null;
        this.vertexTail = null;
        this.edgeHead = null;
        this.vertexCount = 0;
        this.edgeCount = 0;
    }

    public boolean isDirected() {
        return directed;
    }

    public boolean addVertex(T data) {
        if (findVertex(data) != null) {
            return false;
        }
        appendVertex(data);
        return true;
    }

    public boolean hasVertex(T data) {
        return findVertex(data) != null;
    }

    public boolean removeVertex(T data) {
        Vertex<T> target = findVertex(data);
        if (target == null) {
            return false;
        }

        if (vertexHead == target) {
            vertexHead = target.next;
            if (vertexHead == null) {
                vertexTail = null;
            }
        } else {
            Vertex<T> prev = vertexHead;
            while (prev.next != null && prev.next != target) {
                prev = prev.next;
            }
            if (prev.next == target) {
                prev.next = target.next;
                if (target == vertexTail) {
                    vertexTail = prev;
                }
            }
        }
        vertexCount--;

        Vertex<T> v = vertexHead;
        while (v != null) {
            removeAdjEdge(v, target);
            v = v.next;
        }

        EdgeRecord<T> prevRec = null;
        EdgeRecord<T> curRec = edgeHead;
        while (curRec != null) {
            if (curRec.from == target || curRec.to == target) {
                if (prevRec == null) {
                    edgeHead = curRec.next;
                } else {
                    prevRec.next = curRec.next;
                }
                edgeCount--;
            } else {
                prevRec = curRec;
            }
            curRec = curRec.next;
        }
        return true;
    }

    public boolean addEdge(T from, T to) {
        return addEdge(from, to, 1.0);
    }

    public boolean addEdge(T from, T to, double weight) {
        if (isEqual(from, to) || weight != weight) {
            return false;
        }
        if (hasEdge(from, to)) {
            return false;
        }

        Vertex<T> vFrom = findOrCreateVertex(from);
        Vertex<T> vTo = findOrCreateVertex(to);

        appendAdjEdge(vFrom, vTo, weight);
        if (!directed) {
            appendAdjEdge(vTo, vFrom, weight);
        }

        edgeHead = new EdgeRecord<>(vFrom, vTo, weight, edgeHead);
        edgeCount++;
        return true;
    }

    public boolean hasEdge(T from, T to) {
        Vertex<T> vFrom = findVertex(from);
        Vertex<T> vTo = findVertex(to);
        if (vFrom == null || vTo == null) {
            return false;
        }
        AdjEdge<T> e = vFrom.adjHead;
        while (e != null) {
            if (e.to == vTo) {
                return true;
            }
            e = e.next;
        }
        return false;
    }

    public boolean removeEdge(T from, T to) {
        Vertex<T> vFrom = findVertex(from);
        Vertex<T> vTo = findVertex(to);
        if (vFrom == null || vTo == null) {
            return false;
        }

        if (!removeAdjEdge(vFrom, vTo)) {
            return false;
        }
        if (!directed) {
            removeAdjEdge(vTo, vFrom);
        }

        EdgeRecord<T> prevRec = null;
        EdgeRecord<T> curRec = edgeHead;
        while (curRec != null) {
            boolean matchDirect = (curRec.from == vFrom && curRec.to == vTo);
            boolean matchReverse = (!directed && curRec.from == vTo && curRec.to == vFrom);
            if (matchDirect || matchReverse) {
                if (prevRec == null) {
                    edgeHead = curRec.next;
                } else {
                    prevRec.next = curRec.next;
                }
                edgeCount--;
                break;
            }
            prevRec = curRec;
            curRec = curRec.next;
        }
        return true;
    }

    public String getNeighbors(T data) {
        Vertex<T> v = findVertex(data);
        if (v == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        AdjEdge<T> e = v.adjHead;
        while (e != null) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(e.to.data).append("(").append(formatWeight(e.weight)).append(")");
            e = e.next;
        }
        return sb.append("]").toString();
    }

    public String bfs(T start) {
        Vertex<T> s = findVertex(start);
        if (s == null) {
            return "[]";
        }
        resetState();

        AdhimQueue<Vertex<T>> queue = new AdhimQueue<>();
        StringBuilder sb = new StringBuilder("[");
        s.visited = true;
        queue.enqueue(s);

        while (!queue.isEmpty()) {
            Vertex<T> current = queue.dequeue();
            appendCsv(sb, current.data);

            AdjEdge<T> e = current.adjHead;
            while (e != null) {
                if (!e.to.visited) {
                    e.to.visited = true;
                    queue.enqueue(e.to);
                }
                e = e.next;
            }
        }
        return sb.append("]").toString();
    }

    public String dfs(T start) {
        Vertex<T> s = findVertex(start);
        if (s == null) {
            return "[]";
        }
        resetState();

        AdhimStack<Vertex<T>> stack = new AdhimStack<>();
        StringBuilder sb = new StringBuilder("[");
        stack.push(s);

        while (!stack.isEmpty()) {
            Vertex<T> current = stack.pop();
            if (current.visited) {
                continue;
            }
            current.visited = true;
            appendCsv(sb, current.data);

            AdhimStack<Vertex<T>> temp = new AdhimStack<>();
            AdjEdge<T> e = current.adjHead;
            while (e != null) {
                if (!e.to.visited) {
                    temp.push(e.to);
                }
                e = e.next;
            }
            while (!temp.isEmpty()) {
                stack.push(temp.pop());
            }
        }
        return sb.append("]").toString();
    }

    public String dijkstra(T start) {
        Vertex<T> s = findVertex(start);
        if (s == null) {
            return "{}";
        }
        ensureNonNegativeWeights();
        runDijkstra(s);

        StringBuilder sb = new StringBuilder("{");
        Vertex<T> v = vertexHead;
        while (v != null) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(v.data).append("=").append(v.dist == INF ? "INF" : formatWeight(v.dist));
            v = v.next;
        }
        return sb.append("}").toString();
    }

    public String shortestPath(T start, T target) {
        Vertex<T> s = findVertex(start);
        Vertex<T> t = findVertex(target);
        if (s == null || t == null) {
            return "tidak ada jalur";
        }
        ensureNonNegativeWeights();
        runDijkstra(s);

        if (t.dist == INF) {
            return "tidak ada jalur";
        }

        AdhimStack<T> path = new AdhimStack<>();
        Vertex<T> current = t;
        while (current != null) {
            path.push(current.data);
            current = current.parent;
        }

        StringBuilder sb = new StringBuilder();
        while (!path.isEmpty()) {
            sb.append(path.pop());
            if (!path.isEmpty()) {
                sb.append(" -> ");
            }
        }
        return sb.append(" (cost ").append(formatWeight(t.dist)).append(")").toString();
    }

    public String prim(T start) {
        if (directed) {
            throw new IllegalStateException("Algoritma Prim hanya berlaku untuk graf tak berarah");
        }
        Vertex<T> s = findVertex(start);
        if (s == null) {
            return "[] total=0";
        }

        resetState();
        s.dist = 0;

        StringBuilder sb = new StringBuilder("[");
        double totalWeight = 0;

        while (true) {
            Vertex<T> u = findMinUnvisited();
            if (u == null || u.dist == INF) {
                break;
            }
            u.visited = true;

            if (u.parent != null) {
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(u.parent.data)
                  .append("-")
                  .append(u.data)
                  .append("(")
                  .append(formatWeight(u.dist))
                  .append(")");
                totalWeight += u.dist;
            }

            AdjEdge<T> e = u.adjHead;
            while (e != null) {
                if (!e.to.visited && e.weight < e.to.dist) {
                    e.to.dist = e.weight;
                    e.to.parent = u;
                }
                e = e.next;
            }
        }
        return sb.append("] total=").append(formatWeight(totalWeight)).toString();
    }

    @SuppressWarnings("unchecked")
    public String kruskal() {
        if (directed) {
            throw new IllegalStateException("Algoritma Kruskal hanya berlaku untuk graf tak berarah");
        }
        if (edgeCount == 0) {
            return "[] total=0";
        }

        resetState();

        EdgeRecord<T>[] edges = new EdgeRecord[edgeCount];
        EdgeRecord<T> cur = edgeHead;
        int idx = 0;
        while (cur != null) {
            edges[idx++] = cur;
            cur = cur.next;
        }

        EdgeRecord<T>[] buffer = new EdgeRecord[edgeCount];
        mergeSortEdges(edges, buffer, 0, edgeCount - 1);

        StringBuilder sb = new StringBuilder("[");
        double totalWeight = 0;

        for (int i = 0; i < edges.length; i++) {
            EdgeRecord<T> edge = edges[i];
            Vertex<T> rootA = findSet(edge.from);
            Vertex<T> rootB = findSet(edge.to);
            if (rootA != rootB) {
                unionSets(rootA, rootB);
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(edge.from.data)
                  .append("-")
                  .append(edge.to.data)
                  .append("(")
                  .append(formatWeight(edge.weight))
                  .append(")");
                totalWeight += edge.weight;
            }
        }
        return sb.append("] total=").append(formatWeight(totalWeight)).toString();
    }

    public int vertexCount() {
        return vertexCount;
    }

    public int edgeCount() {
        return edgeCount;
    }

    public boolean isEmpty() {
        return vertexCount == 0;
    }

    public void clear() {
        vertexHead = null;
        vertexTail = null;
        edgeHead = null;
        vertexCount = 0;
        edgeCount = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        Vertex<T> v = vertexHead;
        while (v != null) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(v.data).append("=").append(getNeighbors(v.data));
            v = v.next;
        }
        return sb.append("}").toString();
    }

    private void runDijkstra(Vertex<T> start) {
        resetState();
        start.dist = 0;

        while (true) {
            Vertex<T> u = findMinUnvisited();
            if (u == null || u.dist == INF) {
                break;
            }
            u.visited = true;

            AdjEdge<T> e = u.adjHead;
            while (e != null) {
                if (!e.to.visited) {
                    double candidate = u.dist + e.weight;
                    if (candidate < e.to.dist) {
                        e.to.dist = candidate;
                        e.to.parent = u;
                    }
                }
                e = e.next;
            }
        }
    }

    private void ensureNonNegativeWeights() {
        EdgeRecord<T> cur = edgeHead;
        while (cur != null) {
            if (cur.weight < 0) {
                throw new IllegalStateException("Dijkstra tidak mendukung bobot negatif");
            }
            cur = cur.next;
        }
    }

    private void resetState() {
        Vertex<T> v = vertexHead;
        while (v != null) {
            v.visited = false;
            v.dist = INF;
            v.parent = null;
            v.ufParent = v;
            v.ufRank = 0;
            v = v.next;
        }
    }

    private Vertex<T> findMinUnvisited() {
        Vertex<T> best = null;
        Vertex<T> v = vertexHead;
        while (v != null) {
            if (!v.visited && (best == null || v.dist < best.dist)) {
                best = v;
            }
            v = v.next;
        }
        return best;
    }

    private Vertex<T> findSet(Vertex<T> v) {
        if (v.ufParent != v) {
            v.ufParent = findSet(v.ufParent);
        }
        return v.ufParent;
    }

    private void unionSets(Vertex<T> rootA, Vertex<T> rootB) {
        if (rootA.ufRank < rootB.ufRank) {
            rootA.ufParent = rootB;
        } else if (rootA.ufRank > rootB.ufRank) {
            rootB.ufParent = rootA;
        } else {
            rootB.ufParent = rootA;
            rootA.ufRank++;
        }
    }

    private void mergeSortEdges(EdgeRecord<T>[] edges, EdgeRecord<T>[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortEdges(edges, buffer, left, mid);
        mergeSortEdges(edges, buffer, mid + 1, right);

        for (int k = left; k <= right; k++) {
            buffer[k] = edges[k];
        }
        int i = left;
        int j = mid + 1;
        int idx = left;
        while (i <= mid && j <= right) {
            if (buffer[i].weight <= buffer[j].weight) {
                edges[idx++] = buffer[i++];
            } else {
                edges[idx++] = buffer[j++];
            }
        }
        while (i <= mid) {
            edges[idx++] = buffer[i++];
        }
    }

    private Vertex<T> findVertex(T data) {
        Vertex<T> v = vertexHead;
        while (v != null) {
            if (isEqual(v.data, data)) {
                return v;
            }
            v = v.next;
        }
        return null;
    }

    private Vertex<T> findOrCreateVertex(T data) {
        Vertex<T> found = findVertex(data);
        if (found != null) {
            return found;
        }
        return appendVertex(data);
    }

    private Vertex<T> appendVertex(T data) {
        Vertex<T> newVertex = new Vertex<>(data);
        if (vertexTail == null) {
            vertexHead = newVertex;
            vertexTail = newVertex;
        } else {
            vertexTail.next = newVertex;
            vertexTail = newVertex;
        }
        vertexCount++;
        return newVertex;
    }

    private void appendAdjEdge(Vertex<T> from, Vertex<T> to, double weight) {
        AdjEdge<T> newEdge = new AdjEdge<>(to, weight, null);
        if (from.adjHead == null) {
            from.adjHead = newEdge;
            return;
        }
        AdjEdge<T> cur = from.adjHead;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = newEdge;
    }

    private boolean removeAdjEdge(Vertex<T> from, Vertex<T> to) {
        AdjEdge<T> prev = null;
        AdjEdge<T> cur = from.adjHead;
        while (cur != null) {
            if (cur.to == to) {
                if (prev == null) {
                    from.adjHead = cur.next;
                } else {
                    prev.next = cur.next;
                }
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    private void appendCsv(StringBuilder sb, T value) {
        if (sb.length() > 1) {
            sb.append(", ");
        }
        sb.append(value);
    }

    private String formatWeight(double weight) {
        if (weight != INF && weight != -INF && (long) weight == weight) {
            return String.valueOf((long) weight);
        }
        return String.valueOf(weight);
    }

    private boolean isEqual(T a, T b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }
}
