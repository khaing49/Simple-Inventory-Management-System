package inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * Unit tests for InventoryManager class.
 * TODO: Write comprehensive tests for inventory management operations.
 */
class InventoryManagerTest {

    // TODO: Declare test instance
    private InventoryManager manager;

    /**
     * TODO: Set up fresh instance before each test
     */
    @BeforeEach
    void setUp() {
        // TODO: Create new InventoryManager instance
         manager = new InventoryManager();
    }

    /**
     * TODO: Test adding products to inventory
     */
    @Test
    void testAddProduct() {
        // TODO: Add a valid product
        // Verify it's added successfully
        // Check inventory contains the product
        manager.addProduct("B001","Java Book","BOOK",20.0,10);

        Product product = manager.getProduct("B001");

        assertNotNull(product);
        assertEquals("Java Book", product.getName());
        assertEquals("BOOK", product.getType());
    }

    /**
     * TODO: Test adding product with invalid parameters
     */
    @Test
    void testAddInvalidProduct() {
        // TODO: Try adding product with invalid price
        // Verify appropriate error handling
        // Check inventory remains unchanged

        manager.addProduct("B001", "Java Book", "BOOK", 3.0, 10);

        assertNull(manager.getProduct("B001"));

    }

    /**
     * TODO: Test selling products
     */
    @Test
    void testSellProduct() {
        // TODO: Add product to inventory
        // Sell some quantity
        // Verify quantity is reduced correctly


        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 10);

        manager.sellProduct("B001", 3, "NONE");

        Product product = manager.getProduct("B001");

        assertEquals(7, product.getQuantity());

        // Test with different discount types

        // manager.sellProduct("B001", 2, "STUDENT");

        // Product product = manager.getProduct("B001");

        //assertEquals(8, product.getQuantity());
    }

    /**
     * TODO: Test selling more than available stock
     */
    @Test
    void testSellInsufficientStock() {
        // TODO: Add product with limited stock
        // Try to sell more than available
        // Verify transaction is rejected
        // Check stock remains unchanged

        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 6);

        manager.sellProduct("B001", 10, "NONE");

        Product product = manager.getProduct("B001");

        assertEquals(6, product.getQuantity());
    }

    /**
     * TODO: Test adding stock to existing product
     */
    @Test
    void testAddStock() {
        // TODO: Add product to inventory
        // Add stock to the product
        // Verify quantity is increased correctly
        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 6);
        manager.addStock("B001",4);
        Product product = manager.getProduct("B001");
        assertEquals(10, product.getQuantity());
    }

    /**
     * TODO: Test inventory value calculation
     */
    @Test
    void testInventoryValue() {
        // TODO: Add multiple products with known values
        // Calculate expected total value
        // Verify getInventoryValue() returns correct amount
        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 6);
        manager.addProduct("E001", "Test Electronics", "ELECTRONICS", 100.0, 10);
        assertEquals(1120.0,manager.getInventoryValue());
    }

    /**
     * TODO: Test low stock detection
     */
    @Test
    void testLowStockProducts() {
        // TODO: Add products with various stock levels
        // Call getLowStockProducts() with threshold
        // Verify correct products are returned
        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 6);
        manager.addProduct("B002", "Java Spring boot Book", "BOOK", 30.0, 3);
        manager.addProduct("E001", "Test Electronics", "ELECTRONICS", 100.0, 10);
        manager.addProduct("E002", "Battery", "ELECTRONICS", 15.0, 4);

        List<Product> lowStockProducts = manager.getLowStockProducts(5);
        //test the quantity
        assertEquals(2, lowStockProducts.size());
        //test detail product
        assertTrue(
                lowStockProducts.stream()
                        .anyMatch(p -> p.getId().equals("B002"))
        );

        assertTrue(
                lowStockProducts.stream()
                        .anyMatch(p -> p.getId().equals("E002"))
        );
    }

    /**
     * TODO: Test operations on non-existent products
     */
    @Test
    void testNonExistentProduct() {
        // TODO: Try selling non-existent product
        // Try adding stock to non-existent product
        // Verify appropriate error handling
        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 6);
        manager.addProduct("B002", "Java Spring boot Book", "BOOK", 30.0, 3);
        manager.sellProduct("B003", 10, "NONE");

        Product product = manager.getProduct("B003");
        assertNull(product);
    }

    /**
     * TODO: Test complete workflow
     */
    @Test
    void testCompleteWorkflow() {
        // TODO: Test adding, selling, restocking sequence
        // Verify state changes correctly throughout
        // Test statistics are updated properly

        // Add product
        manager.addProduct(
                "B001",
                "Java Book",
                "BOOK",
                20.0,
                10
        );

        Product product = manager.getProduct("B001");

        assertNotNull(product);
        assertEquals(10, product.getQuantity());

        // Sell 3
        manager.sellProduct("B001", 3, "NONE");

        assertEquals(7, product.getQuantity());

        // Restock 5
        manager.addStock("B001", 5);

        assertEquals(12, product.getQuantity());
    }
    

    // TODO: Add more tests as needed
    // - Test edge cases (zero quantities, etc.)
    // - Test concurrent modifications
    // - Test with large inventories
}