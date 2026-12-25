import AdhimLibrary.graph.AdhimGraph;

public class MainGraph {
    public static void main(String[] args) {
        System.out.println("=== Graf Tak Berarah (Berbobot) ===");
        AdhimGraph<String> g = new AdhimGraph<>();
        g.addEdge("A", "B", 2);
        g.addEdge("A", "C", 3);
        g.addEdge("B", "C", 1);
        g.addEdge("B", "D", 4);
        g.addEdge("C", "D", 5);

        System.out.println("Isi graph     : " + g);
        System.out.println("Vertex / Edge : " + g.vertexCount() + " / " + g.edgeCount());
        System.out.println("Tetangga A    : " + g.getNeighbors("A"));
        System.out.println("BFS dari A    : " + g.bfs("A"));
        System.out.println("DFS dari A    : " + g.dfs("A"));
        System.out.println("Dijkstra A    : " + g.dijkstra("A"));
        System.out.println("Jalur A -> D  : " + g.shortestPath("A", "D"));
        System.out.println("Prim A        : " + g.prim("A"));
        System.out.println("Kruskal       : " + g.kruskal());

        g.addEdge("E", "F", 1.5);
        System.out.println("Dijkstra +EF  : " + g.dijkstra("A"));
        System.out.println("Kruskal +EF   : " + g.kruskal());
        System.out.println("Jalur A -> F  : " + g.shortestPath("A", "F"));

        System.out.println("Hapus edge EF : " + g.removeEdge("E", "F") + " edgeCount=" + g.edgeCount());
        System.out.println("Hapus vertex F: " + g.removeVertex("F") + " vertexCount=" + g.vertexCount());

        g.clear();
        System.out.println("Setelah clear : vertex=" + g.vertexCount() + " edge=" + g.edgeCount());

        System.out.println();
        System.out.println("=== Graf Berarah (Directed) ===");
        AdhimGraph<String> dg = new AdhimGraph<>(true);
        dg.addEdge("S", "A", 4);
        dg.addEdge("S", "B", 1);
        dg.addEdge("B", "A", 2);
        dg.addEdge("A", "T", 1);
        dg.addEdge("B", "T", 6);

        System.out.println("Isi digraph   : " + dg);
        System.out.println("BFS dari S    : " + dg.bfs("S"));
        System.out.println("DFS dari S    : " + dg.dfs("S"));
        System.out.println("Dijkstra S    : " + dg.dijkstra("S"));
        System.out.println("Jalur S -> T  : " + dg.shortestPath("S", "T"));
        System.out.println("Jalur T -> S  : " + dg.shortestPath("T", "S"));
    }
}
