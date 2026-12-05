
import java.util.Scanner;
import java.util.Stack;

public class StockSpanProblem {

    static Scanner sc = new Scanner(System.in);

    // Calculate stock span for every day
    static int[] calculateSpan(int[] prices, int n) {

        int[] span = new int[n];

        // Stack stores indices of stock prices
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {

            // Remove indices whose prices are less than
            // or equal to the current day's price
            while (!stack.isEmpty() &&
                    prices[stack.peek()] <= prices[i]) {

                stack.pop();
            }

            // If stack is empty, all previous days
            // have prices less than or equal to current price
            if (stack.isEmpty()) {

                span[i] = i + 1;

            } else {

                // Calculate span using previous greater price
                span[i] = i - stack.peek();
            }

            // Push current day's index into the stack
            stack.push(i);
        }

        return span;
    }

    // Display stock prices and their corresponding spans
    static void displayResults(int[] prices, int[] span, int n) {

        System.out.println("\n========== STOCK SPAN RESULTS ==========");

        System.out.printf("%-15s %-15s %-15s%n",
                "Day", "Stock Price", "Span");

        System.out.println("-----------------------------------------");

        for (int i = 0; i < n; i++) {

            System.out.printf("%-15d %-15d %-15d%n",
                    i + 1, prices[i], span[i]);
        }

        System.out.println("-----------------------------------------");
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

    // Main method
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("       STOCK SPAN PROBLEM");
        System.out.println("==================================");

        System.out.print("Enter number of days: ");

        int n = readInteger();

        if (n <= 0) {

            System.out.println("Number of days must be positive!");
            sc.close();
            return;
        }

        int[] prices = new int[n];

        // Input stock prices
        System.out.println("\nEnter stock prices:");

        for (int i = 0; i < n; i++) {

            System.out.print("Day " + (i + 1) + ": ");

            prices[i] = readInteger();

            if (prices[i] < 0) {
                System.out.println("Stock price cannot be negative!");
                sc.close();
                return;
            }
        }

        // Calculate stock spans
        int[] span = calculateSpan(prices, n);

        // Display results
        displayResults(prices, span, n);

        sc.close();
    }
}
