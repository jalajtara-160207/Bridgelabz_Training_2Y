import java.util.Scanner;

public class SocialMediaFriendManagement {

    // Nested node representing a friend's User ID
    static class FriendNode {
        int friendId;
        FriendNode next;

        FriendNode(int friendId) {
            this.friendId = friendId;
            this.next = null;
        }
    }

    // Node representing a social media user
    static class UserNode {
        int userId;
        String name;
        int age;
        FriendNode friends;
        UserNode next;

        UserNode(int userId, String name, int age) {
            this.userId = userId;
            this.name = name;
            this.age = age;
            this.friends = null;
            this.next = null;
        }
    }

    // Head of the main singly linked list
    static UserNode head = null;

    static Scanner sc = new Scanner(System.in);

    // Find a user using User ID
    static UserNode findUserById(int userId) {
        UserNode current = head;

        while (current != null) {
            if (current.userId == userId) {
                return current;
            }

            current = current.next;
        }

        return null;
    }

    // Check whether a friend connection already exists
    static boolean isFriend(UserNode user, int friendId) {
        if (user == null) {
            return false;
        }

        FriendNode current = user.friends;

        while (current != null) {
            if (current.friendId == friendId) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Add a friend ID to a user's friend list
    static void addFriendId(UserNode user, int friendId) {
        FriendNode newNode = new FriendNode(friendId);

        if (user.friends == null) {
            user.friends = newNode;
            return;
        }

        FriendNode current = user.friends;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    // Remove a friend ID from a user's friend list
    static boolean removeFriendId(UserNode user, int friendId) {
        if (user == null || user.friends == null) {
            return false;
        }

        FriendNode current = user.friends;
        FriendNode previous = null;

        while (current != null) {
            if (current.friendId == friendId) {

                if (previous == null) {
                    user.friends = current.next;
                } else {
                    previous.next = current.next;
                }

                current.next = null;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // Add a new user at the end of the main linked list
    static void addUser(int userId, String name, int age) {

        if (userId <= 0 || age <= 0 || name == null || name.trim().isEmpty()) {
            System.out.println("Invalid user details!");
            return;
        }

        if (findUserById(userId) != null) {
            System.out.println("User ID already exists!");
            return;
        }

        UserNode newNode = new UserNode(userId, name.trim(), age);

        if (head == null) {
            head = newNode;
        } else {
            UserNode current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        System.out.println("User added successfully!");
    }

    // 1. Add a friend connection between two users
    static void addFriendConnection(int userId1, int userId2) {

        if (userId1 == userId2) {
            System.out.println("A user cannot be friends with themselves!");
            return;
        }

        UserNode user1 = findUserById(userId1);
        UserNode user2 = findUserById(userId2);

        if (user1 == null || user2 == null) {
            System.out.println("One or both users do not exist!");
            return;
        }

        if (isFriend(user1, userId2)) {
            System.out.println("Friend connection already exists!");
            return;
        }

        // Add a mutual connection
        addFriendId(user1, userId2);
        addFriendId(user2, userId1);

        System.out.println(
                user1.name + " and " + user2.name +
                        " are now friends!"
        );
    }

    // 2. Remove a friend connection
    static void removeFriendConnection(int userId1, int userId2) {

        UserNode user1 = findUserById(userId1);
        UserNode user2 = findUserById(userId2);

        if (user1 == null || user2 == null) {
            System.out.println("One or both users do not exist!");
            return;
        }

        boolean removed1 = removeFriendId(user1, userId2);
        boolean removed2 = removeFriendId(user2, userId1);

        if (removed1 && removed2) {
            System.out.println("Friend connection removed successfully!");
        } else {
            System.out.println("These users are not connected as friends!");
        }
    }

    // 3. Find mutual friends between two users
    static void findMutualFriends(int userId1, int userId2) {

        UserNode user1 = findUserById(userId1);
        UserNode user2 = findUserById(userId2);

        if (user1 == null || user2 == null) {
            System.out.println("One or both users do not exist!");
            return;
        }

        FriendNode friend1 = user1.friends;

        boolean found = false;

        System.out.println(
                "\nMutual friends of " + user1.name +
                        " and " + user2.name + ":"
        );

        while (friend1 != null) {

            if (isFriend(user2, friend1.friendId)) {

                UserNode mutualFriend =
                        findUserById(friend1.friendId);

                if (mutualFriend != null) {
                    System.out.println(
                            "User ID: " + mutualFriend.userId +
                                    ", Name: " + mutualFriend.name
                    );

                    found = true;
                }
            }

            friend1 = friend1.next;
        }

        if (!found) {
            System.out.println("No mutual friends found.");
        }
    }

    // 4. Display all friends of a specific user
    static void displayFriends(int userId) {

        UserNode user = findUserById(userId);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        System.out.println("\nFriends of " + user.name + ":");

        if (user.friends == null) {
            System.out.println("This user has no friends.");
            return;
        }

        FriendNode current = user.friends;

        System.out.println("--------------------------------");
        System.out.println("User ID\t\tName\t\tAge");
        System.out.println("--------------------------------");

        while (current != null) {

            UserNode friend = findUserById(current.friendId);

            if (friend != null) {
                System.out.println(
                        friend.userId + "\t\t" +
                                friend.name + "\t\t" +
                                friend.age
                );
            }

            current = current.next;
        }

        System.out.println("--------------------------------");
    }

    // 5(a). Search a user by User ID
    static void searchById(int userId) {

        UserNode user = findUserById(userId);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        displayUserDetails(user);
    }

    // 5(b). Search users by Name
    static void searchByName(String name) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        UserNode current = head;
        boolean found = false;

        while (current != null) {

            if (current.name.equalsIgnoreCase(name.trim())) {
                displayUserDetails(current);
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("No user found with this name!");
        }
    }

    // Display details of a user
    static void displayUserDetails(UserNode user) {

        System.out.println("\n========== USER DETAILS ==========");
        System.out.println("User ID : " + user.userId);
        System.out.println("Name    : " + user.name);
        System.out.println("Age     : " + user.age);
        System.out.println("Friends : " + countFriends(user));
        System.out.println("==================================");
    }

    // 6. Count the number of friends of a user
    static int countFriends(UserNode user) {

        int count = 0;

        FriendNode current = user.friends;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }

    // Display the number of friends for every user
    static void countFriendsForEachUser() {

        if (head == null) {
            System.out.println("No users available!");
            return;
        }

        UserNode current = head;

        System.out.println("\n========== FRIEND COUNTS ==========");
        System.out.println("User ID\t\tName\t\tTotal Friends");
        System.out.println("-----------------------------------");

        while (current != null) {

            System.out.println(
                    current.userId + "\t\t" +
                            current.name + "\t\t" +
                            countFriends(current)
            );

            current = current.next;
        }

        System.out.println("-----------------------------------");
    }

    // Display all registered users
    static void displayAllUsers() {

        if (head == null) {
            System.out.println("No users registered!");
            return;
        }

        UserNode current = head;

        System.out.println("\n========== ALL REGISTERED USERS ==========");
        System.out.println("User ID\t\tName\t\tAge\t\tFriends");
        System.out.println("------------------------------------------");

        while (current != null) {

            System.out.println(
                    current.userId + "\t\t" +
                            current.name + "\t\t" +
                            current.age + "\t\t" +
                            countFriends(current)
            );

            current = current.next;
        }

        System.out.println("------------------------------------------");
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
            System.out.println("   SOCIAL MEDIA FRIEND MANAGEMENT");
            System.out.println("======================================");

            System.out.println("1. Add New User");
            System.out.println("2. Add Friend Connection");
            System.out.println("3. Remove Friend Connection");
            System.out.println("4. Find Mutual Friends");
            System.out.println("5. Display Friends of a User");
            System.out.println("6. Search User by ID");
            System.out.println("7. Search User by Name");
            System.out.println("8. Count Friends for Each User");
            System.out.println("9. Display All Users");
            System.out.println("10. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = readInteger();

            switch (choice) {

                case 1:

                    System.out.print("Enter User ID: ");
                    int id = readInteger();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = readInteger();

                    addUser(id, name, age);

                    break;

                case 2:

                    System.out.print("Enter First User ID: ");
                    int firstId = readInteger();

                    System.out.print("Enter Second User ID: ");
                    int secondId = readInteger();

                    addFriendConnection(firstId, secondId);

                    break;

                case 3:

                    System.out.print("Enter First User ID: ");
                    int removeId1 = readInteger();

                    System.out.print("Enter Second User ID: ");
                    int removeId2 = readInteger();

                    removeFriendConnection(removeId1, removeId2);

                    break;

                case 4:

                    System.out.print("Enter First User ID: ");
                    int mutualId1 = readInteger();

                    System.out.print("Enter Second User ID: ");
                    int mutualId2 = readInteger();

                    findMutualFriends(mutualId1, mutualId2);

                    break;

                case 5:

                    System.out.print("Enter User ID: ");
                    int displayId = readInteger();

                    displayFriends(displayId);

                    break;

                case 6:

                    System.out.print("Enter User ID to search: ");
                    int searchId = readInteger();

                    searchById(searchId);

                    break;

                case 7:

                    System.out.print("Enter Name to search: ");
                    String searchName = sc.nextLine();

                    searchByName(searchName);

                    break;

                case 8:

                    countFriendsForEachUser();

                    break;

                case 9:

                    displayAllUsers();

                    break;

                case 10:

                    System.out.println(
                            "Exiting Social Media Friend Management System..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Please enter a valid option."
                    );
            }

        } while (choice != 10);

        sc.close();
    }
}
