public class QuickSort {

    private static final int INSERTION_THRESHOLD = 16;

    public static void sort(int[] arr) {
        quick(arr, 0, arr.length - 1);
    }

    private static void quick(int[] a, int lo, int hi) {
        while (lo < hi) {

            if (hi - lo < INSERTION_THRESHOLD) {
                insertion(a, lo, hi);
                return;
            }

            int p = partition(a, lo, hi);

            if (p - lo < hi - p) {
                quick(a, lo, p);
                lo = p + 1;
            } else {
                quick(a, p + 1, hi);
                hi = p;
            }
        }
    }

    private static int partition(int[] a, int lo, int hi) {
        int pivot = medianOfThree(a, lo, hi);

        int i = lo - 1;
        int j = hi + 1;

        while (true) {
            do { i++; } while (a[i] < pivot);
            do { j--; } while (a[j] > pivot);

            if (i >= j) return j;

            int t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
    }

    private static int medianOfThree(int[] a, int lo, int hi) {
        int mid = (lo + hi) >>> 1;

        int x = a[lo], y = a[mid], z = a[hi];

        if ((x <= y && y <= z) || (z <= y && y <= x)) return y;
        if ((y <= x && x <= z) || (z <= x && x <= y)) return x;
        return z;
    }

    private static void insertion(int[] a, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;

            while (j >= lo && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }
}
