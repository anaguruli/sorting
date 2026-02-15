import java.util.*;

public class DataGenerator {

    public static int[] uniformRandom(int n, long seed) {
        Random r = new Random(seed);
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = r.nextInt(); // full int range
        }
        return arr;
    }

    public static int[] sorted(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = i;
        return arr;
    }

    public static int[] reverseSorted(int n) {
        int[] arr = sorted(n);
        for (int i = 0; i < n / 2; i++) {
            int tmp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = tmp;
        }
        return arr;
    }

    public static int[] nearlySorted(int n, double swapPercent, long seed) {
        int[] arr = sorted(n);
        Random r = new Random(seed);
        int swaps = (int)(n * swapPercent);

        for (int i = 0; i < swaps; i++) {
            int a = r.nextInt(n);
            int b = r.nextInt(n);
            int t = arr[a];
            arr[a] = arr[b];
            arr[b] = t;
        }
        return arr;
    }

    public static int[] reverse(int n) {
        return reverseSorted(n);
    }

    public static int[] nearlySorted(int n) {
        return nearlySorted(n, 0.01, 42);
    }
}
