import java.util.*;

public class WordPuzzleBacktracking {

    static final int ROWS = 4;
    static final int COLS = 4;

    // 4x4 Letter Grid
    static char[][] grid = {
            {'C', 'A', 'T', 'S'},
            {'O', 'R', 'E', 'A'},
            {'D', 'E', 'A', 'M'},
            {'E', 'L', 'L', 'S'}
    };

    // Visited array to ensure a cell is used only once
    static boolean[][] visited = new boolean[ROWS][COLS];

    // All 8 possible directions: horizontal, vertical and diagonal
    static int[] rowDir = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] colDir = {-1, 0, 1, -1, 1, -1, 0, 1};

    // Recursive Backtracking Function
    static boolean searchWord(String word, int row, int col, int index) {

        // Base Case: Entire word has been found
        if (index == word.length()) {
            return true;
        }

        // Check boundaries, visited cells and character match
        if (row < 0 || col < 0 ||
                row >= ROWS || col >= COLS ||
                visited[row][col] ||
                grid[row][col] != word.charAt(index)) {
            return false;
        }

        // Choose: Mark current cell as visited
        visited[row][col] = true;

        System.out.println("Checking: " + grid[row][col] +
                " at (" + row + ", " + col + ")");

        // Explore all 8 neighboring directions
        for (int i = 0; i < 8; i++) {

            int newRow = row + rowDir[i];
            int newCol = col + colDir[i];

            // Recursive Case: Search for next character
            if (searchWord(word, newRow, newCol, index + 1)) {
                return true;
            }
        }

        // Backtracking: Restore visited state
        visited[row][col] = false;

        System.out.println("Backtracking from: " +
                grid[row][col] + " at (" + row + ", " + col + ")");

        return false;
    }

    // Function to find the target word in the grid
    static boolean exist(String word) {

        // Try every cell as a starting position
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {

                if (grid[i][j] == word.charAt(0)) {

                    if (searchWord(word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     WORD PUZZLE GAME");
        System.out.println("=================================");

        // Display the grid
        System.out.println("\nLetter Grid:");

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print(grid[i][j] + "  ");
            }
            System.out.println();
        }

        // Input target word
        System.out.print("\nEnter target word: ");
        String word = sc.nextLine().trim().toUpperCase();

        if (word.isEmpty()) {
            System.out.println("Invalid input! Word cannot be empty.");
            sc.close();
            return;
        }

        // Validate word length
        if (word.length() > ROWS * COLS) {
            System.out.println("Word cannot be formed: exceeds grid capacity.");
            sc.close();
            return;
        }

        // Validate alphabetic input
        if (!word.matches("[A-Z]+")) {
            System.out.println("Invalid input! Enter alphabets only.");
            sc.close();
            return;
        }

        System.out.println("\nSearching for: " + word);
        System.out.println("---------------------------------");

        boolean result = exist(word);

        System.out.println("---------------------------------");

        if (result) {
            System.out.println("SUCCESS! Word found in the grid.");
        } else {
            System.out.println("Word not found in the grid.");
        }

        sc.close();
    }
}