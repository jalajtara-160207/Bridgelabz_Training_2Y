import java.util.*;

public class NQueensOptimization {

    static int N;

    // board[row] stores the column position of the queen in that row
    static int[] board;

    // Arrays to track occupied columns and diagonals
    static boolean[] columns;
    static boolean[] diagonal1;
    static boolean[] diagonal2;

    // Forbidden squares
    static boolean[][] forbidden;

    // Counts the number of positions explored
    static int exploredPositions = 0;

    // Recursive backtracking function
    static boolean solveNQueens(int row) {

        // Base Case: All queens have been placed successfully
        if (row == N) {
            return true;
        }

        // Try placing a queen in every column of the current row
        for (int col = 0; col < N; col++) {

            exploredPositions++;

            // Calculate diagonal indexes
            int d1 = row - col + N - 1;
            int d2 = row + col;

            // Check whether the position is safe
            if (forbidden[row][col] ||
                    columns[col] ||
                    diagonal1[d1] ||
                    diagonal2[d2]) {
                continue;
            }

            // Choose: Place queen
            board[row] = col;

            columns[col] = true;
            diagonal1[d1] = true;
            diagonal2[d2] = true;

            System.out.println("\nPlacing Queen at Row " +
                    row + ", Column " + col);

            displayBoard();

            // Explore: Place queen in the next row
            if (solveNQueens(row + 1)) {
                return true;
            }

            // Backtracking: Remove queen and restore state
            System.out.println("\nBacktracking from Row " +
                    row + ", Column " + col);

            board[row] = -1;

            columns[col] = false;
            diagonal1[d1] = false;
            diagonal2[d2] = false;
        }

        return false;
    }

    // Initialize the board and tracking arrays
    static void initializeBoard(int n) {

        N = n;

        board = new int[N];

        columns = new boolean[N];

        // There are 2*N-1 diagonals in each direction
        diagonal1 = new boolean[2 * N - 1];
        diagonal2 = new boolean[2 * N - 1];

        forbidden = new boolean[N][N];

        Arrays.fill(board, -1);

        exploredPositions = 0;
    }

    // Display the chessboard
    static void displayBoard() {

        for (int row = 0; row < N; row++) {

            for (int col = 0; col < N; col++) {

                if (board[row] == col) {
                    System.out.print(" Q ");
                } else if (forbidden[row][col]) {
                    System.out.print(" X ");
                } else {
                    System.out.print(" . ");
                }
            }

            System.out.println();
        }
    }

    // Display the final solution
    static void displaySolution() {

        System.out.println("\n========== FINAL SOLUTION ==========");

        displayBoard();

        System.out.println("\nQueen Positions:");

        for (int row = 0; row < N; row++) {
            System.out.println("Queen " + (row + 1) +
                    " -> Row " + (row + 1) +
                    ", Column " + (board[row] + 1));
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("       N-QUEENS PROBLEM");
        System.out.println("==================================");

        System.out.print("Enter board size (N): ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Enter an integer.");
            sc.close();
            return;
        }

        int n = sc.nextInt();

        if (n < 1 || n > 100) {
            System.out.println("Board size must be between 1 and 100.");
            sc.close();
            return;
        }

        initializeBoard(n);

        // Ask whether forbidden squares should be added
        System.out.print("\nEnter number of forbidden squares: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input!");
            sc.close();
            return;
        }

        int count = sc.nextInt();

        if (count < 0 || count > N * N) {
            System.out.println("Invalid number of forbidden squares.");
            sc.close();
            return;
        }

        // Mark forbidden squares
        for (int i = 0; i < count; i++) {

            System.out.print("Enter forbidden square (row column): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid row input!");
                sc.close();
                return;
            }

            int row = sc.nextInt();

            if (!sc.hasNextInt()) {
                System.out.println("Invalid column input!");
                sc.close();
                return;
            }

            int col = sc.nextInt();

            if (row < 1 || row > N || col < 1 || col > N) {
                System.out.println("Invalid coordinates! Use 1 to " + N);
                sc.close();
                return;
            }

            forbidden[row - 1][col - 1] = true;
        }

        System.out.println("\nSearching for a solution...");
        System.out.println("==================================");

        // Start recursive backtracking
        boolean result = solveNQueens(0);

        System.out.println("\n==================================");

        if (result) {

            System.out.println("SUCCESS! Valid arrangement found.");

            displaySolution();

        } else {

            System.out.println("No valid solution exists for this board.");
        }

        System.out.println("\nPositions Explored: " + exploredPositions);

        System.out.println("==================================");

        sc.close();
    }
}