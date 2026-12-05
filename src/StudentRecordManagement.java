import java.util.Scanner;
public class StudentRecordManagement {
    // Node class representing a student record
    static class StudentNode {
        int rollNumber;
        String name;
        int age;
        String grade;
        StudentNode next;
        // Constructor
        StudentNode(int rollNumber, String name, int age, String grade) {
            this.rollNumber = rollNumber;
            this.name = name;
            this.age = age;
            this.grade = grade;
            this.next = null;
        }
    }
    // Head of the linked list
    static StudentNode head = null;
    static Scanner sc = new Scanner(System.in);
    // Check whether a roll number already exists
    static boolean rollNumberExists(int rollNumber) {
        StudentNode current = head;
        while (current != null) {
            if (current.rollNumber == rollNumber) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
    // 1. Insert student at the beginning
    static void insertAtBeginning(int rollNumber, String name, int age, String grade) {
        StudentNode newNode = new StudentNode(rollNumber, name, age, grade);
        newNode.next = head;
        head = newNode;
        System.out.println("Student record added at the beginning successfully!");
    }
    // 2. Insert student at the end
    static void insertAtEnd(int rollNumber, String name, int age, String grade) {
        StudentNode newNode = new StudentNode(rollNumber, name, age, grade);
        // If linked list is empty
        if (head == null) {
            head = newNode;
            System.out.println("Student record added successfully!");
            return;
        }
        StudentNode current = head;
        // Traverse to the last node
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        System.out.println("Student record added at the end successfully!");
    }
    // 3. Insert student at a specific position (1-based indexing)
    static void insertAtPosition(int rollNumber, String name, int age,
                                 String grade, int position) {
        if (position < 1) {
            System.out.println("Invalid position!");
            return;
        }
        if (position == 1) {
            insertAtBeginning(rollNumber, name, age, grade);
            return;
        }
        StudentNode current = head;
        // Reach the node before the required position
        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.next;
        }
        if (current == null) {
            System.out.println("Invalid position! Position exceeds list length.");
            return;
        }
        StudentNode newNode = new StudentNode(rollNumber, name, age, grade);
        newNode.next = current.next;
        current.next = newNode;
        System.out.println("Student record added at position " + position + " successfully!");
    }
    // 4. Delete student by roll number
    static void deleteStudent(int rollNumber) {
        if (head == null) {
            System.out.println("Student list is empty!");
            return;
        }
        // If the first node contains the required roll number
        if (head.rollNumber == rollNumber) {
            head = head.next;
            System.out.println("Student record deleted successfully!");
            return;
        }
        StudentNode current = head;
        // Search for the node to delete
        while (current.next != null &&
                current.next.rollNumber != rollNumber) {
            current = current.next;
        }
        // If student does not exist
        if (current.next == null) {
            System.out.println("Student record not found!");
            return;
        }
        // Remove the node by updating the next pointer
        current.next = current.next.next;
        System.out.println("Student record deleted successfully!");
    }
    // 5. Search student by roll number
    static void searchStudent(int rollNumber) {
        StudentNode current = head;
        while (current != null) {
            if (current.rollNumber == rollNumber) {
                System.out.println("\nStudent Record Found!");
                System.out.println("------------------------------");
                System.out.println("Roll Number : " + current.rollNumber);
                System.out.println("Name        : " + current.name);
                System.out.println("Age         : " + current.age);
                System.out.println("Grade       : " + current.grade);
                System.out.println("------------------------------");
                return;
            }
            current = current.next;
        }
        System.out.println("Student record not found!");
    }
    // 6. Display all student records
    static void displayStudents() {
        if (head == null) {
            System.out.println("No student records available!");
            return;
        }
        StudentNode current = head;
        System.out.println("\n========== STUDENT RECORDS ==========");
        while (current != null) {
            System.out.println("Roll Number : " + current.rollNumber);
            System.out.println("Name        : " + current.name);
            System.out.println("Age         : " + current.age);
            System.out.println("Grade       : " + current.grade);
            System.out.println("-------------------------------------");
            current = current.next;
        }
    }
    // 7. Update student grade by roll number
    static void updateGrade(int rollNumber, String newGrade) {
        StudentNode current = head;

        while (current != null) {

            if (current.rollNumber == rollNumber) {

                current.grade = newGrade;

                System.out.println("Student grade updated successfully!");
                return;
            }

            current = current.next;
        }

        System.out.println("Student record not found!");
    }

    // Input and insert a new student
    static void addStudent(int choice) {

        System.out.print("Enter Roll Number: ");
        int rollNumber = readInteger();

        if (rollNumber <= 0) {
            System.out.println("Roll number must be positive!");
            return;
        }

        if (rollNumberExists(rollNumber)) {
            System.out.println("Roll number already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter Age: ");
        int age = readInteger();

        if (age <= 0 || age > 150) {
            System.out.println("Enter a valid age!");
            return;
        }

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine().trim();

        if (grade.isEmpty()) {
            System.out.println("Grade cannot be empty!");
            return;
        }

        switch (choice) {

            case 1:
                insertAtBeginning(rollNumber, name, age, grade);
                break;

            case 2:
                insertAtEnd(rollNumber, name, age, grade);
                break;

            case 3:
                System.out.print("Enter Position: ");
                int position = readInteger();

                insertAtPosition(rollNumber, name, age, grade, position);
                break;

            default:
                System.out.println("Invalid insertion choice!");
        }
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

    // Main method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("   STUDENT RECORD MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Student at Beginning");
            System.out.println("2. Add Student at End");
            System.out.println("3. Add Student at Specific Position");
            System.out.println("4. Delete Student by Roll Number");
            System.out.println("5. Search Student by Roll Number");
            System.out.println("6. Display All Student Records");
            System.out.println("7. Update Student Grade");
            System.out.println("8. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = readInteger();

            switch (choice) {

                case 1:
                case 2:
                case 3:
                    addStudent(choice);
                    break;

                case 4:
                    System.out.print("Enter Roll Number to Delete: ");
                    int deleteRoll = readInteger();
                    deleteStudent(deleteRoll);
                    break;

                case 5:
                    System.out.print("Enter Roll Number to Search: ");
                    int searchRoll = readInteger();
                    searchStudent(searchRoll);
                    break;

                case 6:
                    displayStudents();
                    break;

                case 7:
                    System.out.print("Enter Roll Number: ");
                    int updateRoll = readInteger();

                    System.out.print("Enter New Grade: ");
                    String newGrade = sc.nextLine().trim();

                    if (newGrade.isEmpty()) {
                        System.out.println("Grade cannot be empty!");
                    } else {
                        updateGrade(updateRoll, newGrade);
                    }
                    break;

                case 8:
                    System.out.println("Exiting Student Record Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}