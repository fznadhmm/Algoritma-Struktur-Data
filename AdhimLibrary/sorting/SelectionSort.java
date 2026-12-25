package AdhimLibrary.sorting;

/**
 * Selection Sort generik (maksimal n - 1 kali swap).
 */
public class SelectionSort {

    private SelectionSort() {
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        sort(data, true);
    }

    public static <T extends Comparable<T>> void sort(T[] data, boolean ascending) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            int targetIdx = i;
            for (int j = i + 1; j < n; j++) {
                int cmp = data[j].compareTo(data[targetIdx]);
                if (ascending ? cmp < 0 : cmp > 0) {
                    targetIdx = j;
                }
            }
            if (targetIdx != i) {
                T temp = data[i];
                data[i] = data[targetIdx];
                data[targetIdx] = temp;
            }
        }
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (data[j] < data[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                int temp = data[i];
                data[i] = data[minIdx];
                data[minIdx] = temp;
            }
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (data[j] < data[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                double temp = data[i];
                data[i] = data[minIdx];
                data[minIdx] = temp;
            }
        }
    }
}
