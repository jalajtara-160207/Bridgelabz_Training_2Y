import java.util.Scanner;

public class CustomHashMap {

    static Scanner sc = new Scanner(System.in);

    // Node of the linked list
    static class Node {

        int key;
        String value;
        Node next;

        Node(int key, String value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    // Custom HashMap implementation
    static class MyHashMap {

        private final int capacity;
        private Node[] buckets;
        private int size;

        // Constructor
        MyHashMap(int capacity) {

            this.capacity = capacity;
            buckets = new Node[capacity];
            size = 0;
        }

        // Hash function
        private int hash(int key) {

            return Math.floorMod(key, capacity);
        }

        // Insert or update a key-value pair
        void put(int key, String value) {

            if (value == null) {
                System.out.println("Value cannot be null!");
                return;
            }

            int index = hash(key);

            Node current = buckets[index];

            // Check whether key already exists
            while (current != null) {

                if (current.key == key) {

                    current.value = value;

                    System.out.println(
                            "Key updated successfully!");

                    return;
                }

                current = current.next;
            }

            // Create a new node
            Node newNode = new Node(key, value);

            // Insert at the beginning of linked list
            newNode.next = buckets[index];
            buckets[index] = newNode;

            size++;

            System.out.println(
                    "Key-value pair inserted successfully!");
        }

        // Retrieve value using key
        String get(int key) {

            int index = hash(key);

            Node current = buckets[index];

            while (current != null) {

                if (current.key == key) {
                    return current.value;
                }

                current = current.next;
            }

            return null;
        }

        // Delete a key-value pair
        boolean remove(int key) {

            int index = hash(key);

            Node current = buckets[index];
            Node previous = null;

            while (current != null) {

                if (current.key == key) {

                    // If node is the first node
                    if (previous == null) {
                        buckets[index] = current.next;
                    } else {
                        previous.next = current.next;
                    }

                    size--;

                    System.out.println(
                            "Key deleted successfully!");

                    return true;
                }

                previous = current;
                current = current.next;
            }

            System.out.println("Key not found!");

            return false;
        }

        // Display complete HashMap
        void display() {

            System.out.println("\n========== HASH MAP ==========");

            boolean empty = true;

            for (int i = 0; i < capacity; i++) {

                System.out.print("Bucket " + i + " : ");

                Node current = buckets[i];

                if (current == null) {
                    System.out.println("null");
                    continue;
                }

                empty = false;

                while (current != null) {

                    System.out.print(
                            "[" + current.key + " : "
                                    + current.value + "]");

                    current = current.next;

                    if (current != null) {
                        System.out.print(" -> ");
                    }
                }

                System.out.println(" -> null");
            }

            if (empty) {
                System.out.println("HashMap is empty.");
            }

            System.out.println("Total entries: " + size);
            System.out.println("==============================");
        }

        // Return total number of entries
        int size() {
            return size;
        }

        // Check whether HashMap is empty
        boolean isEmpty() {
            return size == 0;
        }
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

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("       CUSTOM HASH MAP");
        System.out.println("==================================");

        System.out.print("Enter HashMap capacity: ");

        int capacity = readInteger();

        if (capacity <= 0) {
            System.out.println(
                    "Capacity must be greater than zero!");
            sc.close();
            return;
        }

        MyHashMap map = new MyHashMap(capacity);

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Insert Key-Value Pair");
            System.out.println("2. Retrieve Value");
            System.out.println("3. Delete Key");
            System.out.println("4. Display HashMap");
            System.out.println("5. Check HashMap Size");
            System.out.println("6. Check if HashMap is Empty");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {

                case 1:

                    System.out.print("Enter key: ");
                    int key = readInteger();

                    System.out.print("Enter value: ");
                    String value = sc.nextLine();

                    map.put(key, value);

                    break;

                case 2:

                    System.out.print("Enter key to retrieve: ");
                    int searchKey = readInteger();

                    String result = map.get(searchKey);

                    if (result == null) {
                        System.out.println("Key not found!");
                    } else {
                        System.out.println(
                                "Value: " + result);
                    }

                    break;

                case 3:

                    System.out.print("Enter key to delete: ");
                    int deleteKey = readInteger();

                    map.remove(deleteKey);

                    break;

                case 4:

                    map.display();

                    break;

                case 5:

                    System.out.println(
                            "Total entries: " + map.size());

                    break;

                case 6:

                    if (map.isEmpty()) {
                        System.out.println("HashMap is empty.");
                    } else {
                        System.out.println(
                                "HashMap is not empty.");
                    }

                    break;

                case 7:

                    System.out.println(
                            "Exiting Custom HashMap...");

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
