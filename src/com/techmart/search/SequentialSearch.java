package com.techmart.search;

import com.techmart.model.Product;

/**
 * Utility class providing sequential search implementation.
 */
public class SequentialSearch {

    /**
     * Performs a sequential (linear) search on an array of products to find a
     * product by its ID.
     *
     * @param products The array of products to search through.
     * @param targetId The product ID we are looking for.
     * @return The Product object if found; null otherwise.
     */
    public static Product sequentialSearchById(Product[] products, int targetId) {
        // Iterate through each product in the array
        for (Product product : products) {
            // Check if the current product's ID matches the target ID
            if (product != null && product.getProductId() == targetId) {
                // Return the matching product
                return product;
            }
        }

        // Return null if the loop completes without finding a match
        return null;
    }
}
