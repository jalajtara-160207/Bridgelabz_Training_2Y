import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OnlineTicketReservationSystem {

    // Node representing a booked ticket
    static class TicketNode {
        int ticketId;
        String customerName;
        String movieName;
        String seatNumber;
        String bookingTime;
        TicketNode next;

        TicketNode(int ticketId, String customerName,
                   String movieName, String seatNumber,
                   String bookingTime) {

            this.ticketId = ticketId;
            this.customerName = customerName;
            this.movieName = movieName;
            this.seatNumber = seatNumber;
            this.bookingTime = bookingTime;
            this.next = null;
        }
    }

    // Circular linked list pointers
    static TicketNode head = null;
    static TicketNode tail = null;

    static int totalTickets = 0;

    static Scanner sc = new Scanner(System.in);

    // Check whether a Ticket ID already exists
    static boolean ticketExists(int ticketId) {

        if (head == null) {
            return false;
        }

        TicketNode current = head;

        do {
            if (current.ticketId == ticketId) {
                return true;
            }

            current = current.next;

        } while (current != head);

        return false;
    }

    // 1. Add a new ticket at the end of the circular linked list
    static void addTicket(int ticketId, String customerName,
                          String movieName, String seatNumber) {

        if (ticketId <= 0 ||
                customerName == null || customerName.trim().isEmpty() ||
                movieName == null || movieName.trim().isEmpty() ||
                seatNumber == null || seatNumber.trim().isEmpty()) {

            System.out.println("Invalid ticket details!");
            return;
        }

        if (ticketExists(ticketId)) {
            System.out.println("Ticket ID already exists!");
            return;
        }

        // Generate current booking time
        String bookingTime = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );

        TicketNode newNode = new TicketNode(
                ticketId,
                customerName.trim(),
                movieName.trim(),
                seatNumber.trim(),
                bookingTime
        );

        // Case 1: First ticket
        if (head == null) {

            head = tail = newNode;
            newNode.next = head;

        } else {

            // Case 2: Add ticket at the end
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }

        totalTickets++;

        System.out.println("Ticket booked successfully!");
        System.out.println("Your Ticket ID is: " + ticketId);
    }

    // 2. Remove a ticket by Ticket ID
    static void removeTicket(int ticketId) {

        if (head == null) {
            System.out.println("No tickets available!");
            return;
        }

        TicketNode current = head;
        TicketNode previous = tail;

        do {

            if (current.ticketId == ticketId) {

                // Case 1: Only one ticket exists
                if (head == tail) {

                    head = null;
                    tail = null;

                }

                // Case 2: Remove the first ticket
                else if (current == head) {

                    head = head.next;
                    tail.next = head;

                }

                // Case 3: Remove the last ticket
                else if (current == tail) {

                    tail = previous;
                    tail.next = head;

                }

                // Case 4: Remove a middle ticket
                else {

                    previous.next = current.next;
                }

                current.next = null;
                totalTickets--;

                System.out.println(
                        "Ticket ID " + ticketId +
                                " cancelled successfully!"
                );

                return;
            }

            previous = current;
            current = current.next;

        } while (current != head);

        System.out.println("Ticket ID not found!");
    }

    // 3. Display all booked tickets
    static void displayTickets() {

        if (head == null) {
            System.out.println("No booked tickets available!");
            return;
        }

        TicketNode current = head;

        System.out.println("\n========== BOOKED TICKETS ==========");

        System.out.printf(
                "%-10s %-18s %-18s %-12s %-20s%n",
                "Ticket ID", "Customer", "Movie",
                "Seat", "Booking Time"
        );

        System.out.println(
                "--------------------------------------------------------------------------"
        );

        do {

            System.out.printf(
                    "%-10d %-18s %-18s %-12s %-20s%n",
                    current.ticketId,
                    current.customerName,
                    current.movieName,
                    current.seatNumber,
                    current.bookingTime
            );

            current = current.next;

        } while (current != head);

        System.out.println(
                "--------------------------------------------------------------------------"
        );

        System.out.println("Total Booked Tickets: " + totalTickets);
    }

    // 4(a). Search tickets by Customer Name
    static void searchByCustomerName(String customerName) {

        if (head == null) {
            System.out.println("No tickets available!");
            return;
        }

        if (customerName == null || customerName.trim().isEmpty()) {
            System.out.println("Customer name cannot be empty!");
            return;
        }

        TicketNode current = head;
        boolean found = false;

        System.out.println("\n========== CUSTOMER SEARCH RESULTS ==========");

        do {

            if (current.customerName.equalsIgnoreCase(
                    customerName.trim())) {

                displayTicketDetails(current);
                found = true;
            }

            current = current.next;

        } while (current != head);

        if (!found) {
            System.out.println("No tickets found for this customer!");
        }
    }

    // 4(b). Search tickets by Movie Name
    static void searchByMovieName(String movieName) {

        if (head == null) {
            System.out.println("No tickets available!");
            return;
        }

        if (movieName == null || movieName.trim().isEmpty()) {
            System.out.println("Movie name cannot be empty!");
            return;
        }

        TicketNode current = head;
        boolean found = false;

        System.out.println("\n========== MOVIE SEARCH RESULTS ==========");

        do {

            if (current.movieName.equalsIgnoreCase(movieName.trim())) {

                displayTicketDetails(current);
                found = true;
            }

            current = current.next;

        } while (current != head);

        if (!found) {
            System.out.println("No tickets found for this movie!");
        }
    }

    // Display complete details of one ticket
    static void displayTicketDetails(TicketNode ticket) {

        System.out.println("------------------------------------");
        System.out.println("Ticket ID    : " + ticket.ticketId);
        System.out.println("Customer     : " + ticket.customerName);
        System.out.println("Movie        : " + ticket.movieName);
        System.out.println("Seat Number  : " + ticket.seatNumber);
        System.out.println("Booking Time : " + ticket.bookingTime);
        System.out.println("------------------------------------");
    }

    // 5. Calculate total number of booked tickets
    static void countTickets() {

        System.out.println(
                "Total Number of Booked Tickets: " + totalTickets
        );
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

            System.out.println("\n==========================================");
            System.out.println("      ONLINE TICKET RESERVATION SYSTEM");
            System.out.println("==========================================");

            System.out.println("1. Book a New Ticket");
            System.out.println("2. Cancel Ticket by Ticket ID");
            System.out.println("3. Display All Booked Tickets");
            System.out.println("4. Search Ticket by Customer Name");
            System.out.println("5. Search Ticket by Movie Name");
            System.out.println("6. Count Total Booked Tickets");
            System.out.println("7. Exit");

            System.out.println("==========================================");

            System.out.print("Enter your choice: ");
            choice = readInteger();

            switch (choice) {

                case 1:

                    System.out.print("Enter Ticket ID: ");
                    int ticketId = readInteger();

                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();

                    System.out.print("Enter Movie Name: ");
                    String movieName = sc.nextLine();

                    System.out.print("Enter Seat Number: ");
                    String seatNumber = sc.nextLine();

                    addTicket(
                            ticketId,
                            customerName,
                            movieName,
                            seatNumber
                    );

                    break;

                case 2:

                    System.out.print("Enter Ticket ID to cancel: ");
                    int cancelId = readInteger();

                    removeTicket(cancelId);

                    break;

                case 3:

                    displayTickets();

                    break;

                case 4:

                    System.out.print("Enter Customer Name to search: ");
                    String searchCustomer = sc.nextLine();

                    searchByCustomerName(searchCustomer);

                    break;

                case 5:

                    System.out.print("Enter Movie Name to search: ");
                    String searchMovie = sc.nextLine();

                    searchByMovieName(searchMovie);

                    break;

                case 6:

                    countTickets();

                    break;

                case 7:

                    System.out.println(
                            "Thank you for using the Ticket Reservation System!"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Please select between 1 and 7."
                    );
            }

        } while (choice != 7);

        sc.close();
    }
}
