
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TwoSumProblem {

    static Scanner sc = new Scanner(System.in);

    // Find two indices whose elements add up to target
    static int[] twoSum(int[] arr, int n, int target) {

        // Stores array elements and their indices
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int current = arr[i];

            // Calculate the required complement
            int complement = target - current;

            // Check whether complement already exists
            if (map.containsKey(complement)) {

                int previousIndex = map.get(complement);

                return new int[]{previousIndex, i};
            }

            // Store current element and its index
            map.putIfAbsent(current, i);
        }

        // Return -1 if no valid pair exists
        return new int[]{-1, -1};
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
        System.out.println("         TWO SUM PROBLEM");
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

        System.out.print("\nEnter target sum: ");
        int target = readInteger();

        System.out.print("\nOriginal Array: [ ");

        for (int value : arr) {
            System.out.print(value + " ");
        }

        System.out.println("]");

        System.out.println("Target Sum: " + target);

        // Find the required indices
        int[] result = twoSum(arr, n, target);

        System.out.println("\n========== RESULT ==========");

        if (result[0] == -1) {

            System.out.println("No valid pair found.");

        } else {

            System.out.println("Pair Found!");

            System.out.println("First Index: " + result[0]);
            System.out.println("Second Index: " + result[1]);

            System.out.println(
                    "First Element: " + arr[result[0]]);

            System.out.println(
                    "Second Element: " + arr[result[1]]);

            System.out.println(
                    "Sum: " + arr[result[0]]
                            + " + " + arr[result[1]]
                            + " = " + target);
        }

        System.out.println("============================");

        sc.close();
    }
}
