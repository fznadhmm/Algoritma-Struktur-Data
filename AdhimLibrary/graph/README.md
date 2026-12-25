# graph

Implementasi **Graph** berbobot generik (`AdhimGraph<T>`) berbasis adjacency list manual tanpa koleksi `java.util`.

## File

| File | Keterangan |
|------|------------|
| `AdhimGraph.java` | Graph berbobot generik (mendukung undirected maupun directed) |

## Desain & Fitur

- Default constructor `new AdhimGraph<>()` membuat **graf tak berarah**, sedangkan `new AdhimGraph<>(true)` membuat **graf berarah**.
- Bobot edge bertipe `double` (menerima angka bulat maupun desimal; angka bulat diformat tanpa `.0`).
- Graf sederhana: self-loop, edge duplikat pada arah yang sama, dan bobot `NaN` ditolak oleh `addEdge()`.
- Vertex yang belum terdaftar otomatis dibuat saat `addEdge()` dipanggil.
- **BFS** menggunakan `AdhimQueue`, **DFS** berjalan **iteratif** menggunakan `AdhimStack`.
- **Dijkstra** memeriksa agar tidak ada bobot negatif.
- **Kruskal** mengurutkan edge dengan **merge sort** (**O(E log E)**) dan mendeteksi siklus dengan **Union-Find** (*union by rank* + *path compression*).

## Method Publik

| Method | Deskripsi | Kompleksitas |
|--------|-----------|--------------|
| `boolean addVertex(T data)` / `hasVertex(T data)` | Menambah / mengecek vertex | O(V) |
| `boolean removeVertex(T data)` | Menghapus vertex beserta seluruh edge yang terhubung | O(V + E) |
| `boolean addEdge(T from, T to)` | Menambah edge berbobot default `1` | O(V + E) |
| `boolean addEdge(T from, T to, double weight)` | Menambah edge berbobot | O(V + E) |
| `boolean hasEdge(T from, T to)` / `removeEdge(T from, T to)` | Mengecek / menghapus edge | O(V + E) |
| `String getNeighbors(T data)` | Daftar tetangga `[B(2), C(3)]` | O(V + E) |
| `String bfs(T start)` | Traversal BFS | O(V + E) |
| `String dfs(T start)` | Traversal DFS iteratif | O(V + E) |
| `String dijkstra(T start)` | Jarak terpendek dari `start` ke semua vertex (`INF` jika tak terjangkau) | O(V²) |
| `String shortestPath(T start, T target)` | Jalur terpendek dan total biaya | O(V²) |
| `String prim(T start)` | MST dari `start` (khusus graf tak berarah) | O(V²) |
| `String kruskal()` | MST / spanning forest (khusus graf tak berarah) | O(E log E) |
| `boolean isDirected()` / `int vertexCount()` / `int edgeCount()` / `boolean isEmpty()` / `void clear()` | Informasi status dan reset | O(1) |

## Penanganan Error

- `dijkstra()` dan `shortestPath()` melempar `IllegalStateException` jika terdapat edge berbobot negatif.
- `prim()` dan `kruskal()` melempar `IllegalStateException` jika dipanggil pada graf berarah.
- Vertex awal yang tidak ditemukan menghasilkan `[]` (BFS/DFS/neighbors), `{}` (Dijkstra), `[] total=0` (Prim), atau `tidak ada jalur` (shortestPath).

## Contoh Singkat

```java
import AdhimLibrary.graph.AdhimGraph;

AdhimGraph<String> g = new AdhimGraph<>();
g.addEdge("A", "B", 2);
g.addEdge("B", "C", 1);
g.addEdge("A", "C", 4);

System.out.println(g.bfs("A"));             // [A, B, C]
System.out.println(g.shortestPath("A", "C")); // A -> B -> C (cost 3)
System.out.println(g.kruskal());            // [B-C(1), A-B(2)] total=3
```

Lihat contoh lengkap (graf tak berarah, komponen terpisah, hapus edge/vertex, dan graf berarah) di [../demo/MainGraph.java](../demo/MainGraph.java).
