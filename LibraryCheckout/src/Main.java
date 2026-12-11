import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        UserController controller = new UserController();
        Map<Integer, User> users = new HashMap<>();
        Map<Integer, Item> items = new HashMap<>();


        // Populate the library system for ease of demonstration
            // Add users
        users.put(1, new User(1, "Bob"));
        users.put(2, new User(2, "Alice"));
        users.put(3, new User(3, "Jake"));

            //add books
        items.put(1, new Item(1, "Dune: Messiah"));
        items.put(2, new Item(2, "1984"));
        items.put(3, new Item(3, "The Road"));


        System.out.println("System is already populated with users Bob (ID: 1), Alice (ID: 2), Jake (ID: 3)");
        System.out.println("and with items/books \"Dune: Messiah\" (ID: 1), \"1984\" (ID: 2), \"The Road\" (ID: 3)");
        System.out.println("True represents a successful action, false represents an unsuccessful action.");

        String userInput = "";
        while (!userInput.equalsIgnoreCase("EXIT")) {
            System.out.println();
            System.out.println("press 1 to add user");
            System.out.println("press 2 to add book");
            System.out.println("press 3 to rent book");
            System.out.println("press 4 to return book");
            System.out.println("press 5 to reserve book");
            System.out.println("type EXIT to leave");

            System.out.print("Enter command: ");
            userInput = scan.nextLine().trim();
            System.out.println();

            switch (userInput.toUpperCase()) {
                case "1": {
                    int userID = readInt("Enter userID: ");
                    if (users.containsKey(userID)) {
                        System.out.println("A user with that ID already exists.");
                        break;
                    }
                    System.out.print("Enter name: ");
                    String name = scan.nextLine().trim();
                    users.put(userID, new User(userID, name));
                    System.out.println("Added user " + name);
                    break;
                }
                case "2": {
                    int itemID = readInt("Enter itemID: ");
                    if (items.containsKey(itemID)) {
                        System.out.println("An item with that ID already exists.");
                        break;
                    }
                    System.out.print("Enter title: ");
                    String title = scan.nextLine().trim();
                    items.put(itemID, new Item(itemID, title));
                    System.out.println("Added book " + title);
                    break;
                }
                case "3": {
                    User user = users.get(readInt("Enter userID: "));
                    Item item = items.get(readInt("Enter itemID: "));
                    if (user == null || item == null) {
                        System.out.println("Unknown user or item.");
                        break;
                    }
                    System.out.println(user.getName() + " rents " + item.getTitle() + ": "
                            + controller.rentItem(user, item));
                    break;
                }
                case "4": {
                    User user = users.get(readInt("Enter userID: "));
                    Item item = items.get(readInt("Enter itemID: "));
                    if (user == null || item == null) {
                        System.out.println("Unknown user or item.");
                        break;
                    }
                    System.out.println(user.getName() + " returns " + item.getTitle() + ": "
                            + controller.returnItem(user, item));
                    break;
                }
                case "5": {
                    User user = users.get(readInt("Enter userID: "));
                    Item item = items.get(readInt("Enter itemID: "));
                    if (user == null || item == null) {
                        System.out.println("Unknown user or item.");
                        break;
                    }
                    System.out.println(user.getName() + " reserves " + item.getTitle() + ": "
                            + controller.reserveItem(user, item));
                    break;
                }
                case "EXIT":
                    break;
                default:
                    System.out.println("Invalid command.");
                    break;
            }
        }
    }

    /** Prompts until the user types a whole number. */
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scan.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
