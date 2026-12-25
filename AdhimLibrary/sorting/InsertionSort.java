package AdhimLibrary.sorting;

/**
 * Insertion Sort generik.
 */
public class InsertionSort {

    private InsertionSort() {
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        sort(data, true);
    }

    public static <T extends Comparable<T>> void sort(T[] data, boolean ascending) {
        if (data == null || data.length <= 1) {
            return;
        }
        for (int i = 1; i < data.length; i++) {
            T key = data[i];
            int j = i - 1;
            while (j >= 0 && shouldShift(data[j], key, ascending)) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
        }
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;
            while (j >= 0 && data[j] > key) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        for (int i = 1; i < data.length; i++) {
            double key = data[i];
            int j = i - 1;
            while (j >= 0 && data[j] > key) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
        }
    }

    private static <T extends Comparable<T>> boolean shouldShift(T value, T key, boolean ascending) {
        int cmp = value.compareTo(key);
        return ascending ? cmp > 0 : cmp < 0;
    }
}
