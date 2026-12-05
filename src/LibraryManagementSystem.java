import java.util.Scanner;

public class LibraryManagementSystem {

    // Node class representing a book
    static class BookNode {
        String title;
        String author;
        String genre;
        int bookId;
        boolean available;

        BookNode next;
        BookNode prev;

        // Constructor
        BookNode(String title, String author, String genre,
                 int bookId, boolean available) {

            this.title = title;
            this.author = author;
            this.genre = genre;
            this.bookId = bookId;
            this.available = available;

            this.next = null;
            this.prev = null;
        }
    }

    // Head and tail pointers
    static BookNode head = null;
    static BookNode tail = null;

    static Scanner sc = new Scanner(System.in);

    // Check whether Book ID already exists
    static boolean bookIdExists(int id) {

        BookNode current = head;

        while (current != null) {

            if (current.bookId == id) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // 1. Insert book at the beginning
    static void insertAtBeginning(String title, String author,
                                  String genre, int id,
                                  boolean available) {

        BookNode newNode = new BookNode(
                title, author, genre, id, available
        );

        if (head == null) {
            head = tail = newNode;
        } else {

            newNode.next = head;
            head.prev = newNode;

            head = newNode;
        }

        System.out.println("Book added at the beginning successfully!");
    }

    // 2. Insert book at the end
    static void insertAtEnd(String title, String author,
                            String genre, int id,
                            boolean available) {

        BookNode newNode = new BookNode(
                title, author, genre, id, available
        );

        if (head == null) {
            head = tail = newNode;
        } else {

            tail.next = newNode;
            newNode.prev = tail;

            tail = newNode;
        }

        System.out.println("Book added at the end successfully!");
    }

    // 3. Insert book at a specific position (1-based indexing)
    static void insertAtPosition(String title, String author,
                                 String genre, int id,
                                 boolean available, int position) {

        if (position < 1) {
            System.out.println("Invalid position!");
            return;
        }

        if (position == 1) {
            insertAtBeginning(title, author, genre, id, available);
            return;
        }

        BookNode current = head;

        // Traverse to the node before the required position
        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Invalid position! Position exceeds list size.");
            return;
        }

        // Insert at the end
        if (current == tail) {
            insertAtEnd(title, author, genre, id, available);
            return;
        }

        BookNode newNode = new BookNode(
                title, author, genre, id, available
        );

        // Update next and prev pointers
        newNode.next = current.next;
        newNode.prev = current;

        current.next.prev = newNode;
        current.next = newNode;

        System.out.println("Book added at position " +
                position + " successfully!");
    }

    // 4. Remove book by Book ID
    static void removeBook(int id) {

        if (head == null) {
            System.out.println("Library is empty!");
            return;
        }

        BookNode current = head;

        // Search for the required book
        while (current != null && current.bookId != id) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Book not found!");
            return;
        }

        // If deleting the first node
        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        // If deleting the last node
        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        // Disconnect deleted node
        current.next = null;
        current.prev = null;

        System.out.println("Book removed successfully!");
    }

