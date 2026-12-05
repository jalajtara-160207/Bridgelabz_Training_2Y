import java.util.Scanner;
public class InventoryManagementSystem {

    // Node class representing an inventory item
    static class ItemNode {
        String itemName;
        int itemId;
        int quantity;
        double price;
        ItemNode next;

        // Constructor
        ItemNode(String itemName, int itemId, int quantity, double price) {
            this.itemName = itemName;
            this.itemId = itemId;
            this.quantity = quantity;
            this.price = price;
            this.next = null;
        }
    }

    // Head pointer
    static ItemNode head = null;

    static Scanner sc = new Scanner(System.in);

    // Check whether Item ID already exists
    static boolean itemIdExists(int id) {
        ItemNode current = head;

        while (current != null) {
            if (current.itemId == id) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    // 1. Insert item at the beginning
    static void insertAtBeginning(String name, int id,
                                  int quantity, double price) {

        ItemNode newNode = new ItemNode(name, id, quantity, price);

        newNode.next = head;
        head = newNode;

        System.out.println("Item added at the beginning successfully!");
    }

    // 2. Insert item at the end
    static void insertAtEnd(String name, int id,
                            int quantity, double price) {

        ItemNode newNode = new ItemNode(name, id, quantity, price);

        if (head == null) {
            head = newNode;
            System.out.println("Item added successfully!");
            return;
        }

        ItemNode current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;

        System.out.println("Item added at the end successfully!");
    }

    // 3. Insert item at a specific position (1-based indexing)
    static void insertAtPosition(String name, int id,
                                 int quantity, double price,
                                 int position) {

        if (position < 1) {
            System.out.println("Invalid position!");
            return;
        }

        if (position == 1) {
            insertAtBeginning(name, id, quantity, price);
            return;
        }

        ItemNode current = head;

        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Invalid position! Position exceeds list size.");
            return;
        }

        ItemNode newNode = new ItemNode(name, id, quantity, price);

        newNode.next = current.next;
        current.next = newNode;

        System.out.println("Item added at position " + position + " successfully!");
    }

    // 4. Remove item by Item ID
    static void removeItem(int id) {

        if (head == null) {
            System.out.println("Inventory is empty!");
            return;
        }

        // If the first node contains the required ID
        if (head.itemId == id) {
            ItemNode temp = head;
            head = head.next;
            temp.next = null;

            System.out.println("Item removed successfully!");
            return;
        }

        ItemNode current = head;

        while (current.next != null &&
                current.next.itemId != id) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Item not found!");
            return;
        }

        ItemNode temp = current.next;
        current.next = temp.next;
        temp.next = null;

        System.out.println("Item removed successfully!");
    }

    // 5. Update quantity by Item ID
    static void updateQuantity(int id, int newQuantity) {

        ItemNode current = head;

        while (current != null) {

            if (current.itemId == id) {
                current.quantity = newQuantity;

                System.out.println("Item quantity updated successfully!");
                return;
            }

            current = current.next;
        }

        System.out.println("Item not found!");
    }

    // 6. Search item by Item ID
    static void searchById(int id) {

        ItemNode current = head;

        while (current != null) {

            if (current.itemId == id) {
                System.out.println("\nItem Found!");
                displayItem(current);
                return;
            }

            current = current.next;
        }

        System.out.println("Item not found!");
    }

