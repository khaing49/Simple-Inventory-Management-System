package inventory;

/**
 * Factory class for creating Product objects with business rules.
 * TODO: Implement the Factory pattern with product type validation and pricing rules.
 *
 * Requirements:
 * - Constants for product types
 * - Business rules: Books minimum $5, Electronics minimum $10
 * - Static factory method for product creation
 * - Exception handling for invalid inputs
 */
public class ProductFactory {

    // TODO: Define product type constants
    public static final String BOOK_TYPE = "BOOK";
    public static final String ELECTRONICS_TYPE = "ELECTRONICS";

    public static Product createProduct(String id, String name, String type, double price, int quantity) {
        // TODO: Implement factory logic
        if (!BOOK_TYPE.equals(type) && !ELECTRONICS_TYPE.equals(type)) {
            throw new IllegalArgumentException("Invalid product type: " + type);
        }
        if (BOOK_TYPE.equals(type) && price < 5.0) {
            throw new IllegalArgumentException("Books must have minimum price of $5.00");
        }
        if(ELECTRONICS_TYPE.equals(type) && price < 10.00){
            throw new IllegalArgumentException("Electronics must have minimum price of $10.00");
        }
        return new Product(id, name, type, price, quantity);
    }

    // TODO: Optional - Add helper methods for validation
    // private static boolean isValidProductType(String type) { }
    // private static void validateBusinessRules(String type, double price) { }
}