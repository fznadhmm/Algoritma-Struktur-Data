# sorting

Package ini berisi enam algoritma pengurutan generik yang ditulis dari nol tanpa `java.util` maupun `System.arraycopy`.

## File

| File | Strategi Utama |
|------|----------------|
| `BubbleSort.java` | Perbandingan bertetangga dengan flag `adaTukar` (early-exit) |
| `SelectionSort.java` | Pilih nilai minimum/maksimum lalu tukar (maksimal `n - 1` kali swap) |
| `InsertionSort.java` | Sisipkan elemen ke posisi tepat pada bagian kiri yang sudah terurut |
| `ShellSort.java` | Gapped insertion sort dengan deret gap **Knuth** (`1, 4, 13, 40, ...`) |
| `MergeSort.java` | Divide-and-conquer top-down stabil dengan **satu buffer pakai ulang** |
| `QuickSort.java` | Partisi **Hoare** + pivot **median-of-three** (rekursi ke sisi lebih kecil dulu) |

## Signature Publik

Setiap kelas menyediakan empat overload method statis:
- `static <T extends Comparable<T>> void sort(T[] data)` — mengurutkan objek secara ascending.
- `static <T extends Comparable<T>> void sort(T[] data, boolean ascending)` — `true` untuk ascending, `false` untuk descending.
- `static void sort(int[] data)` — mengurutkan array primitif `int[]` ascending.
- `static void sort(double[] data)` — mengurutkan array primitif `double[]` ascending.

`QuickSort` juga menyediakan:
- `static <T extends Comparable<T>> void sort(T[] data, int low, int high, boolean ascending)` — mengurutkan sebagian rentang indeks `[low, high]`.

## Perbandingan Kompleksitas

| Algoritma | Terbaik | Rata-rata | Terburuk | Ruang Tambahan | Stabil |
|-----------|---------|-----------|----------|----------------|--------|
| `BubbleSort` | O(n) | O(n²) | O(n²) | O(1) | Ya |
| `SelectionSort` | O(n²) | O(n²) | O(n²) | O(1) | Tidak |
| `InsertionSort` | O(n) | O(n²) | O(n²) | O(1) | Ya |
| `ShellSort` | O(n log n) | ~O(n^1.25) | O(n^1.5) | O(1) | Tidak |
| `MergeSort` | O(n log n) | O(n log n) | O(n log n) | O(n) | Ya |
| `QuickSort` | O(n log n) | O(n log n) | O(n²) | O(log n) | Tidak |

## Catatan & Kasus Tepi

- Array `null`, kosong (`length == 0`), atau berisi 1 elemen langsung dikembalikan tanpa error.
- Elemen di dalam array objek `T[]` tidak boleh `null` karena perbandingan memakai `compareTo`.
- Penyalinan buffer pada `MergeSort` dilakukan memakai loop `for` biasa (tanpa `System.arraycopy`).

## Contoh Singkat

```java
import AdhimLibrary.sorting.MergeSort;
import AdhimLibrary.sorting.QuickSort;

Integer[] angka = {8, 3, 12, 1};
QuickSort.sort(angka);         // [1, 3, 8, 12]
QuickSort.sort(angka, false);  // [12, 8, 3, 1]

String[] buah = {"Mangga", "Apel", "Jeruk"};
MergeSort.sort(buah);          // [Apel, Jeruk, Mangga]
```

Lihat contoh lengkap (termasuk pengurutan objek `Mahasiswa`) di [../demo/MainSort.java](../demo/MainSort.java) dan benchmark waktu eksekusi di [../demo/BenchmarkTest.java](../demo/BenchmarkTest.java).