    // 7. Search item by Item Name
    static void searchByName(String name) {

        ItemNode current = head;
        boolean found = false;

        while (current != null) {

            if (current.itemName.equalsIgnoreCase(name)) {
                displayItem(current);
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("Item not found!");
        }
    }

    // Display a single item
    static void displayItem(ItemNode item) {

        System.out.println("------------------------------------");
        System.out.println("Item Name  : " + item.itemName);
        System.out.println("Item ID    : " + item.itemId);
        System.out.println("Quantity   : " + item.quantity);
        System.out.printf("Price      : Rs. %.2f%n", item.price);
        System.out.printf("Item Value : Rs. %.2f%n",
                item.quantity * item.price);
        System.out.println("------------------------------------");
    }

    // 8. Display all inventory items
    static void displayInventory() {

        if (head == null) {
            System.out.println("Inventory is empty!");
            return;
        }

        ItemNode current = head;

        System.out.println("\n========== INVENTORY RECORDS ==========");

        while (current != null) {
            displayItem(current);
            current = current.next;
        }
    }

    // 9. Calculate total inventory value
    static void calculateTotalValue() {

        ItemNode current = head;
        double totalValue = 0;

        while (current != null) {

            totalValue += current.price * current.quantity;

            current = current.next;
        }

        System.out.println("\n========== INVENTORY VALUE ==========");
        System.out.printf("Total Inventory Value: Rs. %.2f%n", totalValue);
        System.out.println("=====================================");
    }

    // 10. Find middle node for Merge Sort
    static ItemNode getMiddle(ItemNode start) {

        if (start == null || start.next == null) {
            return start;
        }

        ItemNode slow = start;
        ItemNode fast = start.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // 11. Merge two sorted linked lists
    static ItemNode merge(ItemNode first, ItemNode second,
                          int sortChoice, boolean ascending) {

        if (first == null) {
            return second;
        }

        if (second == null) {
            return first;
        }

        ItemNode result;

        if (compareItems(first, second, sortChoice, ascending) <= 0) {

            result = first;
            result.next = merge(first.next, second,
                    sortChoice, ascending);

        } else {

            result = second;
            result.next = merge(first, second.next,
                    sortChoice, ascending);
        }

        return result;
    }

    // Compare items based on selected sorting field and order
    static int compareItems(ItemNode first, ItemNode second,
                            int sortChoice, boolean ascending) {

        int comparison;

        if (sortChoice == 1) {
            comparison = first.itemName.compareToIgnoreCase(second.itemName);
        } else {
            comparison = Double.compare(first.price, second.price);
        }

        if (!ascending) {
            comparison = -comparison;
        }

        return comparison;
    }

    // 12. Merge Sort implementation
    static ItemNode mergeSort(ItemNode start,
                              int sortChoice, boolean ascending) {

        // Base case
        if (start == null || start.next == null) {
            return start;
        }

        // Divide the linked list into two halves
        ItemNode middle = getMiddle(start);

        ItemNode secondHalf = middle.next;
        middle.next = null;

        // Recursively sort both halves
        ItemNode first = mergeSort(start, sortChoice, ascending);
        ItemNode second = mergeSort(secondHalf, sortChoice, ascending);

        // Merge the sorted halves
        return merge(first, second, sortChoice, ascending);
    }

    // 13. Sort inventory
    static void sortInventory(int sortChoice, boolean ascending) {

        if (head == null) {
            System.out.println("Inventory is empty!");
            return;
        }

        head = mergeSort(head, sortChoice, ascending);

        System.out.println("\nInventory sorted successfully!");

        if (sortChoice == 1) {
            System.out.println("Sorting By: Item Name");
        } else {
            System.out.println("Sorting By: Price");
        }

        System.out.println("Order: " +
                (ascending ? "Ascending" : "Descending"));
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

    // Safely read price
    static double readPrice() {

        while (true) {

            if (sc.hasNextDouble()) {

                double price = sc.nextDouble();
                sc.nextLine();

                if (Double.isFinite(price) && price >= 0) {
                    return price;
                }

                System.out.print("Price cannot be negative: ");

            } else {
                System.out.print("Invalid price! Enter a number: ");
                sc.nextLine();
            }
        }
    }

    // Add item according to insertion choice
    static void addItem(int choice) {

        System.out.print("Enter Item ID: ");
        int id = readInteger();

        if (id <= 0) {
            System.out.println("Item ID must be positive!");
            return;
        }

        if (itemIdExists(id)) {
            System.out.println("Item ID already exists!");
            return;
        }

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Item name cannot be empty!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int quantity = readInteger();

        if (quantity < 0) {
            System.out.println("Quantity cannot be negative!");
            return;
        }

        System.out.print("Enter Price: ");
        double price = readPrice();

        switch (choice) {

            case 1:
                insertAtBeginning(name, id, quantity, price);
                break;

            case 2:
                insertAtEnd(name, id, quantity, price);
                break;

            case 3:
                System.out.print("Enter Position: ");
                int position = readInteger();

                insertAtPosition(name, id, quantity, price, position);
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
            System.out.println("     INVENTORY MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Item at Beginning");
            System.out.println("2. Add Item at End");
            System.out.println("3. Add Item at Specific Position");
            System.out.println("4. Remove Item by ID");
            System.out.println("5. Update Item Quantity");
            System.out.println("6. Search Item by ID");
            System.out.println("7. Search Item by Name");
            System.out.println("8. Display All Inventory Items");
            System.out.println("9. Calculate Total Inventory Value");
            System.out.println("10. Sort Inventory by Item Name");
            System.out.println("11. Sort Inventory by Price");
            System.out.println("12. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = readInteger();

            switch (choice) {

                case 1:
                case 2:
                case 3:
                    addItem(choice);
                    break;

                case 4:
                    System.out.print("Enter Item ID to Remove: ");
                    int removeId = readInteger();
                    removeItem(removeId);
                    break;

                case 5:
                    System.out.print("Enter Item ID: ");
                    int updateId = readInteger();

                    System.out.print("Enter New Quantity: ");
                    int newQuantity = readInteger();

                    if (newQuantity < 0) {
                        System.out.println("Quantity cannot be negative!");
                    } else {
                        updateQuantity(updateId, newQuantity);
                    }
                    break;

                case 6:
                    System.out.print("Enter Item ID to Search: ");
                    int searchId = readInteger();
                    searchById(searchId);
                    break;

                case 7:
                    System.out.print("Enter Item Name to Search: ");
                    String searchName = sc.nextLine().trim();

                    if (searchName.isEmpty()) {
                        System.out.println("Item name cannot be empty!");
                    } else {
                        searchByName(searchName);
                    }
                    break;

                case 8:
                    displayInventory();
                    break;

                case 9:
                    calculateTotalValue();
                    break;

                case 10:
                case 11:

                    System.out.println("\nSelect Sorting Order:");
                    System.out.println("1. Ascending");
                    System.out.println("2. Descending");

                    System.out.print("Enter your choice: ");
                    int order = readInteger();

                    if (order != 1 && order != 2) {
                        System.out.println("Invalid sorting order!");
                    } else {
                        sortInventory(
                                choice == 10 ? 1 : 2,
                                order == 1
                        );
                    }

                    break;

                case 12:
                    System.out.println("Exiting Inventory Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 12);

        sc.close();
    }
}
