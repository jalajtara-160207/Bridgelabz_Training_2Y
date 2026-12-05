import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ZeroSumSubarrays {

    static Scanner sc = new Scanner(System.in);

    // Find all subarrays having sum equal to zero
    static void findZeroSumSubarrays(int[] arr, int n) {

        // Stores prefix sum and all indices where it occurred
        Map<Long, List<Integer>> map = new HashMap<>();

        long prefixSum = 0;
        int count = 0;

        // Prefix sum zero occurs before the first element
        map.put(0L, new ArrayList<>());
        map.get(0L).add(-1);

        System.out.println("\nZero-Sum Subarrays:");
        System.out.println("--------------------------------");

        for (int i = 0; i < n; i++) {

            // Calculate cumulative sum
            prefixSum += arr[i];

            // Check whether the same prefix sum occurred before
            if (map.containsKey(prefixSum)) {

                List<Integer> previousIndices = map.get(prefixSum);

                // Every previous occurrence gives a zero-sum subarray
                for (int startIndex : previousIndices) {

                    int start = startIndex + 1;
                    int end = i;

                    System.out.print("Subarray " + (++count) + ": ");

                    System.out.print("[ ");

                    for (int j = start; j <= end; j++) {
                        System.out.print(arr[j] + " ");
                    }

                    System.out.println("]");

                    System.out.println(
                            "Indices: " + start + " to " + end);
                }
            }

            // Store current prefix sum and its index
            map.putIfAbsent(prefixSum, new ArrayList<>());
            map.get(prefixSum).add(i);
        }

        System.out.println("--------------------------------");

        if (count == 0) {
            System.out.println("No zero-sum subarray found.");
        } else {
            System.out.println("Total zero-sum subarrays: " + count);
        }
    }

    // Safely read integer input
    static int readInteger() {

        while (!sc.hasNextInt()) {
            System.out.print("Invalid input! Enter an integer: ");
            sc.nextLine();
        }

        int value = sc.nextInt();
        sc.nextLine();

        return value;
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("     ZERO SUM SUBARRAY FINDER");
        System.out.println("==================================");

        System.out.print("Enter array size: ");
        int n = readInteger();

        if (n <= 0) {
            System.out.println("Array size must be positive!");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("\nEnter array elements:");

        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = readInteger();
        }

        System.out.print("\nOriginal Array: [ ");

        for (int value : arr) {
            System.out.print(value + " ");
        }

        System.out.println("]");

        findZeroSumSubarrays(arr, n);

        sc.close();
    }
}
