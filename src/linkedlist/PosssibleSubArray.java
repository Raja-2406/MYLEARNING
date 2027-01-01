package linkedlist;
import java.util.*;

public class PosssibleSubArray {
    void possiblesubArray(int[] arr, int n) {
        // Start index of the subarray
        for (int start = 0; start < n; start++) {
            // End index of the subarray (must be at least start + 1 for a pair)
            for (int end = start + 1; end < n; end++) {
                int evenSum = 0;
                int oddSum = 0;

                // Traverse from start to end
                for (int i = start; i <= end; i++) {
                    // Check relative position within the subarray
                    // (i - start) gives us 0, 1, 2... for every subarray
                    if ((i - start) % 2 == 0) {
                        evenSum += arr[i];
                    } else {
                        oddSum += arr[i];
                    }
                }

                // If the sums match, print the range
                if (evenSum == oddSum) {
                    System.out.println("Start: " + start + " | End: " + end);
                }
            }
        }
    }

    public static void main(String[] args) {
        PosssibleSubArray psa = new PosssibleSubArray();
        Scanner get = new Scanner(System.in);
        
        if (!get.hasNextInt()) return;
        int n = get.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = get.nextInt();
        }
        
        psa.possiblesubArray(arr, n);
        get.close();
    }
}