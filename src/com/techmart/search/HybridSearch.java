package com.techmart.search;

import com.techmart.model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * HybridSearch class utilizing both array storage and HashMap indices
 * for optimized product retrieval and insertion.
 */
public class HybridSearch {

    // Step 8A: Create Map to index products by name
    private Map<String, List<Product>> nameIndex;

    /**
     * Initializes the HybridSearch with an empty name index.
     */
    public HybridSearch() {
        this.nameIndex = new HashMap<>();
    }

    /**
     * Step 8B: Build Index
     * Populates the map with products keyed by their names.
     *
     * @param products The array of products to index.
     */
    public void buildIndex(Product[] products) {
        nameIndex.clear(); // Reset index before building
        for (Product product : products) {
            if (product != null) {
                String name = product.getProductName();
                // If name not in map -> create list
                if (!nameIndex.containsKey(name)) {
                    nameIndex.put(name, new ArrayList<>());
                }
                // Add product to the list
                nameIndex.get(name).add(product);
            }
        }
    }

    /**
     * Step 8C: Fast Name Search
     * Retrieves a list of products that match the given name.
     * // Name search improved from O(n) -> O(1)
     *
     * @param name The product name to search for.
     * @return A list of matching Product objects, or null if no match is found.
     */
    public List<Product> searchByNameFast(String name) {
        // Just return map.get(name)
        return nameIndex.get(name);
    }

    /**
     * Step 8D: Add Product
     * Inserts a new product into the sorted array while maintaining order,
     * and updates the name index.
     * Note: Since Java arrays are fixed size, this returns a new larger array.
     * 
     * @param products   The current sorted array of products.
     * @param newProduct The new product to add.
     * @return A new array containing the inserted product.
     */
    public Product[] addProduct(Product[] products, Product newProduct) {
        // Create a new array that is 1 element larger
        Product[] newArray = new Product[products.length + 1];

        int insertPos = 0;

        // Find position (by ID) and copy smaller elements
        while (insertPos < products.length && products[insertPos] != null &&
                products[insertPos].getProductId() < newProduct.getProductId()) {
            newArray[insertPos] = products[insertPos];
            insertPos++;
        }

        // Insert the new product at the correct sorted position
        newArray[insertPos] = newProduct;

        // Shift remaining array elements
        for (int i = insertPos; i < products.length; i++) {
            newArray[i + 1] = products[i];
        }

        // Update map
        String name = newProduct.getProductName();
        if (!nameIndex.containsKey(name)) {
            nameIndex.put(name, new ArrayList<>());
        }
        nameIndex.get(name).add(newProduct);

        return newArray;
    }
}
