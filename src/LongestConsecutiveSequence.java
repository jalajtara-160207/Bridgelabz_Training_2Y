
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class LongestConsecutiveSequence {

    static Scanner sc = new Scanner(System.in);

    // Find the longest consecutive sequence
    static void findLongestSequence(int[] arr, int n) {

        Set<Integer> set = new HashSet<>();

        // Store all array elements in HashSet
        for (int num : arr) {
            set.add(num);
        }

        int longestLength = 0;
        int sequenceStart = 0;

        // Check every element
        for (int num : set) {

            // Start checking only if num is the beginning
            // of a consecutive sequence
            if (num == Integer.MIN_VALUE || !set.contains(num - 1)) {

                int currentNum = num;
                int currentLength = 1;

                // Find consecutive elements
                while (currentNum != Integer.MAX_VALUE
                        && set.contains(currentNum + 1)) {

                    currentNum++;
                    currentLength++;
                }

                // Update the longest sequence
                if (currentLength > longestLength) {

                    longestLength = currentLength;
                    sequenceStart = num;
                }
            }
        }

        System.out.println("\n========== RESULT ==========");

        if (longestLength == 0) {
            System.out.println("No sequence found.");
        } else {

            System.out.println(
                    "Longest Consecutive Sequence Length: "
                            + longestLength);

            System.out.print("Sequence: ");

            for (int i = 0; i < longestLength; i++) {
                System.out.print((long) sequenceStart + i);

                if (i < longestLength - 1) {
                    System.out.print(" -> ");
                }
            }

            System.out.println();
        }

        System.out.println("============================");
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
        System.out.println("   LONGEST CONSECUTIVE SEQUENCE");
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

        findLongestSequence(arr, n);

        sc.close();
    }
}
