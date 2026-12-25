package AdhimLibrary.sorting;

/**
 * Merge Sort generik (top-down, stabil) dengan satu buffer pakai ulang
 * dan penyalinan manual tanpa System.arraycopy.
 */
public class MergeSort {

    private MergeSort() {
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        sort(data, true);
    }

    public static <T extends Comparable<T>> void sort(T[] data, boolean ascending) {
        if (data == null || data.length <= 1) {
            return;
        }
        Object[] buffer = new Object[data.length];
        mergeSort(data, buffer, 0, data.length - 1, ascending);
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int[] buffer = new int[data.length];
        mergeSortInt(data, buffer, 0, data.length - 1);
    }

    public static void sort(double[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        double[] buffer = new double[data.length];
        mergeSortDouble(data, buffer, 0, data.length - 1);
    }

    private static <T extends Comparable<T>> void mergeSort(
            T[] data, Object[] buffer, int left, int right, boolean ascending) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(data, buffer, left, mid, ascending);
        mergeSort(data, buffer, mid + 1, right, ascending);
        merge(data, buffer, left, mid, right, ascending);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Comparable<T>> void merge(
            T[] data, Object[] buffer, int left, int mid, int right, boolean ascending) {
        for (int k = left; k <= right; k++) {
            buffer[k] = data[k];
        }
        int i = left;
        int j = mid + 1;
        int idx = left;
        while (i <= mid && j <= right) {
            T leftVal = (T) buffer[i];
            T rightVal = (T) buffer[j];
            int cmp = leftVal.compareTo(rightVal);
            if (ascending ? cmp <= 0 : cmp >= 0) {
                data[idx++] = leftVal;
                i++;
            } else {
                data[idx++] = rightVal;
                j++;
            }
        }
        while (i <= mid) {
            data[idx++] = (T) buffer[i++];
        }
    }

    private static void mergeSortInt(int[] data, int[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortInt(data, buffer, left, mid);
        mergeSortInt(data, buffer, mid + 1, right);

        for (int k = left; k <= right; k++) {
            buffer[k] = data[k];
        }
        int i = left;
        int j = mid + 1;
        int idx = left;
        while (i <= mid && j <= right) {
            if (buffer[i] <= buffer[j]) {
                data[idx++] = buffer[i++];
            } else {
                data[idx++] = buffer[j++];
            }
        }
        while (i <= mid) {
            data[idx++] = buffer[i++];
        }
    }

    private static void mergeSortDouble(double[] data, double[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortDouble(data, buffer, left, mid);
        mergeSortDouble(data, buffer, mid + 1, right);

        for (int k = left; k <= right; k++) {
            buffer[k] = data[k];
        }
        int i = left;
        int j = mid + 1;
        int idx = left;
        while (i <= mid && j <= right) {
            if (buffer[i] <= buffer[j]) {
                data[idx++] = buffer[i++];
            } else {
                data[idx++] = buffer[j++];
            }
        }
        while (i <= mid) {
            data[idx++] = buffer[i++];
        }
    }
}
