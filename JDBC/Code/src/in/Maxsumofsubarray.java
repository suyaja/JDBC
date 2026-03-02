package in;
import java.util.*;

public class Maxsumofsubarray {

    public static int[] maxSubArray(int[] a) {
        int n = a.length;
        int maximum = Integer.MIN_VALUE;
        int start = 0, end = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += a[j];

                if (sum > maximum) {
                    maximum = sum;
                    start = i;
                    end = j;
                }
            }
        }

        // Create a new array for the sub array
        int[] subArray = Arrays.copyOfRange(a, start, end + 1);
        return subArray;
    }

    public static void main(String[] args) {
        int[] a = {-2, 1, -3, 100, -6, 7,-9};

        int[] result = maxSubArray(a);

        System.out.println("Subarray with maximum sum: " + Arrays.toString(result));
    }
}

