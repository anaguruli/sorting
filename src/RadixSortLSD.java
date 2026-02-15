public class RadixSortLSD {

    public static void sort(int[] arr) {
        int n = arr.length;
        int[] aux = new int[n];

        for (int shift = 0; shift < 32; shift += 8) {
            int[] count = new int[256];

            for (int value : arr) {
                int b = (value >> shift) & 0xFF;
                if (shift == 24) b ^= 0x80; // sign fix
                count[b]++;
            }

            for (int i = 1; i < 256; i++)
                count[i] += count[i - 1];

            for (int i = n - 1; i >= 0; i--) {
                int v = arr[i];
                int b = (v >> shift) & 0xFF;
                if (shift == 24) b ^= 0x80;
                aux[--count[b]] = v;
            }

            System.arraycopy(aux, 0, arr, 0, n);
        }
    }
}