    // 5. Search book by title
    static void searchByTitle(String title) {

        BookNode current = head;
        boolean found = false;

        while (current != null) {

            if (current.title.equalsIgnoreCase(title)) {
                displayBook(current);
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    // 6. Search book by author
    static void searchByAuthor(String author) {

        BookNode current = head;
        boolean found = false;

        while (current != null) {

            if (current.author.equalsIgnoreCase(author)) {
                displayBook(current);
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("No books found for this author!");
        }
    }

    // 7. Update book availability status
    static void updateAvailability(int id, boolean newStatus) {

        BookNode current = head;

        while (current != null) {

            if (current.bookId == id) {

                current.available = newStatus;

                System.out.println(
                        "Book availability updated successfully!"
                );

                return;
            }

            current = current.next;
        }

        System.out.println("Book not found!");
    }

    // Display a single book record
    static void displayBook(BookNode book) {

        System.out.println("-------------------------------------");

        System.out.println("Book ID       : " + book.bookId);
        System.out.println("Book Title    : " + book.title);
        System.out.println("Author        : " + book.author);
        System.out.println("Genre         : " + book.genre);

        System.out.println("Availability  : " +
                (book.available ? "Available" : "Not Available"));

        System.out.println("-------------------------------------");
    }

    // 8. Display all books in forward order
    static void displayForward() {

        if (head == null) {
            System.out.println("Library is empty!");
            return;
        }

        BookNode current = head;

        System.out.println("\n========== FORWARD BOOK RECORDS ==========");

        while (current != null) {

            displayBook(current);

            current = current.next;
        }
    }

    // 9. Display all books in reverse order
    static void displayReverse() {

        if (tail == null) {
            System.out.println("Library is empty!");
            return;
        }

        BookNode current = tail;

        System.out.println("\n========== REVERSE BOOK RECORDS ==========");

        while (current != null) {

            displayBook(current);

            current = current.prev;
        }
    }

    // 10. Count total number of books
    static int countBooks() {

        int count = 0;

        BookNode current = head;

        while (current != null) {

            count++;

            current = current.next;
        }

        return count;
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

    // Add book according to insertion choice
    static void addBook(int choice) {

        System.out.print("Enter Book ID: ");

        int id = readInteger();

        if (id <= 0) {
            System.out.println("Book ID must be positive!");
            return;
        }

        if (bookIdExists(id)) {
            System.out.println("Book ID already exists!");
            return;
        }

        System.out.print("Enter Book Title: ");

        String title = sc.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Book title cannot be empty!");
            return;
        }

        System.out.print("Enter Author Name: ");

        String author = sc.nextLine().trim();

        if (author.isEmpty()) {
            System.out.println("Author name cannot be empty!");
            return;
        }

        System.out.print("Enter Genre: ");

        String genre = sc.nextLine().trim();

        if (genre.isEmpty()) {
            System.out.println("Genre cannot be empty!");
            return;
        }

        System.out.println("Select Availability Status:");
        System.out.println("1. Available");
        System.out.println("2. Not Available");

        System.out.print("Enter choice: ");

        int status = readInteger();

        if (status != 1 && status != 2) {
            System.out.println("Invalid availability status!");
            return;
        }

        boolean available = (status == 1);

        switch (choice) {

            case 1:
                insertAtBeginning(
                        title, author, genre, id, available
                );
                break;

            case 2:
                insertAtEnd(
                        title, author, genre, id, available
                );
                break;

            case 3:

                System.out.print("Enter Position: ");

                int position = readInteger();

                insertAtPosition(
                        title, author, genre, id,
                        available, position
                );

                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       LIBRARY MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Book at Beginning");
            System.out.println("2. Add Book at End");
            System.out.println("3. Add Book at Specific Position");
            System.out.println("4. Remove Book by ID");
            System.out.println("5. Search Book by Title");
            System.out.println("6. Search Book by Author");
            System.out.println("7. Update Book Availability");
            System.out.println("8. Display Books (Forward)");
            System.out.println("9. Display Books (Reverse)");
            System.out.println("10. Count Total Books");
            System.out.println("11. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {

                case 1:
                case 2:
                case 3:
                    addBook(choice);
                    break;

                case 4:

                    System.out.print("Enter Book ID to Remove: ");

                    int removeId = readInteger();

                    removeBook(removeId);

                    break;

                case 5:

                    System.out.print("Enter Book Title to Search: ");

                    String title = sc.nextLine().trim();

                    if (title.isEmpty()) {
                        System.out.println("Title cannot be empty!");
                    } else {
                        searchByTitle(title);
                    }

                    break;

                case 6:

                    System.out.print("Enter Author Name to Search: ");

                    String author = sc.nextLine().trim();

                    if (author.isEmpty()) {
                        System.out.println("Author name cannot be empty!");
                    } else {
                        searchByAuthor(author);
                    }

                    break;

                case 7:

                    System.out.print("Enter Book ID: ");

                    int updateId = readInteger();

                    System.out.println("Select New Availability Status:");
                    System.out.println("1. Available");
                    System.out.println("2. Not Available");

                    System.out.print("Enter choice: ");

                    int status = readInteger();

                    if (status == 1 || status == 2) {

                        updateAvailability(updateId, status == 1);

                    } else {

                        System.out.println("Invalid availability status!");
                    }

                    break;

                case 8:

                    displayForward();

                    break;

                case 9:

                    displayReverse();

                    break;

                case 10:

                    System.out.println("\nTotal Books in Library: " +
                            countBooks());

                    break;

                case 11:

                    System.out.println(
                            "Exiting Library Management System..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Please try again."
                    );
            }

        } while (choice != 11);

        sc.close();
    }
}
