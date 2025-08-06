package Lib;

public final class Product {
    private final String productId;
    private final String productName;
    private final double price;

    public Product(String productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        checkRep();
    }

    private void checkRep() {
        if (productId == null || productId.isBlank()) {
            throw new RuntimeException("RI violated : Product ID must not be null or blank.");
        }
        if (productName == null || productName.isBlank()) {
            throw new RuntimeException("RI violated : Product name must not be null or blank.");
        }
        if (price < 0) {
            throw new RuntimeException("RI violated : Price must not be negative.");
        }
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }
}
