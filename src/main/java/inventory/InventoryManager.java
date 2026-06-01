package inventory;

import java.util.*;

/**
 * Main business logic class that manages inventory operations.
 * TODO: Implement inventory management using Factory and Strategy patterns.
 *
 * Requirements:
 * - Use ProductFactory for creating products
 * - Use DiscountCalculator for sales with discounts
 * - Maintain product collection
 * - Provide inventory operations and statistics
 */
public class InventoryManager {

    // TODO: Declare collection to store products
    private Map<String, Product> products;

    /**
     * TODO: Implement constructor
     */
    public InventoryManager() {
        this.products = new HashMap<>();
    }


    public void addProduct(String id, String name, String type, double price, int quantity) {
        try {
            Product product = ProductFactory.createProduct(id, name, type, price, quantity);
            products.put(id, product);
            System.out.println("Product added successfully: " + product);
        } catch (IllegalArgumentException e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }

    /**
     * TODO: Sell product with discount using Strategy pattern
     * @param id - product identifier
     * @param quantity - quantity to sell
     * @param discountType - type of discount to apply
     */
    public void sellProduct(String id, int quantity, String discountType) {
        // TODO: Implement sales logic
        // 1. Find product by ID
        Product product=products.get(id);

        // 2. Validate stock availability
        if (product == null) {
            System.out.println("Product not found: " + id);
            return;
        }
        if (!product.isInStock() || product.getQuantity() < quantity) {
            System.out.println("Insufficient stock for product: " + id);
            return;
        }
        // 3. Calculate discount using DiscountCalculator
        DiscountCalculator.DiscountResult discount =
                DiscountCalculator.calculateDiscount(product, quantity, discountType);
        // 4. Calculate total price and final price
        double totalPrice = product.getPrice() * quantity;
        double finalPrice = totalPrice - discount.getDiscountAmount();
        // 5. Update product quantity
        product.sell(quantity);
        // 6. Display sale information
        System.out.printf("Sale completed:%n");
        System.out.printf("Product: %s%n", product.getName());
        System.out.printf("Quantity: %d%n", quantity);
        System.out.printf("Original Price: $%.2f%n", totalPrice);
        System.out.printf("Discount: $%.2f (%s)%n", discount.getDiscountAmount(), discount.getDescription());
        System.out.printf("Final Price: $%.2f%n", finalPrice);

    }

    /**
     * TODO: Add stock to existing product
     * @param id - product identifier
     * @param quantity - quantity to add
     */
    public void addStock(String id, int quantity) {
        // TODO: Implement stock addition
        Product product=products.get(id);
        product.addStock(quantity);
        System.out.println("Stock added successfully.");
    }

    /**
     * TODO: Display all products in inventory
     */
    public void viewInventory() {
        // TODO: Implement inventory display
        // Check if inventory is empty
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        // Display all products with formatting
        System.out.println("===== Inventory =====");
        for (Product product : products.values()) {
            System.out.println(product);
        }
    }

    /**
     * TODO: Calculate total inventory value
     * @return total value of all products
     */
    public double getInventoryValue() {
        // TODO: Calculate total value
        // Iterate through products and sum (price * quantity)
        Double sum=0.0;
        for (Product product : products.values()){
            sum= sum + (product.getPrice() * product.getQuantity()) ;
        }
        return sum; // Placeholder
    }

    /**
     * TODO: Get products with low stock
     * @param threshold - minimum stock level
     * @return list of products below threshold
     */
    public List<Product> getLowStockProducts(int threshold) {
        // TODO: Implement low stock detection
        // Filter products with quantity <= threshold

        List<Product> lowStockProducts = new ArrayList<>();
        for (Product product : products.values()){
            if (product.getQuantity() <= threshold){
                lowStockProducts.add(product);
            }
        }
        return lowStockProducts; // Placeholder
    }

    /**
     * TODO: Display inventory statistics
     */
    public void viewStatistics() {
        // TODO: Implement statistics display
        // Show total products count
        // Show total inventory value
        // Show low stock alerts (threshold = 5)

        System.out.println("===== Inventory Statistics =====");

        System.out.println("Total Products: " + products.size());

        System.out.printf("Total Inventory Value: $%.2f%n",
                getInventoryValue());

        List<Product> lowStockProducts = getLowStockProducts(5);

        System.out.println("Low Stock Products: "
                + lowStockProducts.size());

        if (!lowStockProducts.isEmpty()) {
            System.out.println("=== Low Stock Alerts ===");

            for (Product product : lowStockProducts) {
                System.out.println(product);
            }
        }

    }

    public Product getProduct(String id) {
        return products.get(id);
    }

    // TODO: Optional helper methods
    // private boolean productExists(String id) { }
    // private void displaySalesSummary(Product product, int quantity, double originalPrice, double finalPrice, String discountInfo) { }
}