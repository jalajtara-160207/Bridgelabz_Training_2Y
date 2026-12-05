import java.util.Scanner;

public class RoundRobinScheduling {

    // Node class representing a process
    static class ProcessNode {
        int processId;
        int burstTime;
        int remainingTime;
        int priority;
        int waitingTime;
        int completionTime;
        ProcessNode next;

        ProcessNode(int processId, int burstTime, int priority) {
            this.processId = processId;
            this.burstTime = burstTime;
            this.remainingTime = burstTime;
            this.priority = priority;
            this.waitingTime = 0;
            this.completionTime = 0;
            this.next = null;
        }
    }

    // Circular linked list pointers
    static ProcessNode head = null;
    static ProcessNode tail = null;

    static Scanner sc = new Scanner(System.in);

    static boolean schedulingCompleted = false;

    // Check whether a process ID already exists
    static boolean processIdExists(int id) {
        if (head == null) {
            return false;
        }

        ProcessNode current = head;

        do {
            if (current.processId == id) {
                return true;
            }

            current = current.next;

        } while (current != head);

        return false;
    }

    // 1. Add a process at the end of the circular linked list
    static void addProcess(int id, int burstTime, int priority) {

        if (id <= 0 || burstTime <= 0 || priority <= 0) {
            System.out.println("Process ID, burst time and priority must be positive!");
            return;
        }

        if (processIdExists(id)) {
            System.out.println("Process ID already exists!");
            return;
        }

        ProcessNode newNode = new ProcessNode(id, burstTime, priority);

        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }

