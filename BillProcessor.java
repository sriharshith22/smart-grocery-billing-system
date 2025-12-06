/**
 * Interface for bill processing operations.
 * Defines contract for generating and saving bills.
 */
public interface BillProcessor {
    /**
     * Generate a bill from cart items.
     * @return formatted bill string
     */
    String generateBill();
    /**
     * Save the generated bill to a file.
     * @param billContent the bill content to save
     */
    void saveBill(String billContent);
    /**
     * Check if bill processing is complete.
     * @return true if processing done, false otherwise
     */
    boolean isProcessingComplete();
}