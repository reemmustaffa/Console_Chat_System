import java.util.ArrayList;
import java.util.Scanner;

// ================= USER CLASS =================
class User {
    private String name;
    private String type; // Admin or Regular

    public User(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
}

// ================= MESSAGE CLASS =================
class Message {
    private User sender;
    private User receiver;
    private String content;

    public Message(User sender, User receiver, String content) {
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
    }

    public User getSender() {
        return sender;
    }

    public User getReceiver() {
        return receiver;
    }

    public String getContent() {
        return content;
    }
}

// ================= CHAT SYSTEM CLASS =================
class ChatSystem {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Message> messages = new ArrayList<>();

    // Create User
    public void createUser(Scanner sc) {
        System.out.print("Enter username: ");
        String name = sc.nextLine();

        System.out.print("Enter type (Admin/Regular): ");
        String type = sc.nextLine();

        users.add(new User(name, type));
        System.out.println("User created successfully!");
    }

    // Show Users
    public void showUsers() {
        if (users.isEmpty()) {
            System.out.println("No users available.");
            return;
        }

        for (int i = 0; i < users.size(); i++) {
            System.out.println(i + ". " + users.get(i).getName() + " (" + users.get(i).getType() + ")");
        }
    }

    // Send Message
    public void sendMessage(Scanner sc) {
        if (users.size() < 2) {
            System.out.println("Not enough users.");
            return;
        }

        System.out.println("Choose sender:");
        showUsers();
        int senderIndex = sc.nextInt();

        System.out.println("Choose receiver:");
        showUsers();
        int receiverIndex = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter message: ");
        String content = sc.nextLine();

        messages.add(new Message(users.get(senderIndex), users.get(receiverIndex), content));
        System.out.println("Message sent!");
    }

    // View Messages
    public void viewMessages(Scanner sc) {
        if (users.isEmpty()) {
            System.out.println("No users available.");
            return;
        }

        System.out.println("Choose user:");
        showUsers();
        int userIndex = sc.nextInt();
        sc.nextLine();

        User selectedUser = users.get(userIndex);

        System.out.println(selectedUser.getName() + " received:");

        boolean found = false;
        for (int i = 0; i < messages.size(); i++) {
            Message m = messages.get(i);
            if (m.getReceiver() == selectedUser) {
                System.out.println(i + ". From " + m.getSender().getName() + ": " + m.getContent());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No messages.");
        }
    }

    // ================= DELETE MESSAGE FEATURE =================
    public void deleteMessage(Scanner sc) {
        if (messages.isEmpty()) {
            System.out.println("No messages to delete.");
            return;
        }

        System.out.println("All messages:");
        for (int i = 0; i < messages.size(); i++) {
            Message m = messages.get(i);
            System.out.println(i + ". From " + m.getSender().getName() +
                    " to " + m.getReceiver().getName() +
                    " : " + m.getContent());
        }

        System.out.print("Enter message index to delete: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index < 0 || index >= messages.size()) {
            System.out.println("Invalid index!");
            return;
        }

        messages.remove(index);
        System.out.println("Message deleted successfully!");
    }

    // Broadcast Message (Admin only)
    public void broadcastMessage(Scanner sc) {
        System.out.println("Choose admin sender:");
        showUsers();
        int senderIndex = sc.nextInt();
        sc.nextLine();

        User sender = users.get(senderIndex);

        if (!sender.getType().equalsIgnoreCase("Admin")) {
            System.out.println("Only Admin can broadcast!");
            return;
        }

        System.out.print("Enter message: ");
        String content = sc.nextLine();

        for (User u : users) {
            if (u != sender) {
                messages.add(new Message(sender, u, content));
            }
        }

        System.out.println("Broadcast sent to all users!");
    }
}

// ================= MAIN CLASS =================
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ChatSystem system = new ChatSystem();

        int choice;

        do {
            System.out.println("\n=== Chat System ===");
            System.out.println("1. Create User");
            System.out.println("2. Send Message");
            System.out.println("3. View Messages");
            System.out.println("4. Delete Message");
            System.out.println("5. Broadcast Message (Admin)");
            System.out.println("6. Exit");

            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> system.createUser(sc);
                case 2 -> system.sendMessage(sc);
                case 3 -> system.viewMessages(sc);
                case 4 -> system.deleteMessage(sc);
                case 5 -> system.broadcastMessage(sc);
                case 6 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}
