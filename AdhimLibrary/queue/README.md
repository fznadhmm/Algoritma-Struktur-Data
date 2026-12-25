# queue

Implementasi **Queue** generik berprinsip **FIFO** (*First In First Out*) berbasis singly linked node dengan dua pointer: `front` (ujung keluar) dan `rear` (ujung masuk).

## File

| File | Keterangan |
|------|------------|
| `AdhimQueue.java` | Queue generik |

## Konsep & Invariant ADT

- `size == 0` jika dan hanya jika `front == null && rear == null`.
- Saat `size == 1`, `front == rear`.
- Saat elemen terakhir dihapus melalui `dequeue()`, `rear` ikut di-reset menjadi `null` agar state tetap konsisten.
- Tidak menggunakan file custom exception terpisah; `dequeue()`, `peek()`, dan `peekRear()` pada queue kosong melempar `IllegalStateException` bawaan Java.

## Method Publik

| Method | Deskripsi | Kompleksitas |
|--------|-----------|--------------|
| `void enqueue(T data)` | Menambahkan elemen ke belakang antrean | O(1) |
| `T dequeue()` | Menghapus dan mengembalikan elemen paling depan | O(1) |
| `T peek()` | Melihat elemen paling depan tanpa menghapus | O(1) |
| `T peekRear()` | Melihat elemen paling belakang tanpa menghapus | O(1) |
| `boolean contains(T data)` | Mengecek apakah elemen ada di antrean | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi status dan reset | O(1) |
| `String toString()` | Menampilkan isi dari depan ke belakang `[a, b, c]` | O(n) |

## Pemakaian Internal

`AdhimQueue` juga dipakai ulang oleh:
- `AdhimLibrary.tree.AdhimBinaryTree` (penyisipan & traversal level-order)
- `AdhimLibrary.tree.AdhimBST` (traversal level-order)
- `AdhimLibrary.graph.AdhimGraph` (traversal BFS)

## Contoh Singkat

```java
import AdhimLibrary.queue.AdhimQueue;

AdhimQueue<String> antrean = new AdhimQueue<>();
antrean.enqueue("Andi");
antrean.enqueue("Bima");
System.out.println(antrean.peek());     // Andi
System.out.println(antrean.peekRear()); // Bima
System.out.println(antrean.dequeue());  // Andi
```

Lihat contoh lengkapnya di [../demo/MainQueue.java](../demo/MainQueue.java).
