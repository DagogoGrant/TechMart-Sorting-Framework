package com.techmart.model;

/**
 * Represents a Product in the inventory system.
 * This class holds details about a specific product, such as its ID, name,
 * category, price, and available stock.
 */
public class Product {

    // Unique identifier for the product
    private int productId;

    // The name of the product
    private String productName;

    // The category the product belongs to (e.g., Electronics, Clothing)
    private String category;

    // The price of a single unit of the product
    private double price;

    // The number of units currently available in stock
    private int stockQuantity;

    /**
     * Constructs a new Product instance with the given details.
     *
     * @param productId     The unique ID of the product.
     * @param productName   The name of the product.
     * @param category      The product's category.
     * @param price         The price of the product.
     * @param stockQuantity The quantity of this product in stock.
     */
    public Product(int productId, String productName, String category, double price, int stockQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    /**
     * Gets the product's unique ID.
     *
     * @return the product ID.
     */
    public int getProductId() {
        return productId;
    }

    /**
     * Gets the name of the product.
     *
     * @return the product name.
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Gets the product's category.
     *
     * @return the product category.
     */
    public String getCategory() {
        return category;
    }

    /**
     * Gets the price of the product.
     *
     * @return the product price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Gets the currently available stock quantity of the product.
     *
     * @return the stock quantity.
     */
    public int getStockQuantity() {
        return stockQuantity;
    }

    /**
     * Returns a string representation of the Product,
     * useful for debugging or logging the product's state.
     *
     * @return a string containing all the product details.
     */
    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", stockQuantity=" + stockQuantity +
                '}';
    }
}
