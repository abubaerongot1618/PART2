package javaapplication18;

import java.util.ArrayList;
import java.util.Scanner;
import message.Message;

public class JavaApplication18 {

    private static final ArrayList<Message> messages = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    private static boolean isLoggedIn = false;
    private static int totalMessagesToSend = 0;
    private static int messageCount = 0;

    public static void main(String[] args) {

        System.out.println("Welcome to QuickChat");

        login();

        if (isLoggedIn) {

            System.out.println("How many messages do you wish to enter? ");
            totalMessagesToSend = scanner.nextInt();
            scanner.nextLine();

            int choice;

            do {

                displayMenu();

                choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {

                    sendMessages();

                } else if (choice == 2) {

                    showMessages();

                } else if (choice == 3) {

                    System.out.println("Goodbye!");

                } else {

                    System.out.println("Invalid option.");
                }

            } while (choice != 3);
        }
    }

    private static void login() {

        System.out.println("Enter username: ");
        String username = scanner.nextLine();

        System.out.println("Enter password: ");
        String password = scanner.nextLine();

        if (username.equals("abu") && password.equals("abu18")) {

            isLoggedIn = true;
            System.out.println("Login successful!");

        } else {

            System.out.println("Login failed.");
            login();
        }
    }

    private static void displayMenu() {

        System.out.println("\n--- QuickChat Menu ---");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
        System.out.println("Choose option: ");
    }

    private static void sendMessages() {

        for (int i = messageCount; i < totalMessagesToSend; i++) {

            System.out.println("\n--- Message " + (i + 1) + " ---");

            System.out.println("Enter recipient number: ");
            String recipient = scanner.nextLine();

            String messageText;

            do {

                System.out.println("Enter message (max 250 characters): ");
                messageText = scanner.nextLine();

                if (messageText.length() > 250) {

                    System.out.println("Message too long.");
                }

            } while (messageText.length() > 250);

            Message message =
                    new Message(recipient, messageText, messageCount + 1);

            messages.add(message);

            displayMessageDetails(message);

            handleMessageOptions(message);

            messageCount++;
        }

        System.out.println("\nTotal messages sent: " + messageCount);
    }

    private static void handleMessageOptions(Message message) {

        System.out.println("\n1) Send");
        System.out.println("2) Delete");
        System.out.println("3) Store");
        System.out.print("Choose option: ");

        String option = scanner.nextLine();

        if (option.equals("1")) {

            System.out.println("Message successfully sent");

        } else if (option.equals("2")) {

            messages.remove(message);
            System.out.println("Message deleted");

        } else if (option.equals("3")) {

            System.out.println("Message stored");

        } else {

            System.out.println("Invalid option");
        }
    }

    private static void displayMessageDetails(Message message) {

        System.out.println("\n--- Message Details ---");
        System.out.println("Message ID: " + message.getMessageId());
        System.out.println("Message Hash: " + message.getMessageHash());
        System.out.println("Recipient: " + message.getRecipient());
        System.out.println("Message: " + message.getMessageText());
    }

    private static void showMessages() {

        if (messages.isEmpty()) {

            System.out.println("No messages found.");

        } else {

            for (Message message : messages) {

                System.out.println("\n--- Stored Message ---");
                System.out.println("Recipient: " + message.getRecipient());
                System.out.println("Message: " + message.getMessageText());
            }
        }
    }
}