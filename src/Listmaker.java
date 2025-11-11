import java.util.ArrayList;
import java.util.Scanner;

public class Listmaker {

    private static ArrayList<String> myList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean quit = false;
        String menuChoice;


        while (!quit) {
            displayList();
            displayMenu();

            menuChoice = SafeInput.getRegExString(scanner, "Enter your choice", "[AaDdIiPpQq]");

            switch (menuChoice.toUpperCase()) {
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
                    quit = quitProgram();
                    break;
            }
        }

        System.out.println("Exiting program.");
        scanner.close();
    }

    /**
     * Displays the menu options to the user
     */
    private static void displayMenu() {
        System.out.println("\nA - Add an item to the list");
        System.out.println("D - Delete an item from the list");
        System.out.println("I - Insert an item into the list");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit");
    }

    /**
     * Displays the current list
     * If the list is empty, displays a message
     */
    private static void displayList() {
        System.out.println("\nCurrent List:");
        if (myList.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            for (int i = 0; i < myList.size(); i++) {
                System.out.println((i + 1) + ". " + myList.get(i));
            }
        }
    }

    /**
     * Displays the list with numbers for user selection
     * Used when user needs to pick an item (delete or insert)
     */
    private static void displayNumberedList() {
        for (int i = 0; i < myList.size(); i++) {
            System.out.println((i + 1) + ". " + myList.get(i));
        }
    }

    /**
     * Adds an item to the end of the list
     */
    private static void addItem() {
        String newItem = SafeInput.getNonZeroLenString(scanner, "Enter the item to add");
        myList.add(newItem);
        System.out.println("Item added.");
    }

    /**
     * Deletes an item from the list
     * User specifies which item by number
     */
    private static void deleteItem() {
        if (myList.isEmpty()) {
            System.out.println("The list is empty. Nothing to delete.");
            return;
        }

        displayNumberedList();
        int itemNumber = SafeInput.getRangedInt(scanner, "Enter the number of the item to delete", 1, myList.size());

        // Convert from 1-based display number to 0-based index
        myList.remove(itemNumber - 1);
        System.out.println("Item deleted.");
    }

    /**
     * Inserts an item at a specific position in the list
     * User specifies the position
     */
    private static void insertItem() {
        if (myList.isEmpty()) {
            System.out.println("List is empty. Adding item to the list.");
            addItem();
            return;
        }

        displayNumberedList();
        int position = SafeInput.getRangedInt(scanner, "Enter the position to insert at", 1, myList.size() + 1);
        String newItem = SafeInput.getNonZeroLenString(scanner, "Enter the item to insert");

        // Convert from 1-based display number to 0-based index
        myList.add(position - 1, newItem);
        System.out.println("Item inserted.");
    }

    /**
     * Prints/displays the current list
     * This is somewhat redundant since we display before each menu
     */
    private static void printList() {
        System.out.println("\nCurrent List:");
        if (myList.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            for (int i = 0; i < myList.size(); i++) {
                System.out.println((i + 1) + ". " + myList.get(i));
            }
        }
    }

    /**
     * Handles the quit command
     * Confirms with user before quitting
     * @return true if user confirms quit, false otherwise
     */
    private static boolean quitProgram() {
        boolean confirmQuit = SafeInput.getYNConfirm(scanner, "Are you sure you want to quit?");

        if (confirmQuit) {
            return true;
        } else {
            return false;
        }
    }
}