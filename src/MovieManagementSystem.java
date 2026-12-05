import java.util.Scanner;

public class MovieManagementSystem {

    // Node class representing a movie
    static class MovieNode {
        String title;
        String director;
        int year;
        double rating;

        MovieNode next;
        MovieNode prev;

        // Constructor
        MovieNode(String title, String director, int year, double rating) {
            this.title = title;
            this.director = director;
            this.year = year;
            this.rating = rating;
            this.next = null;
            this.prev = null;
        }
    }

    // Head and tail pointers
    static MovieNode head = null;
    static MovieNode tail = null;

    static Scanner sc = new Scanner(System.in);

    // Check whether a movie title already exists
    static boolean titleExists(String title) {
        MovieNode current = head;

        while (current != null) {
            if (current.title.equalsIgnoreCase(title)) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    // 1. Insert movie at the beginning
    static void insertAtBeginning(String title, String director,
                                  int year, double rating) {

        MovieNode newNode = new MovieNode(title, director, year, rating);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        System.out.println("Movie added at the beginning successfully!");
    }

    // 2. Insert movie at the end
    static void insertAtEnd(String title, String director,
                            int year, double rating) {

        MovieNode newNode = new MovieNode(title, director, year, rating);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        System.out.println("Movie added at the end successfully!");
    }

    // 3. Insert movie at a specific position (1-based indexing)
    static void insertAtPosition(String title, String director,
                                 int year, double rating, int position) {

        if (position < 1) {
            System.out.println("Invalid position!");
            return;
        }

        if (position == 1) {
            insertAtBeginning(title, director, year, rating);
            return;
        }

        MovieNode current = head;

        // Traverse to the node before the required position
        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Invalid position! Position exceeds list length.");
            return;
        }

        // If inserting after the last node
        if (current == tail) {
            insertAtEnd(title, director, year, rating);
            return;
        }

        MovieNode newNode = new MovieNode(title, director, year, rating);

        newNode.next = current.next;
        newNode.prev = current;

        current.next.prev = newNode;
        current.next = newNode;

        System.out.println("Movie added at position " + position + " successfully!");
    }

    // 4. Remove movie by title
    static void removeMovie(String title) {

        MovieNode current = head;

        while (current != null &&
                !current.title.equalsIgnoreCase(title)) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Movie not found!");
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

        // Disconnect the deleted node
        current.next = null;
        current.prev = null;

        System.out.println("Movie removed successfully!");
    }

    // 5. Search movie by director
    static void searchByDirector(String director) {

        MovieNode current = head;
        boolean found = false;

        while (current != null) {

            if (current.director.equalsIgnoreCase(director)) {
                displayMovie(current);
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("No movies found for this director!");
        }
    }

    // 6. Search movie by rating
    static void searchByRating(double rating) {

        MovieNode current = head;
        boolean found = false;

        while (current != null) {

            if (Double.compare(current.rating, rating) == 0) {
                displayMovie(current);
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("No movies found with this rating!");
        }
    }

    // Display a single movie record
    static void displayMovie(MovieNode movie) {

        System.out.println("\n--------------------------------");
        System.out.println("Movie Title : " + movie.title);
        System.out.println("Director    : " + movie.director);
        System.out.println("Year        : " + movie.year);
        System.out.println("Rating      : " + movie.rating);
        System.out.println("--------------------------------");
    }

    // 7. Display all movies in forward order
    static void displayForward() {

        if (head == null) {
            System.out.println("Movie list is empty!");
            return;
        }

        MovieNode current = head;

        System.out.println("\n========== FORWARD DISPLAY ==========");

        while (current != null) {
            displayMovie(current);
            current = current.next;
        }
    }

    // 8. Display all movies in reverse order
    static void displayReverse() {

        if (tail == null) {
            System.out.println("Movie list is empty!");
            return;
        }

        MovieNode current = tail;

        System.out.println("\n========== REVERSE DISPLAY ==========");

        while (current != null) {
            displayMovie(current);
            current = current.prev;
        }
    }

    // 9. Update movie rating by title
    static void updateRating(String title, double newRating) {

        MovieNode current = head;

        while (current != null) {

            if (current.title.equalsIgnoreCase(title)) {

                current.rating = newRating;

                System.out.println("Movie rating updated successfully!");
                return;
            }

            current = current.next;
        }

        System.out.println("Movie not found!");
    }

    // Safely read an integer
    static int readInteger() {

        while (!sc.hasNextInt()) {
            System.out.print("Invalid input! Enter an integer: ");
            sc.nextLine();
        }

        int value = sc.nextInt();
        sc.nextLine();

        return value;
    }

    // Safely read a rating
    static double readRating() {

        while (true) {

            if (sc.hasNextDouble()) {

                double rating = sc.nextDouble();
                sc.nextLine();

                if (Double.isFinite(rating) &&
                        rating >= 0.0 && rating <= 10.0) {
                    return rating;
                }

                System.out.print("Rating must be between 0 and 10: ");

            } else {
                System.out.print("Invalid rating! Enter a number: ");
                sc.nextLine();
            }
        }
    }

    // Add movie according to insertion choice
    static void addMovie(int choice) {

        System.out.print("Enter Movie Title: ");
        String title = sc.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Movie title cannot be empty!");
            return;
        }

        if (titleExists(title)) {
            System.out.println("Movie title already exists!");
            return;
        }

        System.out.print("Enter Director Name: ");
        String director = sc.nextLine().trim();

        if (director.isEmpty()) {
            System.out.println("Director name cannot be empty!");
            return;
        }

        System.out.print("Enter Year of Release: ");
        int year = readInteger();

        if (year < 1888 || year > 2100) {
            System.out.println("Enter a valid release year!");
            return;
        }

        System.out.print("Enter Rating (0-10): ");
        double rating = readRating();

        switch (choice) {

            case 1:
                insertAtBeginning(title, director, year, rating);
                break;

            case 2:
                insertAtEnd(title, director, year, rating);
                break;

            case 3:
                System.out.print("Enter Position: ");
                int position = readInteger();

                insertAtPosition(title, director, year, rating, position);
                break;

            default:
                System.out.println("Invalid insertion choice!");
        }
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       MOVIE MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Movie at Beginning");
            System.out.println("2. Add Movie at End");
            System.out.println("3. Add Movie at Specific Position");
            System.out.println("4. Remove Movie by Title");
            System.out.println("5. Search Movie by Director");
            System.out.println("6. Search Movie by Rating");
            System.out.println("7. Display All Movies (Forward)");
            System.out.println("8. Display All Movies (Reverse)");
            System.out.println("9. Update Movie Rating");
            System.out.println("10. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = readInteger();

            switch (choice) {

                case 1:
                case 2:
                case 3:
                    addMovie(choice);
                    break;

                case 4:
                    System.out.print("Enter Movie Title to Remove: ");
                    String removeTitle = sc.nextLine().trim();

                    removeMovie(removeTitle);
                    break;

                case 5:
                    System.out.print("Enter Director Name to Search: ");
                    String director = sc.nextLine().trim();

                    searchByDirector(director);
                    break;

                case 6:
                    System.out.print("Enter Rating to Search: ");
                    double rating = readRating();

                    searchByRating(rating);
                    break;

                case 7:
                    displayForward();
                    break;

                case 8:
                    displayReverse();
                    break;

                case 9:
                    System.out.print("Enter Movie Title: ");
                    String updateTitle = sc.nextLine().trim();

                    System.out.print("Enter New Rating (0-10): ");
                    double newRating = readRating();

                    updateRating(updateTitle, newRating);
                    break;

                case 10:
                    System.out.println("Exiting Movie Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 10);

        sc.close();
    }
}