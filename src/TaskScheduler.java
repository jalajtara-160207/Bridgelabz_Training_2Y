import java.util.Scanner;

public class TaskScheduler {

    // Node class representing a task
    static class TaskNode {
        int taskId;
        String taskName;
        int priority;
        String dueDate;
        TaskNode next;

        // Constructor
        TaskNode(int taskId, String taskName, int priority, String dueDate) {
            this.taskId = taskId;
            this.taskName = taskName;
            this.priority = priority;
            this.dueDate = dueDate;
            this.next = null;
        }
    }

    // Head and tail pointers
    static TaskNode head = null;
    static TaskNode tail = null;

    // Pointer to the currently selected task
    static TaskNode currentTask = null;

    static Scanner sc = new Scanner(System.in);

    // Check whether Task ID already exists
    static boolean taskIdExists(int taskId) {
        if (head == null) {
            return false;
        }

        TaskNode current = head;

        do {
            if (current.taskId == taskId) {
                return true;
            }
            current = current.next;
        } while (current != head);

        return false;
    }

    // 1. Add task at the beginning
    static void insertAtBeginning(int id, String name,
                                  int priority, String dueDate) {

        TaskNode newNode = new TaskNode(id, name, priority, dueDate);

        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }

        // Select the first task if no current task exists
        if (currentTask == null) {
            currentTask = head;
        }

