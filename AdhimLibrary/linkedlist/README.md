# linkedlist

Implementasi **Doubly Linked List** generik (`AdhimLinkedList<T>`) berbasis node yang menyimpan pointer `prev` dan `next`, serta pointer `head` dan `tail` untuk akses cepat di kedua ujung.

## File

| File | Keterangan |
|------|------------|
| `AdhimLinkedList.java` | Doubly linked list generik |

## Konsep & Invariant ADT

- Saat `size == 0`, maka `head == null` dan `tail == null`.
- Saat `size == 1`, maka `head == tail`, `head.prev == null`, dan `tail.next == null`.
- Untuk setiap node `n`, jika `n.next != null`, maka `n.next.prev == n`.
- Nilai `size` disimpan sebagai field sehingga `size()` dan `isEmpty()` selalu **O(1)**.

## Method Publik

| Method | Deskripsi | Kompleksitas |
|--------|-----------|--------------|
| `void add(T data)` | Menambahkan elemen di akhir (alias `addLast`) | O(1) |
| `void addFirst(T data)` | Menambahkan elemen di awal | O(1) |
| `void addLast(T data)` | Menambahkan elemen di akhir | O(1) |
| `void addAt(int index, T data)` | Menyisipkan elemen pada indeks `0..size` | O(n) |
| `T getFirst()` / `T getLast()` | Mengambil elemen pertama / terakhir | O(1) |
| `T get(int index)` | Mengambil elemen pada indeks tertentu | O(n) |
| `T set(int index, T data)` | Mengganti nilai pada indeks tertentu dan mengembalikan nilai lama | O(n) |
| `T removeFirst()` / `T removeLast()` | Menghapus dan mengembalikan elemen ujung | O(1) |
| `T removeAt(int index)` | Menghapus elemen pada indeks tertentu | O(n) |
| `boolean remove(T data)` | Menghapus kemunculan pertama dari `data` | O(n) |
| `boolean contains(T data)` | Mengecek apakah elemen ada di dalam list | O(n) |
| `int indexOf(T data)` | Indeks kemunculan pertama, atau `-1` jika tidak ada | O(n) |
| `void reverse()` | Membalik urutan elemen secara *in-place* | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi status dan reset | O(1) |
| `String toString()` | Menampilkan isi dari depan ke belakang `[a, b, c]` | O(n) |
| `String toReverseString()` | Menampilkan isi dari belakang ke depan `[c, b, a]` | O(n) |

## Penanganan Error

- `getFirst()`, `getLast()`, `removeFirst()`, `removeLast()` pada list kosong melempar `IllegalStateException`.
- `addAt()`, `get()`, `set()`, `removeAt()` dengan indeks di luar batas melempar `IndexOutOfBoundsException`.
- `remove(data)` dan `contains(data)` tidak melempar exception; mengembalikan `boolean`.

## Contoh Singkat

```java
import AdhimLibrary.linkedlist.AdhimLinkedList;

AdhimLinkedList<String> list = new AdhimLinkedList<>();
list.add("Budi");
list.addFirst("Ani");
list.addAt(2, "Citra");
System.out.println(list);                  // [Ani, Budi, Citra]
System.out.println(list.toReverseString()); // [Citra, Budi, Ani]
list.reverse();
System.out.println(list);                  // [Citra, Budi, Ani]
```

Lihat contoh lengkapnya di [../demo/MainLinkedList.java](../demo/MainLinkedList.java).
