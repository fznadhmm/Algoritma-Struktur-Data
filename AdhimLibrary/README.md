# AdhimLibrary

Library Java generik (*dependency-free*) untuk mata kuliah **Algoritma dan Struktur Data**, dibangun dari nol tanpa koleksi `java.util` sehingga dapat langsung dipakai ulang pada proyek maupun praktikum semester berikutnya.

## Struktur Folder

```text
AdhimLibrary/
├── README.md
├── API.md                           <- Dokumentasi API & ADT invariant lengkap
├── REPORT.md                        <- Laporan teknis Final Project
├── .gitignore
├── adhimlibrary.jar                 <- Library siap pakai (kompatibel Java 8+)
├── Laporan/                         <- Laporan MIMSE 2026 & Documentation and Technical Report Final Project
│   ├── F1D02510113_DocumentationANDTechnicalReport.docx
│   ├── F1D02510113_DocumentationANDTechnicalReport.pdf
│   ├── F1D02510113_reportMIMSE2026.docx              
│   └── F1D02510113_reportMIMSE2026.pdf
├── linkedlist/
│   └── AdhimLinkedList.java         <- Doubly linked list generik
├── stack/
│   ├── AdhimStack.java              <- Stack LIFO generik
│   └── InfixToPostfix.java          <- Konversi infix ke postfix
├── queue/
│   └── AdhimQueue.java              <- Queue FIFO generik
├── sorting/
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── ShellSort.java
│   ├── MergeSort.java
│   └── QuickSort.java
├── tree/
│   ├── AdhimBinaryTree.java         <- Binary tree level-order generik
│   └── AdhimBST.java                <- Binary Search Tree generik
├── graph/
│   └── AdhimGraph.java              <- Graph berbobot (undirected/directed)
└── demo/
    ├── MainLinkedList.java
    ├── MainStack.java
    ├── MainQueue.java
    ├── MainSort.java
    ├── MainTree.java
    ├── MainGraph.java
    └── BenchmarkTest.java           <- 27 tes otomatis PASS/FAIL + benchmark
```

## Prinsip Desain

- **0 import `java.util.*`** di seluruh kode library maupun demo.
- **Generik (`<T>`)** untuk seluruh struktur data dan kelas sorting (`<T extends Comparable<T>>` + overload `int[]` dan `double[]`).
- **Exception standar Java** (`IllegalStateException`, `IndexOutOfBoundsException`, `IllegalArgumentException`) tanpa file custom exception terpisah.
- **Tanpa `System.out.println` di dalam library**.
- **Kompatibel Java 8+** (`adhimlibrary.jar` di-build dengan `--release 8`).

## Cara Menggunakan `adhimlibrary.jar`

```powershell
javac -cp adhimlibrary.jar Main.java
java -cp "adhimlibrary.jar;." Main
```

Contoh singkat:

```java
import AdhimLibrary.linkedlist.AdhimLinkedList;
import AdhimLibrary.stack.InfixToPostfix;
import AdhimLibrary.sorting.QuickSort;
import AdhimLibrary.graph.AdhimGraph;

AdhimLinkedList<String> list = new AdhimLinkedList<>();
list.add("Satu");
list.addFirst("Nol");
System.out.println(list); // [Nol, Satu]

System.out.println(InfixToPostfix.convert("A + B * C")); // A B C * +

Integer[] data = {9, 2, 7, 1};
QuickSort.sort(data);

AdhimGraph<String> g = new AdhimGraph<>();
g.addEdge("A", "B", 2);
g.addEdge("B", "C", 3);
System.out.println(g.shortestPath("A", "C")); // A -> B -> C (cost 5)
```

## Build Ulang & Menjalankan Pengujian

Dari folder root `AdhimLibrary/`:

```powershell
javac --release 8 -encoding UTF-8 -d build_lib linkedlist/*.java stack/*.java queue/*.java sorting/*.java tree/*.java graph/*.java
jar cf adhimlibrary.jar -C build_lib .

javac --release 8 -encoding UTF-8 -cp adhimlibrary.jar -d build_ex demo/*.java
java -cp "adhimlibrary.jar;build_ex" BenchmarkTest
```

Demo lainnya: `MainLinkedList`, `MainStack`, `MainQueue`, `MainSort`, `MainTree`, `MainGraph`.

## Dokumentasi & Laporan

- [API.md](API.md) — Spesifikasi ADT, method publik, dan kompleksitas setiap kelas.
- [MIMSE 2026 Report](https://github.com/fznadhmm/Algoritma-Struktur-Data/blob/main/AdhimLibrary/Laporan/F1D02510113_reportMIMSE2026.pdf) — Laporan Kegiatan MIMSE 2026
- [Technical Report](https://github.com/fznadhmm/Algoritma-Struktur-Data/blob/main/AdhimLibrary/Laporan/F1D02510113_DocumentationANDTechnicalReport.pdf) — Berisi Dokumentasi dan Laporan Teknis dari Final Project Library ADT