        System.out.println("Task added at the beginning successfully!");
    }

    // 2. Add task at the end
    static void insertAtEnd(int id, String name,
                            int priority, String dueDate) {

        TaskNode newNode = new TaskNode(id, name, priority, dueDate);

        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }

        if (currentTask == null) {
            currentTask = head;
        }

        System.out.println("Task added at the end successfully!");
    }

    // 3. Add task at a specific position (1-based indexing)
    static void insertAtPosition(int id, String name,
                                 int priority, String dueDate,
                                 int position) {

        if (position < 1) {
            System.out.println("Invalid position!");
            return;
        }

        if (position == 1) {
            insertAtBeginning(id, name, priority, dueDate);
            return;
        }

        if (head == null) {
            System.out.println("Invalid position! List is empty.");
            return;
        }

        TaskNode current = head;

        // Reach the node before the required position
        for (int i = 1; i < position - 1 && current != tail; i++) {
            current = current.next;
        }

        // Position must not exceed list size + 1
        if (current == tail && position > getSize() + 1) {
            System.out.println("Invalid position! Position exceeds list size.");
            return;
        }

        TaskNode newNode = new TaskNode(id, name, priority, dueDate);

        newNode.next = current.next;
        current.next = newNode;

        // Update tail if inserting at the end
        if (current == tail) {
            tail = newNode;
        }

        tail.next = head;

        if (currentTask == null) {
            currentTask = head;
        }

        System.out.println("Task added at position " + position + " successfully!");
    }

    // Calculate the number of tasks
    static int getSize() {
        if (head == null) {
            return 0;
        }

        int count = 0;
        TaskNode current = head;

        do {
            count++;
            current = current.next;
        } while (current != head);

        return count;
    }

    // 4. Remove task by Task ID
    static void deleteTask(int taskId) {

        if (head == null) {
            System.out.println("Task list is empty!");
            return;
        }

        TaskNode current = head;
        TaskNode previous = tail;

        // Search for the task
        do {
            if (current.taskId == taskId) {
                break;
            }

            previous = current;
            current = current.next;

        } while (current != head);

        // Task not found
        if (current.taskId != taskId) {
            System.out.println("Task not found!");
            return;
        }

        // If only one task exists
        if (head == tail) {
            head = tail = currentTask = null;
        } else {

            // If deleting the head node
            if (current == head) {
                head = head.next;
                tail.next = head;
            } else {
                previous.next = current.next;
            }

            // If deleting the tail node
            if (current == tail) {
                tail = previous;
                tail.next = head;
            }

            // Update current task if it was deleted
            if (currentTask == current) {
                currentTask = current.next;
            }
        }

        current.next = null;

        System.out.println("Task deleted successfully!");
    }

    // 5. View current task
    static void viewCurrentTask() {

        if (currentTask == null) {
            System.out.println("No tasks available!");
            return;
        }

        System.out.println("\n========== CURRENT TASK ==========");
        displayTask(currentTask);
    }

    // 6. Move to the next task
    static void moveToNextTask() {

        if (currentTask == null) {
            System.out.println("No tasks available!");
            return;
        }

        currentTask = currentTask.next;

        System.out.println("\nMoved to the next task:");
        displayTask(currentTask);
    }

    // 7. Display all tasks starting from head
    static void displayAllTasks() {

        if (head == null) {
            System.out.println("No tasks available!");
            return;
        }

        TaskNode current = head;

        System.out.println("\n========== ALL TASKS ==========");

        int count = 1;

        do {
            System.out.println("\nTask " + count);
            displayTask(current);

            current = current.next;
            count++;

        } while (current != head);
    }

    // 8. Search tasks by priority
    static void searchByPriority(int priority) {

        if (head == null) {
            System.out.println("Task list is empty!");
            return;
        }

        TaskNode current = head;
        boolean found = false;

        System.out.println("\n========== SEARCH RESULTS ==========");

        do {
            if (current.priority == priority) {
                displayTask(current);
                found = true;
            }

            current = current.next;

        } while (current != head);

        if (!found) {
            System.out.println("No tasks found with priority " + priority);
        }
    }

    // Display a single task
    static void displayTask(TaskNode task) {

        System.out.println("--------------------------------");
        System.out.println("Task ID   : " + task.taskId);
        System.out.println("Task Name : " + task.taskName);
        System.out.println("Priority  : " + task.priority);
        System.out.println("Due Date  : " + task.dueDate);
        System.out.println("--------------------------------");
    }

    // Read a valid integer
    static int readInteger() {

        while (!sc.hasNextInt()) {
            System.out.print("Invalid input! Enter an integer: ");
            sc.nextLine();
        }

        int value = sc.nextInt();
        sc.nextLine();

        return value;
    }

    // Add task according to the selected position
    static void addTask(int choice) {

        System.out.print("Enter Task ID: ");
        int id = readInteger();

        if (id <= 0) {
            System.out.println("Task ID must be positive!");
            return;
        }

        if (taskIdExists(id)) {
            System.out.println("Task ID already exists!");
            return;
        }

        System.out.print("Enter Task Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Task name cannot be empty!");
            return;
        }

        System.out.print("Enter Priority (1-5): ");
        int priority = readInteger();

        if (priority < 1 || priority > 5) {
            System.out.println("Priority must be between 1 and 5!");
            return;
        }

        System.out.print("Enter Due Date (DD-MM-YYYY): ");
        String dueDate = sc.nextLine().trim();

        if (!dueDate.matches("\\d{2}-\\d{2}-\\d{4}")) {
            System.out.println("Invalid date format! Use DD-MM-YYYY.");
            return;
        }

        switch (choice) {

            case 1:
                insertAtBeginning(id, name, priority, dueDate);
                break;

            case 2:
                insertAtEnd(id, name, priority, dueDate);
                break;

            case 3:
                System.out.print("Enter Position: ");
                int position = readInteger();

                insertAtPosition(id, name, priority, dueDate, position);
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
            System.out.println("          TASK SCHEDULER");
            System.out.println("======================================");

            System.out.println("1. Add Task at Beginning");
            System.out.println("2. Add Task at End");
            System.out.println("3. Add Task at Specific Position");
            System.out.println("4. Remove Task by ID");
            System.out.println("5. View Current Task");
            System.out.println("6. Move to Next Task");
            System.out.println("7. Display All Tasks");
            System.out.println("8. Search Task by Priority");
            System.out.println("9. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = readInteger();

            switch (choice) {

                case 1:
                case 2:
                case 3:
                    addTask(choice);
                    break;

                case 4:
                    System.out.print("Enter Task ID to Remove: ");
                    int id = readInteger();
                    deleteTask(id);
                    break;

                case 5:
                    viewCurrentTask();
                    break;

                case 6:
                    moveToNextTask();
                    break;

                case 7:
                    displayAllTasks();
                    break;

                case 8:
                    System.out.print("Enter Priority to Search (1-5): ");
                    int priority = readInteger();

                    if (priority < 1 || priority > 5) {
                        System.out.println("Invalid priority!");
                    } else {
                        searchByPriority(priority);
                    }
                    break;

                case 9:
                    System.out.println("Exiting Task Scheduler...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}