package AdhimLibrary.sorting;

/**
 * Shell Sort generik dengan deret gap Knuth (1, 4, 13, 40, ...).
 */
public class ShellSort {

    private ShellSort() {
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        sort(data, true);
    }

    public static <T extends Comparable<T>> void sort(T[] data, boolean ascending) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        int gap = hitungGapAwal(n);
        while (gap >= 1) {
            for (int i = gap; i < n; i++) {
                T key = data[i];
                int j = i;
                while (j >= gap && shouldShift(data[j - gap], key, ascending)) {
                    data[j] = data[j - gap];
                    j -= gap;
                }
                data[j] = key;
            }
            gap /= 3;
        }
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        int gap = hitungGapAwal(n);
        while (gap >= 1) {
            for (int i = gap; i < n; i++) {
                int key = data[i];
                int j = i;
                while (j >= gap && data[j - gap] > key) {
                    data[j] = data[j - gap];
                    j -= gap;
                }
                data[j] = key;
            }
            gap /= 3;
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        int gap = hitungGapAwal(n);
        while (gap >= 1) {
            for (int i = gap; i < n; i++) {
                double key = data[i];
                int j = i;
                while (j >= gap && data[j - gap] > key) {
                    data[j] = data[j - gap];
                    j -= gap;
                }
                data[j] = key;
            }
            gap /= 3;
        }
    }

    private static int hitungGapAwal(int n) {
        int gap = 1;
        while (gap < n / 3) {
            gap = gap * 3 + 1;
        }
        return gap;
    }

    private static <T extends Comparable<T>> boolean shouldShift(T value, T key, boolean ascending) {
        int cmp = value.compareTo(key);
        return ascending ? cmp > 0 : cmp < 0;
    }
}
