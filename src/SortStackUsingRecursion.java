import java.util.Scanner;
import java.util.Stack;

public class SortStackUsingRecursion {

    static Stack<Integer> stack = new Stack<>();

    static Scanner sc = new Scanner(System.in);

    // 1. Insert an element at its correct position
    static void insertSorted(int element) {

        // Base case: Stack is empty or top element is smaller
        if (stack.isEmpty() || stack.peek() <= element) {

            stack.push(element);
            return;
        }

        // Remove the top element temporarily
        int topElement = stack.pop();

        // Recursively find the correct position
        insertSorted(element);

        // Restore the removed element
        stack.push(topElement);
    }

    // 2. Sort the stack using recursion
    static void sortStack() {

        // Base case: Stack is empty
        if (stack.isEmpty()) {
            return;
        }

        // Remove the top element
        int element = stack.pop();

        // Recursively sort the remaining stack
        sortStack();

        // Insert the removed element at its correct position
        insertSorted(element);
    }

    // 3. Display the stack
    static void displayStack() {

        if (stack.isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }

        System.out.println("\n========== SORTED STACK ==========");

        System.out.println("Top");

        for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.println("| " + stack.get(i) + " |");
        }

        System.out.println("-----");
        System.out.println("Bottom");

        System.out.println("==================================");
    }

    // 4. Safely read integer input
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

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     SORT STACK USING RECURSION");
            System.out.println("================================");

            System.out.println("1. Push Element");
            System.out.println("2. Pop Element");
            System.out.println("3. Sort Stack");
            System.out.println("4. Display Stack");
            System.out.println("5. Peek Top Element");
            System.out.println("6. Exit");

            System.out.println("================================");

            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {

                case 1:

                    System.out.print("Enter element to push: ");

                    int element = readInteger();

                    stack.push(element);

                    System.out.println(
                            element + " pushed into the stack successfully!"
                    );

                    break;

                case 2:

                    if (stack.isEmpty()) {

                        System.out.println("Stack Underflow! Stack is empty.");

                    } else {

                        int removed = stack.pop();

                        System.out.println(
                                "Popped element: " + removed
                        );
                    }

                    break;

                case 3:

                    if (stack.isEmpty()) {

                        System.out.println("Stack is empty! Nothing to sort.");

                    } else {

                        sortStack();

                        System.out.println(
                                "Stack sorted successfully in ascending order!"
                        );
                    }

                    break;

                case 4:

                    displayStack();

                    break;

                case 5:

                    if (stack.isEmpty()) {

                        System.out.println("Stack is empty!");

                    } else {

                        System.out.println(
                                "Top element: " + stack.peek()
                        );
                    }

                    break;

                case 6:

                    System.out.println(
                            "Exiting Stack Sorting Program..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Please enter a valid option."
                    );
            }

        } while (choice != 6);

        sc.close();
    }
}
