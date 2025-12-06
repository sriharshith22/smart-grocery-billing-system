/**
 * Shopping cart implementation.
 * Manages products, calculates totals, and provides cart operations.
 */
public class ShoppingCart implements CartManager {
    private Product[] items;
    private int size;
    private double discount;

    public ShoppingCart() {
        items = new Product[100];
        size = 0;  
        discount = 0.0;
    }
    @Override
    public void addItem(Product product) {
        if (size < items.length) {
            items[size++] = product;
        } else {
            System.out.println("Cart is full.");
        }
    }

    @Override
    public void removeItem(int index) {
        if (index >= 0 && index < size) {
            for (int i = index; i < size - 1; i++) {
                items[i] = items[i + 1];
            }
            items[--size] = null;
        } else {
            System.out.println("Invalid index.");
        }
    }

    @Override
    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < size; i++) {
            total += items[i].getPrice() * items[i].getQuantity();
        }
        return total - discount;
    }

    public void setDiscount(double discount) {
        if (discount < 0) throw new IllegalArgumentException("Discount cannot be negative.");
        this.discount = discount;
    }

    @Override
    public int getCartSize() { return size; }

    @Override
    public Product getItem(int i) { return (i >= 0 && i < size) ? items[i] : null; }
}