        System.out.println("Process added successfully!");
    }

    // 2. Remove a process by Process ID
    static boolean removeProcess(int id) {

        if (head == null) {
            return false;
        }

        ProcessNode current = head;
        ProcessNode previous = tail;

        do {
            if (current.processId == id) {

                // Only one process exists
                if (current == head && current == tail) {
                    head = null;
                    tail = null;
                }

                // Removing the first process
                else if (current == head) {
                    head = head.next;
                    tail.next = head;
                }

                // Removing the last process
                else if (current == tail) {
                    tail = previous;
                    tail.next = head;
                }

                // Removing a middle process
                else {
                    previous.next = current.next;
                }

                current.next = null;

                return true;
            }

            previous = current;
            current = current.next;

        } while (current != head);

        return false;
    }

    // 3. Display all processes in the circular linked list
    static void displayProcesses() {

        if (head == null) {
            System.out.println("No processes in the ready queue!");
            return;
        }

        ProcessNode current = head;

        System.out.println("\n========== CIRCULAR PROCESS QUEUE ==========");

        System.out.println(
                "Process ID\tBurst Time\tRemaining Time\tPriority"
        );

        do {
            System.out.println(
                    current.processId + "\t\t" +
                            current.burstTime + "\t\t" +
                            current.remainingTime + "\t\t" +
                            current.priority
            );

            current = current.next;

        } while (current != head);

        System.out.println("============================================");
    }

    // 4. Calculate waiting times for all processes
    static void calculateWaitingTimes() {

        if (head == null) {
            return;
        }

        ProcessNode current = head;

        do {
            current.waitingTime =
                    current.completionTime - current.burstTime;

            current = current.next;

        } while (current != head);
    }

    // 5. Display average waiting time and turnaround time
    static void displayStatistics(
            int totalProcesses,
            int totalWaitingTime,
            int totalTurnaroundTime) {

        if (totalProcesses == 0) {
            System.out.println("No processes were scheduled.");
            return;
        }

        double averageWaitingTime =
                (double) totalWaitingTime / totalProcesses;

        double averageTurnaroundTime =
                (double) totalTurnaroundTime / totalProcesses;

        System.out.println("\n========== SCHEDULING RESULTS ==========");

        System.out.println("Process ID\tBurst Time\tCompletion Time"
                + "\tWaiting Time\tTurnaround Time");

        for (int i = 0; i < completedCount; i++) {
            System.out.println(
                    completedIds[i] + "\t\t" +
                            completedBurstTimes[i] + "\t\t" +
                            completedCompletionTimes[i] + "\t\t" +
                            completedWaitingTimes[i] + "\t\t" +
                            completedTurnaroundTimes[i]
            );
        }

        System.out.println("----------------------------------------");

        System.out.printf(
                "Average Waiting Time    : %.2f%n",
                averageWaitingTime
        );

        System.out.printf(
                "Average Turnaround Time : %.2f%n",
                averageTurnaroundTime
        );

        System.out.println("========================================");
    }

    // Arrays used to retain completed process information
    static int[] completedIds;
    static int[] completedBurstTimes;
    static int[] completedCompletionTimes;
    static int[] completedWaitingTimes;
    static int[] completedTurnaroundTimes;
    static int completedCount = 0;

    // 6. Simulate Round Robin CPU Scheduling
    static void simulateScheduling(int timeQuantum) {

        if (head == null) {
            System.out.println("No processes available for scheduling!");
            return;
        }

        if (timeQuantum <= 0) {
            System.out.println("Time quantum must be positive!");
            return;
        }

        schedulingCompleted = true;

        int totalProcesses = countProcesses();

        completedIds = new int[totalProcesses];
        completedBurstTimes = new int[totalProcesses];
        completedCompletionTimes = new int[totalProcesses];
        completedWaitingTimes = new int[totalProcesses];
        completedTurnaroundTimes = new int[totalProcesses];

        completedCount = 0;

        int currentTime = 0;
        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;

        ProcessNode current = head;

        System.out.println("\n========== ROUND ROBIN SCHEDULING ==========");

        int round = 1;

        while (head != null) {

            System.out.println("\n---------- ROUND " + round + " ----------");

            int processesInThisRound = countProcesses();

            for (int i = 0; i < processesInThisRound; i++) {

                if (current == null || head == null) {
                    break;
                }

                ProcessNode nextProcess = current.next;

                int executionTime = Math.min(
                        timeQuantum,
                        current.remainingTime
                );

                System.out.println(
                        "Process P" + current.processId +
                                " is executing for " + executionTime + " units."
                );

                current.remainingTime -= executionTime;
                currentTime += executionTime;

                // Process has completed execution
                if (current.remainingTime == 0) {

                    current.completionTime = currentTime;

                    int turnaroundTime = current.completionTime;
                    int waitingTime = turnaroundTime - current.burstTime;

                    completedIds[completedCount] = current.processId;
                    completedBurstTimes[completedCount] = current.burstTime;
                    completedCompletionTimes[completedCount] =
                            current.completionTime;
                    completedWaitingTimes[completedCount] = waitingTime;
                    completedTurnaroundTimes[completedCount] =
                            turnaroundTime;

                    completedCount++;

                    totalWaitingTime += waitingTime;
                    totalTurnaroundTime += turnaroundTime;

                    System.out.println(
                            "Process P" + current.processId +
                                    " completed at time " + currentTime + "."
                    );

                    int completedId = current.processId;

                    removeProcess(completedId);

                    if (head == null) {
                        current = null;
                    } else {
                        current = nextProcess == current
                                ? head
                                : nextProcess;

                        // If the removed process was the old tail,
                        // the next process is now the head.
                        if (current == null) {
                            current = head;
                        }
                    }

                } else {

                    System.out.println(
                            "Process P" + current.processId +
                                    " has " + current.remainingTime +
                                    " units remaining."
                    );

                    current = current.next;
                }
            }

            if (head != null) {
                System.out.println("\nProcess Queue After Round " + round + ":");
                displayProcesses();
            } else {
                System.out.println("\nAll processes have completed execution.");
            }

            round++;
        }

        System.out.println("\nAll processes executed successfully!");

        displayStatistics(
                totalProcesses,
                totalWaitingTime,
                totalTurnaroundTime
        );
    }

    // Count processes in the circular linked list
    static int countProcesses() {

        if (head == null) {
            return 0;
        }

        int count = 0;

        ProcessNode current = head;

        do {
            count++;
            current = current.next;

        } while (current != head);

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

    // Main method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("     ROUND ROBIN CPU SCHEDULING");
            System.out.println("====================================");

            System.out.println("1. Add Process");
            System.out.println("2. Remove Process by ID");
            System.out.println("3. Display Process Queue");
            System.out.println("4. Simulate Round Robin Scheduling");
            System.out.println("5. Count Total Processes");
            System.out.println("6. Exit");

            System.out.println("====================================");

            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {

                case 1:

                    if (schedulingCompleted) {
                        System.out.println(
                                "Scheduling has already been completed. "
                                        + "Restart the program to add new processes."
                        );
                        break;
                    }

                    System.out.print("Enter Process ID: ");
                    int id = readInteger();

                    System.out.print("Enter Burst Time: ");
                    int burstTime = readInteger();

                    System.out.print("Enter Priority: ");
                    int priority = readInteger();

                    addProcess(id, burstTime, priority);

                    break;

                case 2:

                    if (schedulingCompleted) {
                        System.out.println(
                                "Scheduling has already been completed."
                        );
                        break;
                    }

                    System.out.print("Enter Process ID to remove: ");

                    int removeId = readInteger();

                    if (removeProcess(removeId)) {
                        System.out.println("Process removed successfully!");
                    } else {
                        System.out.println("Process not found!");
                    }

                    break;

                case 3:

                    displayProcesses();

                    break;

                case 4:

                    if (schedulingCompleted) {
                        System.out.println(
                                "Scheduling has already been completed!"
                        );
                        break;
                    }

                    if (head == null) {
                        System.out.println("Add processes before scheduling!");
                        break;
                    }

                    System.out.print("Enter Time Quantum: ");

                    int quantum = readInteger();

                    simulateScheduling(quantum);

                    break;

                case 5:

                    System.out.println(
                            "Total Processes: " + countProcesses()
                    );

                    break;

                case 6:

                    System.out.println(
                            "Exiting Round Robin CPU Scheduling..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Please try again."
                    );
            }

        } while (choice != 6);

        sc.close();
    }
}