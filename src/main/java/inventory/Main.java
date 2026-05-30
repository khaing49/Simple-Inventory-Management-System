package inventory;

import java.util.Scanner;

/**
 * Main class providing command-line interface for the inventory system.
 * TODO: Implement a complete menu-driven CLI application.
 *
 * Requirements:
 * - Menu with 6 options: Add, View, Sell, Stock, Statistics, Exit
 * - Input validation and error handling
 * - Sample data for testing
 * - User-friendly interface
 */
public class Main {

    // TODO: Declare class-level variables
    private static InventoryManager manager;
    private static Scanner scanner;

    /**
     * TODO: Implement main method
     */
    public static void main(String[] args) {
        // TODO: Initialize manager and scanner
        scanner = new Scanner(System.in);
        manager = new InventoryManager();

        // Load sample data
        // Start main application loop

        System.out.println("Welcome to Inventory Management System!");


        loadSampleData();

        // TODO: Implement main loop
        boolean running = true;

        while (running) {
            showMenu();
            int choice = getChoice();

            if (choice == 6) {
                running = false;
            } else {
                handleChoice(choice);
            }
        }

        System.out.println("Goodbye!");
    }

    /**
     * TODO: Load sample data for testing
     */
    private static void loadSampleData() {
        // TODO: Add sample products for testing
        // Example: Books and Electronics with different prices
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 10);
        manager.addProduct("B002", "Design Patterns", "BOOK", 35.50, 8);
        manager.addProduct("E001", "Laptop", "ELECTRONICS", 999.99, 5);
        manager.addProduct("E002", "Mouse", "ELECTRONICS", 25.99, 15);
    }

    /**
     * TODO: Display main menu options
     */
    private static void showMenu() {
        // TODO: Display formatted menu
        // 1. Add Product
        // 2. View Inventory
        // 3. Sell Product
        // 4. Add Stock
        // 5. View Statistics
        // 6. Exit

            System.out.println("=== MAIN MENU ===");
            System.out.println("1. Add Product");
            System.out.println("2. View Inventory");
            System.out.println("3. Sell Product");
            System.out.println("4. Add Stock");
            System.out.println("5. View Statistics");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

    }

    /**
     * TODO: Get user choice with input validation
     * @return user's menu choice
     */

    private static int getChoice() {
        // TODO: Implement input validation
        // Handle invalid input gracefully
        // Return valid choice between 1-6
            while (true) {

                System.out.print("Enter your choice (1-6): ");

                if (scanner.hasNextInt()) {

                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    if (choice >= 1 && choice <= 6) {
                        return choice;
                    }

                    System.out.println("Please enter a number between 1 and 6.");
                } else {

                    System.out.println("Invalid input. Please enter a number.");
                    scanner.nextLine();
                }
            }
    }

    /**
     * TODO: Handle user menu choice
     * @param choice - user's selected option
     */
    private static void handleChoice(int choice) {
        // TODO: Implement switch statement for menu options

        switch (choice) {
            case 1:
                addProduct();
                break;
            case 2:
                manager.viewInventory();
                break;
            case 3:
                sellProduct();
                break;
            case 4:
                addStock();
                break;
            case 5:
                manager.viewStatistics();
                break;
            case 6:
                System.out.println("Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    /**
     * TODO: Handle adding new product
     */
    private static void addProduct() {
        // TODO: Get product details from user input
        // Prompt for: id, name, type, price, quantity
        // Call manager.addProduct() with inputs
        System.out.print("Enter Product ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Product Type (BOOK/ELECTRONICS): ");
        String type = scanner.nextLine().toUpperCase();

        System.out.print("Enter Price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // consume newline

        manager.addProduct(id, name, type, price, quantity);

        System.out.println("Product added successfully.");

    }

    /**
     * TODO: Handle selling product
     */
    private static void sellProduct() {
        // TODO: Get sale details from user input
        // Prompt for: product ID, quantity, discount type
        // Call manager.sellProduct() with inputs
        System.out.print("Enter Product ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter the discount type");
        String discountType=scanner.nextLine();
        manager.sellProduct(id,quantity,discountType);
    }

    /**
     * TODO: Handle adding stock
     */
    private static void addStock() {
        // TODO: Get stock details from user input
        // Prompt for: product ID, quantity to add
        // Call manager.addStock() with inputs
        System.out.print("Enter Product ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();
        manager.addStock(id,quantity);
    }

    // TODO: Add helper methods for input validation
    // private static String getStringInput(String prompt) { }
    // private static int getIntInput(String prompt) { }
    // private static double getDoubleInput(String prompt) { }
}