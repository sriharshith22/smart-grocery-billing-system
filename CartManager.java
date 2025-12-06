/**
 * Interface for shopping cart operations.
 * Defines contract for cart management.
 */
public interface CartManager {
    /**
     * Add a product to the cart.
     * @param product the product to add
     */
    void addItem(Product product);
    /**
     * Remove a product from the cart by index.
     * @param index the index of the item to remove
     */
    void removeItem(int index);
    /**
     * Calculate the total price of all items in cart.
     * @return total price
    */
    double calculateTotal();
    /**
     * Get the current number of items in cart.
     * @return cart size
     */
    int getCartSize();
    /**
     * Get a product from the cart by index.
     * @param index the index of the product
     * @return the product at index, or null if invalid
     */
    Product getItem(int index);
}
