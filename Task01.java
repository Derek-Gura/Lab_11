import java.util.ArrayList;
import java.util.Scanner;

public class Task01 {

    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner console = new Scanner(System.in);

    public static void main(String[] args) {
        String choice;

        // Main loop
        do {
            displayMenu();
            choice = SafeInput.getRegExString(console, "Enter your choice: ", "[AaDdIiPpQq]");

            switch (choice.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(console, "Are you sure you want to quit?")) {
                        System.out.println("Goodbye!");
                        return;
                    }
                    break;
            }
        } while (true);
    }

    // Display the menu and current list
    private static void displayMenu() {
        System.out.println("\nCurrent List:");
        printList();
        System.out.println("\nMenu Options:");
        System.out.println("A - Add an item");
        System.out.println("D - Delete an item");
        System.out.println("I - Insert an item");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit");
    }

    // Print the list numbered
    private static void printList() {
        if (list.isEmpty()) {
            System.out.println("[The list is empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ": " + list.get(i));
            }
        }
    }

    // Add an item at the end
    private static void addItem() {
        String item = SafeInput.getNonZeroLengthString(console, "Enter the item to add: ");
        list.add(item);
        System.out.println("Item added.");
    }

    // Delete an item by number
    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }
        int itemNum = SafeInput.getRangedInt(console, "Enter the number of the item to delete: ", 1, list.size());
        String removed = list.remove(itemNum - 1);
        System.out.println("Removed: " + removed);
    }

    // Insert an item at a specific location
    private static void insertItem() {
        String item = SafeInput.getNonZeroLengthString(console, "Enter the item to insert: ");
        int position = SafeInput.getRangedInt(console, "Enter the position to insert at: ", 1, list.size() + 1);
        list.add(position - 1, item);
        System.out.println("Item inserted.");
    }
}