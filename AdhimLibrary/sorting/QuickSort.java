package AdhimLibrary.sorting;

/**
 * Quick Sort generik dengan skema partisi Hoare dan pivot median-of-three.
 */
public class QuickSort {

    private QuickSort() {
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        sort(data, true);
    }

    public static <T extends Comparable<T>> void sort(T[] data, boolean ascending) {
        if (data == null || data.length <= 1) {
            return;
        }
        quickSort(data, 0, data.length - 1, ascending);
    }

    public static <T extends Comparable<T>> void sort(T[] data, int low, int high, boolean ascending) {
        if (data == null || low >= high || low < 0 || high >= data.length) {
            return;
        }
        quickSort(data, low, high, ascending);
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        quickSortInt(data, 0, data.length - 1);
    }

    public static void sort(double[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        quickSortDouble(data, 0, data.length - 1);
    }

    private static <T extends Comparable<T>> void quickSort(
            T[] data, int low, int high, boolean ascending) {
        while (low < high) {
            int split = partition(data, low, high, ascending);
            if (split - low < high - (split + 1)) {
                quickSort(data, low, split, ascending);
                low = split + 1;
            } else {
                quickSort(data, split + 1, high, ascending);
                high = split;
            }
        }
    }

    private static <T extends Comparable<T>> int partition(
            T[] data, int low, int high, boolean ascending) {
        int mid = low + (high - low) / 2;
        if (isAfter(data[low], data[mid], ascending)) swap(data, low, mid);
        if (isAfter(data[low], data[high], ascending)) swap(data, low, high);
        if (isAfter(data[mid], data[high], ascending)) swap(data, mid, high);
        T pivot = data[mid];

        int i = low - 1;
        int j = high + 1;
        while (true) {
            do { i++; } while (isBefore(data[i], pivot, ascending));
            do { j--; } while (isAfter(data[j], pivot, ascending));
            if (i >= j) {
                return j;
            }
            swap(data, i, j);
        }
    }

    private static void quickSortInt(int[] data, int low, int high) {
        while (low < high) {
            int split = partitionInt(data, low, high);
            if (split - low < high - (split + 1)) {
                quickSortInt(data, low, split);
                low = split + 1;
            } else {
                quickSortInt(data, split + 1, high);
                high = split;
            }
        }
    }

    private static int partitionInt(int[] data, int low, int high) {
        int mid = low + (high - low) / 2;
        if (data[low] > data[mid]) swapInt(data, low, mid);
        if (data[low] > data[high]) swapInt(data, low, high);
        if (data[mid] > data[high]) swapInt(data, mid, high);
        int pivot = data[mid];

        int i = low - 1;
        int j = high + 1;
        while (true) {
            do { i++; } while (data[i] < pivot);
            do { j--; } while (data[j] > pivot);
            if (i >= j) {
                return j;
            }
            swapInt(data, i, j);
        }
    }

    private static void quickSortDouble(double[] data, int low, int high) {
        while (low < high) {
            int split = partitionDouble(data, low, high);
            if (split - low < high - (split + 1)) {
                quickSortDouble(data, low, split);
                low = split + 1;
            } else {
                quickSortDouble(data, split + 1, high);
                high = split;
            }
        }
    }

    private static int partitionDouble(double[] data, int low, int high) {
        int mid = low + (high - low) / 2;
        if (data[low] > data[mid]) swapDouble(data, low, mid);
        if (data[low] > data[high]) swapDouble(data, low, high);
        if (data[mid] > data[high]) swapDouble(data, mid, high);
        double pivot = data[mid];

        int i = low - 1;
        int j = high + 1;
        while (true) {
            do { i++; } while (data[i] < pivot);
            do { j--; } while (data[j] > pivot);
            if (i >= j) {
                return j;
            }
            swapDouble(data, i, j);
        }
    }

    private static <T extends Comparable<T>> boolean isBefore(T a, T b, boolean ascending) {
        int cmp = a.compareTo(b);
        return ascending ? cmp < 0 : cmp > 0;
    }

    private static <T extends Comparable<T>> boolean isAfter(T a, T b, boolean ascending) {
        int cmp = a.compareTo(b);
        return ascending ? cmp > 0 : cmp < 0;
    }

    private static <T> void swap(T[] data, int i, int j) {
        T temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }

    private static void swapInt(int[] data, int i, int j) {
        int temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }

    private static void swapDouble(double[] data, int i, int j) {
        double temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }
}
