# Dokumentasi API — `AdhimLibrary`

Seluruh kelas di dalam `AdhimLibrary` dikemas pada `adhimlibrary.jar`, bebas dari `java.util`, dan tidak mencetak langsung ke konsol.

---

## 1. `AdhimLibrary.linkedlist.AdhimLinkedList<T>`

**Invariant ADT:**
- Saat `size == 0`, `head == null` dan `tail == null`.
- Saat `size == 1`, `head == tail`, `head.prev == null`, dan `tail.next == null`.
- Untuk setiap node `n`, jika `n.next != null` maka `n.next.prev == n`.

| Method | Keterangan | Kompleksitas |
|--------|------------|--------------|
| `void add(T data)` | Menambah elemen di akhir (alias `addLast`) | O(1) |
| `void addFirst(T data)` / `addLast(T data)` | Menambah elemen di awal / akhir | O(1) |
| `void addAt(int index, T data)` | Menyisipkan pada indeks `0..size` | O(n) |
| `T getFirst()` / `T getLast()` | Mengambil elemen ujung (`IllegalStateException` jika kosong) | O(1) |
| `T get(int index)` | Mengambil elemen pada indeks (traversal dari ujung terdekat) | O(n) |
| `T set(int index, T data)` | Mengganti elemen dan mengembalikan nilai lama | O(n) |
| `T removeFirst()` / `T removeLast()` | Menghapus elemen ujung (`IllegalStateException` jika kosong) | O(1) |
| `T removeAt(int index)` | Menghapus elemen pada indeks tertentu | O(n) |
| `boolean remove(T data)` | Menghapus kemunculan pertama `data` | O(n) |
| `boolean contains(T data)` / `int indexOf(T data)` | Cek keberadaan / indeks pertama (`-1` jika tidak ada) | O(n) |
| `void reverse()` | Membalik urutan elemen secara *in-place* | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi & reset | O(1) |
| `String toString()` / `String toReverseString()` | Format `[a, b, c]` dan `[c, b, a]` | O(n) |

---

## 2. `AdhimLibrary.stack.AdhimStack<T>`

**Invariant ADT:** `size == 0` ⇔ `top == null`. Elemen teratas selalu elemen terakhir yang di-`push` (LIFO).

| Method | Keterangan | Kompleksitas |
|--------|------------|--------------|
| `void push(T data)` | Menambah elemen di puncak | O(1) |
| `T pop()` / `T peek()` | Ambil+hapus / lihat puncak (`IllegalStateException` jika kosong) | O(1) |
| `boolean contains(T data)` / `int search(T data)` | Cek / posisi berbasis 1 dari puncak (`-1` jika tidak ada) | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi & reset | O(1) |
| `String toString()` | Format iteratif `top [c, b, a] bottom` | O(n) |

---

## 3. `AdhimLibrary.stack.InfixToPostfix`

Utilitas konversi notasi ekspresi berbasis `AdhimStack<Character>`.

| Method | Keterangan | Kompleksitas |
|--------|------------|--------------|
| `static String convert(String infix)` | Mengubah ekspresi infix ke postfix (dipisah spasi). Mendukung huruf, angka multi-digit, `_`, `.`, kurung `()`, dan operator `+`, `-`, `*`, `/`, `%`, `^` (*right-associative*). Melempar `IllegalArgumentException` jika sintaks tidak valid. | O(n) |

---

## 4. `AdhimLibrary.queue.AdhimQueue<T>`

**Invariant ADT:** `size == 0` ⇔ `front == null && rear == null`; saat `size == 1`, `front == rear`.

| Method | Keterangan | Kompleksitas |
|--------|------------|--------------|
| `void enqueue(T data)` | Menambah elemen ke belakang | O(1) |
| `T dequeue()` | Mengambil elemen depan (`IllegalStateException` jika kosong) | O(1) |
| `T peek()` / `T peekRear()` | Melihat elemen depan / belakang (`IllegalStateException` jika kosong) | O(1) |
| `boolean contains(T data)` | Mengecek keberadaan elemen | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi & reset | O(1) |
| `String toString()` | Format `[a, b, c]` (depan ke belakang) | O(n) |

---

## 5. `AdhimLibrary.sorting.*`

