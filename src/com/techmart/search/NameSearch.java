package com.techmart.search;

import com.techmart.model.Product;

/**
 * Utility class providing a search by name functionality.
 */
public class NameSearch {

    /**
     * Searches for a product by its name using a sequential (linear) search.
     * Uses case-insensitive comparison for better user experience.
     *
     * @param products   The array of products to search through.
     * @param targetName The name of the product we are looking for.
     * @return The Product object if found; null otherwise.
     */
    public static Product searchByName(Product[] products, String targetName) {
        // Iterate through each product in the array
        for (Product product : products) {
            // Check if the current product's name matches the target name loosely (ignores
            // case)
            if (product != null && product.getProductName() != null &&
                    product.getProductName().equalsIgnoreCase(targetName)) {
                // Return the matching product
                return product;
            }
        }

        // Return null if the loop completes without finding a match
        return null;
    }
}
