# tree

Package ini berisi dua struktur data pohon biner generik: binary tree biasa (`AdhimBinaryTree<T>`) dan Binary Search Tree (`AdhimBST<T extends Comparable<T>>`). Keduanya memanfaatkan `AdhimQueue` untuk operasi level-order (BFS).

## File

| File | Keterangan |
|------|------------|
| `AdhimBinaryTree.java` | Binary tree generik dengan penyisipan level-order |
| `AdhimBST.java` | Binary Search Tree generik |

## `AdhimBinaryTree<T>`

Tidak mensyaratkan `Comparable`, sehingga dapat menyimpan tipe data apa pun (termasuk duplikat dan `null`).

| Method | Deskripsi | Kompleksitas |
|--------|-----------|--------------|
| `void insert(T data)` | Menyisipkan elemen pada slot kosong pertama (level-order) | O(n) |
| `boolean contains(T data)` | Mengecek keberadaan elemen menggunakan BFS | O(n) |
| `String preorder()` / `inorder()` / `postorder()` / `levelOrder()` | Traversal pohon biner | O(n) |
| `int height()` | Tinggi pohon (kosong = 0, satu node = 1) | O(n) |
| `int countLeaves()` | Menghitung jumlah leaf node | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi status dan reset | O(1) |

## `AdhimBST<T extends Comparable<T>>`

### Invariant ADT
- Untuk setiap node `n`, seluruh nilai pada subpohon kiri `< n.data` dan seluruh nilai pada subpohon kanan `> n.data`.
- Nilai duplikat dan `null` ditolak oleh `insert()` (mengembalikan `false`).

| Method | Deskripsi | Kompleksitas (rata-rata) |
|--------|-----------|--------------------------|
| `boolean insert(T data)` | Menyisipkan nilai sesuai aturan BST | O(log n) |
| `boolean contains(T data)` | Mencari keberadaan nilai | O(log n) |
| `boolean delete(T data)` | Menghapus node (menangani kasus 0, 1, dan 2 anak dengan *inorder successor*) | O(log n) |
| `T findMin()` / `T findMax()` | Mengambil nilai terkecil / terbesar (`IllegalStateException` jika kosong) | O(log n) |
| `String preorder()` / `inorder()` / `postorder()` / `levelOrder()` | Traversal (`inorder` selalu terurut naik) | O(n) |
| `int height()` / `int countLeaves()` | Tinggi pohon dan jumlah leaf node | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi status dan reset | O(1) |

## Catatan

- `AdhimBST` bukan *self-balancing tree* (bukan AVL/Red-Black), sehingga pada input yang masuk secara terurut tinggi pohon bisa menjadi O(n).
- Lihat contoh penggunaan lengkap di [../demo/MainTree.java](../demo/MainTree.java).
