import java.util.Arrays;

public class BenchmarkRunner {

    static final int N = 1_000_000;
    static final int BUBBLE_N = 50_000;
    static final int WARMUPS = 3;
    static final int RUNS = 5;

    public static void main(String[] args) {

        Dataset[] datasets = {
                new Dataset("Random", DataGenerator.uniformRandom(N, 42)),
                new Dataset("Sorted", DataGenerator.sorted(N)),
                new Dataset("Reverse", DataGenerator.reverse(N)),
                new Dataset("Nearly Sorted", DataGenerator.nearlySorted(N))
        };

        for (Dataset ds : datasets) {
            System.out.println("=== " + ds.name + " ===");
            benchmark("Arrays.sort", ds.data, Arrays::sort);
            benchmark("QuickSort", ds.data, QuickSort::sort);
            benchmark("Radix", ds.data, RadixSortLSD::sort);
            System.out.println();
        }

        // Bubble Sort only on smaller array
        Dataset bubbleDataset = new Dataset("Random (50k)", DataGenerator.uniformRandom(BUBBLE_N, 42));
        System.out.println("=== " + bubbleDataset.name + " ===");
        benchmark("Bubble Sort", bubbleDataset.data, BubbleSort::sort);
        System.out.println();
    }

    private static void benchmark(String name, int[] original, Sorter sorter) {

        // Warm-up runs
        for (int i = 0; i < WARMUPS; i++) {
            int[] copy = Arrays.copyOf(original, original.length);
            sorter.sort(copy);
        }

        long total = 0;
        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;

        for (int i = 0; i < RUNS; i++) {
            int[] copy = Arrays.copyOf(original, original.length);

            long start = System.nanoTime();
            sorter.sort(copy);
            long end = System.nanoTime();

            long duration = end - start;
            total += duration;
            min = Math.min(min, duration);
            max = Math.max(max, duration);

            int[] ref = Arrays.copyOf(original, original.length);
            Arrays.sort(ref);
            Utils.verify(copy, ref);
        }

        double avgMs = (double) total / RUNS / 1_000_000.0;
        double minMs = min / 1_000_000.0;
        double maxMs = max / 1_000_000.0;

        System.out.printf("%-15s avg(ms): %.5f  min(ms): %.5f  max(ms): %.5f%n",
                name, avgMs, minMs, maxMs);
    }

    interface Sorter {
        void sort(int[] arr);
    }

    static class Dataset {
        String name;
        int[] data;
        Dataset(String name, int[] data) {
            this.name = name;
            this.data = data;
        }
    }
}