Kelas: `BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, `QuickSort`.

Signature umum di setiap kelas:
- `static <T extends Comparable<T>> void sort(T[] data)` (ascending)
- `static <T extends Comparable<T>> void sort(T[] data, boolean ascending)`
- `static void sort(int[] data)` (ascending)
- `static void sort(double[] data)` (ascending)

`QuickSort` juga menyediakan `sort(T[] data, int low, int high, boolean ascending)`.

| Kelas | Strategi | Terbaik | Rata-rata | Terburuk | Ruang | Stabil |
|-------|----------|---------|-----------|----------|-------|--------|
| `BubbleSort` | Early-exit flag | O(n) | O(n²) | O(n²) | O(1) | Ya |
| `SelectionSort` | Min/max swap (≤ n - 1 swap) | O(n²) | O(n²) | O(n²) | O(1) | Tidak |
| `InsertionSort` | Geser elemen terurut | O(n) | O(n²) | O(n²) | O(1) | Ya |
| `ShellSort` | Deret gap Knuth (`3h + 1`) | O(n log n) | ~O(n^1.25) | O(n^1.5) | O(1) | Tidak |
| `MergeSort` | Top-down, 1 buffer pakai ulang (tanpa `System.arraycopy`) | O(n log n) | O(n log n) | O(n log n) | O(n) | Ya |
| `QuickSort` | Hoare + median-of-three | O(n log n) | O(n log n) | O(n²) | O(log n) | Tidak |

---

## 6. `AdhimLibrary.tree.AdhimBinaryTree<T>` dan `AdhimBST<T extends Comparable<T>>`

### `AdhimBinaryTree<T>`
| Method | Keterangan | Kompleksitas |
|--------|------------|--------------|
| `void insert(T data)` | Menyisipkan pada slot kosong pertama (level-order) | O(n) |
| `boolean contains(T data)` | Pencarian BFS | O(n) |
| `String preorder()` / `inorder()` / `postorder()` / `levelOrder()` | Empat urutan traversal | O(n) |
| `int height()` / `int countLeaves()` | Tinggi (kosong=0, 1 node=1) dan jumlah leaf | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi & reset | O(1) |

### `AdhimBST<T extends Comparable<T>>`
**Invariant:** Subpohon kiri `< node.data`, subpohon kanan `> node.data`; duplikat dan `null` diabaikan.

| Method | Keterangan | Kompleksitas (rata-rata) |
|--------|------------|--------------------------|
| `boolean insert(T data)` | Tambah nilai (`false` jika duplikat/`null`) | O(log n) |
| `boolean contains(T data)` | Cari nilai | O(log n) |
| `boolean delete(T data)` | Hapus node (0, 1, atau 2 anak) | O(log n) |
| `T findMin()` / `T findMax()` | Nilai terkecil / terbesar (`IllegalStateException` jika kosong) | O(log n) |
| `String preorder()` / `inorder()` / `postorder()` / `levelOrder()` | Empat traversal (`inorder` selalu terurut) | O(n) |
| `int height()` / `int countLeaves()` | Informasi bentuk tree | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi & reset | O(1) |

---

## 7. `AdhimLibrary.graph.AdhimGraph<T>`

**Invariant:** Tidak ada self-loop maupun edge duplikat pada arah yang sama; pada graf tak berarah edge tersimpan simetris di adjacency list namun dicatat sekali di `edgeHead`.

| Method | Keterangan | Kompleksitas |
|--------|------------|--------------|
| `AdhimGraph()` / `AdhimGraph(boolean directed)` | Konstruktor tak berarah / berarah | O(1) |
| `boolean addVertex(T data)` / `hasVertex(T data)` | Tambah / cek vertex | O(V) |
| `boolean removeVertex(T data)` | Hapus vertex beserta seluruh edge terkait | O(V + E) |
| `boolean addEdge(T from, T to)` / `addEdge(T from, T to, double weight)` | Tambah edge (bobot default `1`) | O(V + E) |
| `boolean hasEdge(T from, T to)` / `removeEdge(T from, T to)` | Cek / hapus edge | O(V + E) |
| `String getNeighbors(T data)` | Daftar tetangga `[B(2), C(3)]` | O(V + E) |
| `String bfs(T start)` | BFS (`AdhimQueue`) | O(V + E) |
| `String dfs(T start)` | DFS iteratif (`AdhimStack`) | O(V + E) |
| `String dijkstra(T start)` | Jarak terpendek (tolak bobot negatif) | O(V²) |
| `String shortestPath(T start, T target)` | Jalur dan total biaya | O(V²) |
| `String prim(T start)` | MST dari `start` (khusus undirected) | O(V²) |
| `String kruskal()` | MST / forest (khusus undirected, Union-Find + merge sort) | O(E log E) |
| `boolean isDirected()` / `int vertexCount()` / `int edgeCount()` / `boolean isEmpty()` / `void clear()` | Informasi & reset | O(1) |
