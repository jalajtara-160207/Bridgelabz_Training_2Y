
import java.util.Scanner;
import java.util.Stack;

public class QueueUsingStacks {

    // Two stacks used to implement the queue
    static Stack<Integer> inputStack = new Stack<>();
    static Stack<Integer> outputStack = new Stack<>();

    static Scanner sc = new Scanner(System.in);

    // 1. Enqueue: Insert an element into the queue
    static void enqueue(int value) {

        inputStack.push(value);

        System.out.println(value + " inserted into the queue successfully!");
    }

    // Transfer elements from inputStack to outputStack
    static void transferElements() {

        while (!inputStack.isEmpty()) {

            int element = inputStack.pop();

            outputStack.push(element);
        }
    }

    // 2. Dequeue: Remove the front element from the queue
    static void dequeue() {

        // Transfer only when outputStack is empty
        if (outputStack.isEmpty()) {
            transferElements();
        }

        if (outputStack.isEmpty()) {

            System.out.println("Queue Underflow! Queue is empty.");
            return;
        }

        int removedElement = outputStack.pop();

        System.out.println(
                "Removed element: " + removedElement
        );
    }

    // 3. Peek: Display the front element without removing it
    static void peek() {

        if (outputStack.isEmpty()) {
            transferElements();
        }

        if (outputStack.isEmpty()) {

            System.out.println("Queue is empty!");
            return;
        }

        System.out.println(
                "Front element: " + outputStack.peek()
        );
    }

    // 4. Display all queue elements in FIFO order
    static void displayQueue() {

        if (inputStack.isEmpty() && outputStack.isEmpty()) {

            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("\n========== QUEUE ELEMENTS ==========");

        // Display outputStack from top to bottom
        for (int i = outputStack.size() - 1; i >= 0; i--) {

            System.out.print(outputStack.get(i) + " ");
        }

        // Display inputStack from bottom to top
        for (int i = 0; i < inputStack.size(); i++) {

            System.out.print(inputStack.get(i) + " ");
        }

        System.out.println("\n====================================");
    }

    // 5. Count the total number of elements
    static void countElements() {

        int count = inputStack.size() + outputStack.size();

        System.out.println("Total elements in queue: " + count);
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

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("      QUEUE USING TWO STACKS");
            System.out.println("================================");

            System.out.println("1. Enqueue (Insert)");
            System.out.println("2. Dequeue (Delete)");
            System.out.println("3. Peek (Front Element)");
            System.out.println("4. Display Queue");
            System.out.println("5. Count Elements");
            System.out.println("6. Exit");

            System.out.println("================================");

            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {

                case 1:

                    System.out.print("Enter element to insert: ");

                    int value = readInteger();

                    enqueue(value);

                    break;

                case 2:

                    dequeue();

                    break;

                case 3:

                    peek();

                    break;

                case 4:

                    displayQueue();

                    break;

                case 5:

                    countElements();

                    break;

                case 6:

                    System.out.println(
                            "Exiting Queue Using Stacks..."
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
