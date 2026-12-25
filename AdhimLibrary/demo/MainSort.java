import AdhimLibrary.sorting.BubbleSort;
import AdhimLibrary.sorting.InsertionSort;
import AdhimLibrary.sorting.MergeSort;
import AdhimLibrary.sorting.QuickSort;
import AdhimLibrary.sorting.SelectionSort;
import AdhimLibrary.sorting.ShellSort;

public class MainSort {

    static class Mahasiswa implements Comparable<Mahasiswa> {
        String nama;
        double ipk;

        Mahasiswa(String nama, double ipk) {
            this.nama = nama;
            this.ipk = ipk;
        }

        @Override
        public int compareTo(Mahasiswa other) {
            return Double.compare(this.ipk, other.ipk);
        }

        @Override
        public String toString() {
            return nama + "(" + ipk + ")";
        }
    }

    public static void main(String[] args) {
        Integer[] awal = {8, 3, 12, 1, 8, 5, -2};
        System.out.println("Data awal (Integer) : " + formatArray(awal));

        Integer[] a1 = copy(awal); BubbleSort.sort(a1);
        Integer[] a2 = copy(awal); SelectionSort.sort(a2);
        Integer[] a3 = copy(awal); InsertionSort.sort(a3);
        Integer[] a4 = copy(awal); ShellSort.sort(a4);
        Integer[] a5 = copy(awal); MergeSort.sort(a5);
        Integer[] a6 = copy(awal); QuickSort.sort(a6);

        System.out.println("  Bubble    : " + formatArray(a1));
        System.out.println("  Selection : " + formatArray(a2));
        System.out.println("  Insertion : " + formatArray(a3));
        System.out.println("  Shell     : " + formatArray(a4));
        System.out.println("  Merge     : " + formatArray(a5));
        System.out.println("  Quick     : " + formatArray(a6));

        Integer[] desc = copy(awal);
        QuickSort.sort(desc, false);
        System.out.println("  Quick Desc: " + formatArray(desc));

        System.out.println();
        String[] kata = {"Mangga", "Apel", "Jeruk", "Anggur", "Pisang"};
        System.out.println("String awal : " + formatArray(kata));
        MergeSort.sort(kata);
        System.out.println("Merge asc   : " + formatArray(kata));

        System.out.println();
        Mahasiswa[] mhs = {
            new Mahasiswa("Rina", 3.45),
            new Mahasiswa("Adhim", 3.82),
            new Mahasiswa("Budi", 3.10),
            new Mahasiswa("Sari", 3.91)
        };
        System.out.println("Mahasiswa   : " + formatArray(mhs));
        ShellSort.sort(mhs, false);
        System.out.println("Urut IPK    : " + formatArray(mhs));

        System.out.println();
        int[] primInt = {42, 7, 19, 3, 19, 0};
        QuickSort.sort(primInt);
        System.out.println("int[] Quick : " + formatIntArray(primInt));

        double[] primDouble = {3.14, 1.5, 2.71, 0.5};
        MergeSort.sort(primDouble);
        System.out.println("double[]    : " + formatDoubleArray(primDouble));

        System.out.println();
        System.out.println("== Kasus tepi ==");
        Integer[] kosong = {};
        Integer[] satu = {7};
        Integer[] urut = {1, 2, 3, 4, 5};
        Integer[] terbalik = {5, 4, 3, 2, 1};
        Integer[] duplikat = {4, 4, 4, 4};

        BubbleSort.sort(kosong);
        SelectionSort.sort(satu);
        InsertionSort.sort(urut);
        QuickSort.sort(terbalik);
        QuickSort.sort(duplikat);
        BubbleSort.sort((Integer[]) null);

        System.out.println("Kosong      : " + formatArray(kosong));
        System.out.println("Satu elemen : " + formatArray(satu));
        System.out.println("Sudah urut  : " + formatArray(urut));
        System.out.println("Terbalik    : " + formatArray(terbalik));
        System.out.println("Duplikat    : " + formatArray(duplikat));
        System.out.println("Null        : aman (tidak error)");
    }

    private static Integer[] copy(Integer[] src) {
        Integer[] dst = new Integer[src.length];
        for (int i = 0; i < src.length; i++) {
            dst[i] = src[i];
        }
        return dst;
    }

    private static <T> String formatArray(T[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(arr[i]);
        }
        return sb.append("]").toString();
    }

    private static String formatIntArray(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(arr[i]);
        }
        return sb.append("]").toString();
    }

    private static String formatDoubleArray(double[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(arr[i]);
        }
        return sb.append("]").toString();
    }
}
