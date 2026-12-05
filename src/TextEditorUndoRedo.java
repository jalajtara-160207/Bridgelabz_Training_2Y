import java.util.Scanner;

public class TextEditorUndoRedo {

    // Node representing one state of the text editor
    static class Node {
        String text;
        Node prev;
        Node next;

        Node(String text) {
            this.text = text;
            this.prev = null;
            this.next = null;
        }
    }

    // Doubly linked list pointers
    static Node head = null;
    static Node tail = null;
    static Node current = null;

    // Maximum number of states stored in history
    static final int MAX_HISTORY = 10;

    static int historySize = 0;

    static Scanner sc = new Scanner(System.in);

    // 1. Add a new text state
    static void addNewState(String newText) {

        if (newText == null) {
            System.out.println("Invalid text!");
            return;
        }

        Node newNode = new Node(newText);

        // First state
        if (head == null) {
            head = tail = current = newNode;
            historySize = 1;

            System.out.println("Text state added successfully!");
            return;
        }

        // Remove all redo states after the current state
        Node temp = current.next;

        while (temp != null) {
            Node nextNode = temp.next;
            temp.prev = null;
            temp.next = null;
            temp = nextNode;
            historySize--;
        }

        current.next = null;
        tail = current;

        // Attach new state at the end
        current.next = newNode;
        newNode.prev = current;

        tail = newNode;
        current = newNode;

        historySize++;

        // Remove the oldest state if history exceeds limit
        if (historySize > MAX_HISTORY) {

            Node oldHead = head;

            head = head.next;
            head.prev = null;

            oldHead.next = null;

            historySize--;
        }

        System.out.println("New text state added successfully!");
    }

    // 2. Undo operation
    static void undo() {

        if (current == null) {
            System.out.println("No text history available!");
            return;
        }

        if (current.prev == null) {
            System.out.println("Cannot undo! Already at the oldest state.");
            return;
        }

        current = current.prev;

        System.out.println("Undo successful!");
        displayCurrentState();
    }

    // 3. Redo operation
    static void redo() {

        if (current == null) {
            System.out.println("No text history available!");
            return;
        }

        if (current.next == null) {
            System.out.println("Cannot redo! Already at the latest state.");
            return;
        }

        current = current.next;

        System.out.println("Redo successful!");
        displayCurrentState();
    }

    // 4. Display current text state
    static void displayCurrentState() {

        if (current == null) {
            System.out.println("Text editor is empty!");
            return;
        }

        System.out.println("\n========== CURRENT TEXT ==========");
        System.out.println(current.text);
        System.out.println("==================================");
    }

    // 5. Display complete undo/redo history
    static void displayHistory() {

        if (head == null) {
            System.out.println("No history available!");
            return;
        }

        Node temp = head;

        System.out.println("\n========== TEXT HISTORY ==========");

        while (temp != null) {

            if (temp == current) {
                System.out.println("-> [CURRENT] " + temp.text);
            } else {
                System.out.println("   " + temp.text);
            }

            temp = temp.next;
        }

        System.out.println("==================================");
        System.out.println("Total states: " + historySize);
        System.out.println("Maximum history: " + MAX_HISTORY);
    }

    // Display the current position in history
    static void displayHistoryStatus() {

        if (current == null) {
            System.out.println("No history available!");
            return;
        }

        int undoCount = 0;
        int redoCount = 0;

        Node temp = current.prev;

        while (temp != null) {
            undoCount++;
            temp = temp.prev;
        }

        temp = current.next;

        while (temp != null) {
            redoCount++;
            temp = temp.next;
        }

        System.out.println("\n========== HISTORY STATUS ==========");
        System.out.println("Available Undo Operations: " + undoCount);
        System.out.println("Available Redo Operations: " + redoCount);
        System.out.println("Stored States: " + historySize);
        System.out.println("====================================");
    }

    // Clear all history
    static void clearHistory() {

        Node temp = head;

        while (temp != null) {
            Node nextNode = temp.next;

            temp.prev = null;
            temp.next = null;

            temp = nextNode;
        }

        head = null;
        tail = null;
        current = null;
        historySize = 0;

        System.out.println("Text history cleared successfully!");
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       TEXT EDITOR - UNDO / REDO");
            System.out.println("======================================");

            System.out.println("1. Type / Add New Text");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Display Current Text");
            System.out.println("5. Display Complete History");
            System.out.println("6. Display Undo/Redo Status");
            System.out.println("7. Clear History");
            System.out.println("8. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input! Enter a number: ");
                sc.nextLine();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter new text: ");
                    String newText = sc.nextLine();

                    addNewState(newText);

                    break;

                case 2:

                    undo();

                    break;

                case 3:

                    redo();

                    break;

                case 4:

                    displayCurrentState();

                    break;

                case 5:

                    displayHistory();

                    break;

                case 6:

                    displayHistoryStatus();

                    break;

                case 7:

                    clearHistory();

                    break;

                case 8:

                    System.out.println(
                            "Exiting Text Editor Undo/Redo System..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Please enter a valid option."
                    );
            }

        } while (choice != 8);

        sc.close();
    }
}
