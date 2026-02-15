import java.util.Arrays;

public class Utils {

    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++)
            if (arr[i - 1] > arr[i]) return false;
        return true;
    }

    public static void verify(int[] result, int[] reference) {
        if (!Arrays.equals(result, reference)) {
            throw new RuntimeException("Verification failed");
        }
    }
}
