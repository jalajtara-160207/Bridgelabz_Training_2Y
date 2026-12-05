
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class SlidingWindowMaximum {

    static Scanner sc = new Scanner(System.in);

    // Find maximum element in every sliding window
    static int[] findMaximum(int[] arr, int n, int k) {

        int[] result = new int[n - k + 1];

        // Deque stores indices of useful elements
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            // Step 1: Remove indices outside the current window
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // Step 2: Remove elements smaller than or equal
            // to the current element from the rear
            while (!deque.isEmpty() &&
                    arr[deque.peekLast()] <= arr[i]) {
                deque.pollLast();
            }

            // Step 3: Add current index to the deque
            deque.offerLast(i);

            // Step 4: Store maximum when first window is complete
            if (i >= k - 1) {
                result[i - k + 1] = arr[deque.peekFirst()];
            }
        }

        return result;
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

    // Display array
    static void displayArray(int[] arr) {

        for (int value : arr) {
            System.out.print(value + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("    SLIDING WINDOW MAXIMUM");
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

        System.out.print("\nEnter window size (k): ");
        int k = readInteger();

        if (k <= 0 || k > n) {
            System.out.println("Invalid window size!");
            sc.close();
            return;
        }

        // Find maximum in every window
        int[] result = findMaximum(arr, n, k);

        System.out.println("\n========== RESULTS ==========");

        System.out.print("Original Array: ");
        displayArray(arr);

        System.out.println("Window Size: " + k);

        System.out.print("Maximum Elements: ");
        displayArray(result);

        System.out.println("=============================");

        sc.close();
    }
}
