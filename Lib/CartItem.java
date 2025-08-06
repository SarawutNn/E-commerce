package Lib;

public class CartItem {
    private final Product product;
    private int quantity;
    

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        checkRep();
    }

    private void checkRep() {
        if (product == null) {
            throw new RuntimeException("RI violated : Product must not be null.");
        }
        if (quantity <= 0) {
            throw new RuntimeException("RI violated : Quantity must be greater than 0.");
        }
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new RuntimeException("Amount must be greater than 0.");
        }
        this.quantity += amount;
        checkRep();
    }
}