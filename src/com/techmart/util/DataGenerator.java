package com.techmart.util;

import com.techmart.model.Product;
import java.util.Random;

/**
 * Utility class to generate random product data for testing or simulation.
 */
public class DataGenerator {

    // A list of sample categories to assign products randomly
    private static final String[] CATEGORIES = {
            "Electronics", "Clothing", "Home & Garden", "Sports", "Toys", "Books", "Groceries"
    };

    /**
     * Generates an array of randomly created Product objects.
     *
     * @param n the number of products to generate.
     * @return an array of size n containing random Product objects.
     */
    public static Product[] generateProducts(int n) {
        Product[] products = new Product[n];
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            // Generate random ID between 1 and 200,000
            int id = random.nextInt(200000) + 1;

            // Generate a systematic name based on the current loop index
            String name = "Product" + i;

            // Pick a random category from the predefined array
            String category = CATEGORIES[random.nextInt(CATEGORIES.length)];

            // Generate a random price between $5.00 and $1005.00
            double price = 5.0 + (random.nextDouble() * 1000.0);
            // Round it to 2 decimal places purely for aesthetics
            price = Math.round(price * 100.0) / 100.0;

            // Generate a random stock quantity between 0 and 500
            int stockQuantity = random.nextInt(501);

            // Create and store the generated product in the array
            products[i] = new Product(id, name, category, price, stockQuantity);
        }

        return products;
    }
}
