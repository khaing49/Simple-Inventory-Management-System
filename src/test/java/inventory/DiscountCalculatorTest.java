package inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for DiscountCalculator class.
 * TODO: Write comprehensive tests for Strategy pattern implementation.
 */
class DiscountCalculatorTest {

    // TODO: Declare test products
     private Product book;
     private Product electronics;

    /**
     * TODO: Set up test data before each test
     */
    @BeforeEach
    void setUp() {
        // TODO: Create test products using ProductFactory
         book = ProductFactory.createProduct("B001", "Test Book", "BOOK", 20.0, 10);
         electronics = ProductFactory.createProduct("E001", "Test Electronics", "ELECTRONICS", 100.0, 10);
    }

    /**
     * TODO: Test student discount on books
     */
    @Test
    void testStudentDiscountOnBooks() {
        // TODO: Calculate student discount for book
        // Verify 10% discount is applied
        // Check description message
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 10, "STUDENT");
        assertEquals(20.0, result.getDiscountAmount(),0.01);
        assertEquals("Student discount: 10% off books", result.getDescription());

    }

    /**
     * TODO: Test student discount on electronics (should not apply)
     */
    @Test
    void testStudentDiscountOnElectronics() {
        // TODO: Calculate student discount for electronics
        // Verify no discount is applied
        // Check description explains why
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(electronics, 10, "STUDENT");
        assertEquals("Student discount only applies to books", result.getDescription());

    }

    /**
     * TODO: Test bulk discount when quantity >= 5
     */
    @Test
    void testBulkDiscountValid() {
        // TODO: Calculate bulk discount with quantity = 5 or more
        // Verify 15% discount is applied
        // Test with both books and electronics
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 10, "BULK");
        assertEquals(30.0, result.getDiscountAmount(),0.01);
        assertEquals("Bulk discount: 15% off for 5+ items", result.getDescription());
        DiscountCalculator.DiscountResult electronicResult =
                DiscountCalculator.calculateDiscount(electronics, 10, "BULK");
        assertEquals(150.0, electronicResult.getDiscountAmount(),0.01);
        assertEquals("Bulk discount: 15% off for 5+ items", electronicResult.getDescription());

    }

    /**
     * TODO: Test bulk discount when quantity < 5
     */
    @Test
    void testBulkDiscountInvalid() {
        // TODO: Calculate bulk discount with quantity < 5
        // Verify no discount is applied
        // Check description explains requirement
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 3, "BULK");
        assertEquals("Bulk discount requires 5+ items", result.getDescription());

    }

    /**
     * TODO: Test no discount option
     */
    @Test
    void testNoDiscount() {
        // TODO: Calculate with "NONE" discount type
        // Verify discount amount is 0
        // Check appropriate description
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 3, "NONE");
        assertEquals(0.0, result.getDiscountAmount(),0.01);
    }

    /**
     * TODO: Test boundary conditions
     */
    @Test
    void testBoundaryConditions() {
        // TODO: Test bulk discount with exactly 5 items
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 5, "BULK");
        assertEquals(15.0, result.getDiscountAmount(),0.01);
        assertEquals("Bulk discount: 15% off for 5+ items", result.getDescription());

        // TODO: Test with quantity = 1
        DiscountCalculator.DiscountResult testOneResult =
                DiscountCalculator.calculateDiscount(book, 1, "BULK");
        assertEquals("Bulk discount requires 5+ items", testOneResult .getDescription());

        // TODO: Test with large quantities
        DiscountCalculator.DiscountResult tsetLargerResult =
                DiscountCalculator.calculateDiscount(book, 20, "BULK");
        assertEquals(60.0, tsetLargerResult.getDiscountAmount(),0.01);
        assertEquals("Bulk discount: 15% off for 5+ items", tsetLargerResult.getDescription());
    }

    /**
     * TODO: Test discount calculation accuracy
     */
    @Test
    void testDiscountCalculationAccuracy() {
        // TODO: Verify exact discount amounts
        // Example: $20 book, qty 2, student discount = $4.00
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 2, "STUDENT");
        assertEquals(4.0, result.getDiscountAmount(),0.01);
        assertEquals("Student discount: 10% off books", result.getDescription());

        // Example: $100 electronics, qty 5, bulk discount = $75.00
        DiscountCalculator.DiscountResult electronicResult =
                DiscountCalculator.calculateDiscount(electronics, 5, "BULK");
        assertEquals(75.0, electronicResult.getDiscountAmount(),0.01);
        assertEquals("Bulk discount: 15% off for 5+ items", electronicResult.getDescription());

    }

    // TODO: Add more tests as needed
    // - Test case sensitivity of discount types
    // - Test invalid discount types
    // - Test with zero quantities
}