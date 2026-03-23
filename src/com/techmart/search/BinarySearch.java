package com.techmart.search;

import com.techmart.model.Product;
import java.util.Arrays;
import java.util.Comparator;

/**
 * Utility class to perform sorting and binary search on Product arrays.
 */
public class BinarySearch {

    /**
     * Sorts the given array of products by their product ID in ascending order.
     * Uses Java's built-in Arrays.sort for efficiency and simplicity.
     *
     * @param products The array of products to be sorted.
     */
    public static void sortProductsById(Product[] products) {
        // Sort the array using a custom comparator that compares product IDs
        Arrays.sort(products, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                // Return comparison of IDs
                return Integer.compare(p1.getProductId(), p2.getProductId());
            }
        });

        // Lambda equivalent (if preferred):
        // Arrays.sort(products, Comparator.comparingInt(Product::getProductId));
    }

    /**
     * Performs a binary search on a sorted array of products to find a product by
     * its ID.
     * Note: the array MUST be sorted by product ID before calling this method.
     *
     * @param products The sorted array of products.
     * @param targetId The product ID to search for.
     * @return The matching Product object, or null if not found.
     */
    public static Product binarySearchById(Product[] products, int targetId) {
        int left = 0;
        int right = products.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midId = products[mid].getProductId();

            if (midId == targetId) {
                // Product found
                return products[mid];
            } else if (midId < targetId) {
                // Target is in the right half
                left = mid + 1;
            } else {
                // Target is in the left half
                right = mid - 1;
            }
        }

        // Product not found
        return null;
    }
}
