# demo

Kumpulan program contoh dan pengujian otomatis untuk seluruh modul `AdhimLibrary`. Seluruh file di folder ini sengaja tidak menggunakan deklarasi `package` dan **tidak mengimpor `java.util.*`**.

## Daftar File

| File | Modul yang Diuji |
|------|------------------|
| `MainLinkedList.java` | `AdhimLinkedList` (CRUD, reverse, `toReverseString`, clear & reuse, exception, `Integer`) |
| `MainStack.java` | `AdhimStack` (LIFO, `search`, `contains`, `IllegalStateException`) & `InfixToPostfix` |
| `MainQueue.java` | `AdhimQueue` (FIFO, `peek`, `peekRear`, `contains`, `IllegalStateException`) |
| `MainSort.java` | 6 algoritma sorting pada `Integer[]`, descending, `String[]`, objek `Mahasiswa`, `int[]`, `double[]`, dan kasus tepi |
| `MainTree.java` | `AdhimBinaryTree` & `AdhimBST` (traversal, duplikat, `delete` 2 anak & leaf, BST `String`) |
| `MainGraph.java` | `AdhimGraph` tak berarah (BFS, DFS, Dijkstra, Prim, Kruskal, komponen terpisah, hapus edge/vertex) & berarah |
| `BenchmarkTest.java` | **27 pengujian otomatis (`PASS`/`FAIL`)** + benchmark waktu eksekusi sorting (`n = 1.000`, `5.000`, `10.000`) |
| `UjiKasusTepi.java` | 22 skenario kasus tepi seluruh modul (`Lulus`/`Gagal`) |

## Cara Menjalankan

Dari folder root `AdhimLibrary/` (menggunakan `adhimlibrary.jar` yang sudah tersedia):

```powershell
javac --release 8 -encoding UTF-8 -cp adhimlibrary.jar -d build_ex demo/*.java
java -cp "adhimlibrary.jar;build_ex" BenchmarkTest
```

Ganti `BenchmarkTest` dengan nama demo lain (`MainLinkedList`, `MainStack`, `MainQueue`, `MainSort`, `MainTree`, atau `MainGraph`) untuk melihat output masing-masing modul.

## Hasil Verifikasi Terakhir

- Seluruh demo berhasil dikompilasi dengan `--release 8` tanpa error.
- `BenchmarkTest` mencatat **`27 PASS, 0 FAIL`** 
