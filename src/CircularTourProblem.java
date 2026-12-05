import java.util.Scanner;

public class CircularTourProblem {

    static Scanner sc = new Scanner(System.in);

    // Node representing a petrol pump
    static class Pump {
        int petrol;
        int distance;
        int index;
        Pump next;

        Pump(int petrol, int distance, int index) {
            this.petrol = petrol;
            this.distance = distance;
            this.index = index;
            this.next = null;
        }
    }

    // Circular Queue implementation
    static class CircularQueue {

        Pump front;
        Pump rear;
        int size;

        // Insert petrol pump into the circular queue
        void enqueue(int petrol, int distance, int index) {

            Pump newPump = new Pump(petrol, distance, index);

            if (front == null) {
                front = rear = newPump;
                rear.next = front;
            } else {
                rear.next = newPump;
                rear = newPump;
                rear.next = front;
            }

            size++;
        }

        // Remove the front petrol pump
        void dequeue() {

            if (front == null) {
                return;
            }

            if (front == rear) {
                front = rear = null;
            } else {
                front = front.next;
                rear.next = front;
            }

            size--;
        }

        // Display all petrol pumps
        void display() {

            if (front == null) {
                System.out.println("Queue is empty!");
                return;
            }

            Pump current = front;

            System.out.println("\nPetrol Pump Details:");
            System.out.println("--------------------------------");
            System.out.printf("%-12s %-12s %-12s%n",
                    "Pump", "Petrol", "Distance");

            do {
                System.out.printf("%-12d %-12d %-12d%n",
                        current.index,
                        current.petrol,
                        current.distance);

                current = current.next;

            } while (current != front);
        }

        // Find a valid starting point
        int findStartingPoint() {

            if (front == null) {
                return -1;
            }

            int totalSurplus = 0;
            int currentSurplus = 0;
            int startIndex = 0;

            Pump current = front;

            do {
                int difference = current.petrol - current.distance;

                totalSurplus += difference;
                currentSurplus += difference;

                // If petrol becomes negative,
                // current starting point is invalid
                if (currentSurplus < 0) {

                    startIndex = current.index + 1;
                    currentSurplus = 0;
                }

                current = current.next;

            } while (current != front);

            // If total petrol is less than total distance,
            // completing the tour is impossible
            if (totalSurplus < 0) {
                return -1;
            }

            return startIndex;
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
        System.out.println("       CIRCULAR TOUR PROBLEM");
        System.out.println("==================================");

        System.out.print("Enter number of petrol pumps: ");
        int n = readInteger();

        if (n <= 0) {
            System.out.println("Number of pumps must be positive!");
            sc.close();
            return;
        }

        CircularQueue queue = new CircularQueue();

        for (int i = 0; i < n; i++) {

            System.out.println("\nPetrol Pump " + i);

            System.out.print("Enter petrol available: ");
            int petrol = readInteger();

            System.out.print("Enter distance to next pump: ");
            int distance = readInteger();

            if (petrol < 0 || distance < 0) {
                System.out.println(
                        "Petrol and distance cannot be negative!");
                sc.close();
                return;
            }

            queue.enqueue(petrol, distance, i);
        }

        queue.display();

        int start = queue.findStartingPoint();

        System.out.println("\n========== TOUR RESULT ==========");

        if (start == -1) {
            System.out.println(
                    "No possible starting point exists.");
        } else {
            System.out.println(
                    "Valid starting petrol pump: " + start);

            System.out.println(
                    "The truck can complete the circular tour.");
        }

        System.out.println("=================================");

        sc.close();
    }
}
