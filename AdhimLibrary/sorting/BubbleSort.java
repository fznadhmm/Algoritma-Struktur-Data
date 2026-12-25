package AdhimLibrary.sorting;

/**
 * Bubble Sort generik dengan early-exit.
 */
public class BubbleSort {

    private BubbleSort() {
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
            boolean adaTukar = false;
            for (int j = 0; j < n - 1 - i; j++) {
                int cmp = data[j].compareTo(data[j + 1]);
                if (ascending ? cmp > 0 : cmp < 0) {
                    swap(data, j, j + 1);
                    adaTukar = true;
                }
            }
            if (!adaTukar) {
                break;
            }
        }
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            boolean adaTukar = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    adaTukar = true;
                }
            }
            if (!adaTukar) {
                break;
            }
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            boolean adaTukar = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    double temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    adaTukar = true;
                }
            }
            if (!adaTukar) {
                break;
            }
        }
    }

    private static <T> void swap(T[] data, int i, int j) {
        T temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }
}
