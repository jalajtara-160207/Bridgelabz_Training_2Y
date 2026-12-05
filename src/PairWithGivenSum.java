import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PairWithGivenSum {

    static Scanner sc = new Scanner(System.in);

    // Find a pair whose sum equals the target
    static boolean findPair(int[] arr, int n, int target) {

        // Stores previously visited numbers and their indices
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int current = arr[i];

            // Find the number required to make the target sum
            int complement = target - current;

            // Check whether the complement already exists
            if (map.containsKey(complement)) {

                int previousIndex = map.get(complement);

                System.out.println("\nPair Found!");
                System.out.println("First Element: " + complement);
                System.out.println("Second Element: " + current);

                System.out.println(
                        "Indices: " + previousIndex + " and " + i);

                System.out.println(
                        complement + " + " + current + " = " + target);

                return true;
            }

            // Store current element and its index
            map.putIfAbsent(current, i);
        }

        System.out.println("\nNo pair found with the given target sum.");

        return false;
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
        System.out.println("      PAIR WITH GIVEN SUM");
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

        findPair(arr, n, target);

        sc.close();
    }
}
