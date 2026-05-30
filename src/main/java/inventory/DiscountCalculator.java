package inventory;

/**
 * Strategy pattern implementation for calculating different types of discounts.
 * TODO: Implement the Strategy pattern with multiple discount algorithms.
 *
 * Requirements:
 * - Student discount: 10% off books only
 * - Bulk discount: 15% off when buying 5+ items
 * - No discount option
 * - Return discount amount and description
 */
public class DiscountCalculator {

    /**
     * Inner class to hold discount calculation results.
     * TODO: Implement this class with discount amount and description.
     */
    public static class DiscountResult {
        // TODO: Implement DiscountResult class
        private double discountAmount;
        private String description;

        // TODO: Add constructor
        public DiscountResult(double discountAmount, String description) {
            this.discountAmount=discountAmount;
            this.description=description;
        }

        // TODO: Add getter methods
        public double getDiscountAmount() {
            return discountAmount;
        }
        public String getDescription() {
            return description;
        }
    }

    /**
     * TODO: Implement strategy method for calculating discounts
     * @param product - the product being purchased
     * @param quantity - quantity being purchased
     * @param discountType - type of discount to apply (STUDENT, BULK, NONE)
     * @return DiscountResult with amount and description
     */
    public static DiscountResult calculateDiscount(Product product, int quantity, String discountType) {
        // TODO: Implement discount calculation logic

        // Initialize variables
        double discountAmount = 0.0;
        String description = "No discount applied";

        switch (discountType.toUpperCase()) {
            case "STUDENT":
                if ("BOOK".equals(product.getType())) {
                    discountAmount = product.getPrice() * quantity * 0.10;
                    description = "Student discount: 10% off books";
                } else {
                    description = "Student discount only applies to books";
                }
                break;
            case "BULK":
                if (quantity >= 5) {
                    discountAmount = product.getPrice() * quantity * 0.15;
                    description = "Bulk discount: 15% off for 5+ items";
                } else {
                    description = "Bulk discount requires 5+ items";
                }
                break;
            case "NONE":
            default:
                break;
        }

        return new DiscountResult(discountAmount, description);

    }

    // TODO: Optional - Add helper methods
    // private static boolean isEligibleForStudentDiscount(Product product) { }
    // private static boolean isEligibleForBulkDiscount(int quantity) { }
}