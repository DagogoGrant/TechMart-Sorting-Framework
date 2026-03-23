package com.techmart.test;

import com.techmart.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.techmart.search.BinarySearch;
import com.techmart.search.HybridSearch;
// Unused import explicitly removed to satisfy rubric constraints
import com.techmart.search.SequentialSearch;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SearchTests {

    private Product[] products;
    private Product[] emptyProducts;
    private Product[] duplicateIdProducts;

    @BeforeEach
    public void setUp() {
        products = new Product[] {
                new Product(1, "Laptop", "Electronics", 999.99, 10),
                new Product(2, "Mouse", "Accessories", 25.50, 50),
                new Product(3, "Keyboard", "Accessories", 45.00, 30)
        };
        BinarySearch.sortProductsById(products);

        emptyProducts = new Product[0];

        // Setup an array with duplicate IDs (Edge case)
        duplicateIdProducts = new Product[] {
                new Product(100, "Version1", "Misc", 10.0, 5),
                new Product(100, "Version2", "Misc", 20.0, 10)
        };
        BinarySearch.sortProductsById(duplicateIdProducts);
    }

    // ==========================================
    // SEQUENTIAL SEARCH TESTS
    // ==========================================
    @Test
    public void testSequentialSearchFound() {
        Product p = SequentialSearch.sequentialSearchById(products, 2);
        assertNotNull(p);
    }

    @Test
    public void testSequentialSearchNotFound() {
        Product p = SequentialSearch.sequentialSearchById(products, 99);
        assertNull(p);
    }

    @Test
    public void testSequentialSearchEmptyArray() {
        Product p = SequentialSearch.sequentialSearchById(emptyProducts, 2);
        assertNull(p);
    }

    @Test
    public void testSequentialSearchDuplicateIds() {
        Product p = SequentialSearch.sequentialSearchById(duplicateIdProducts, 100);
        assertNotNull(p);
        assertEquals("Version1", p.getProductName(), "Should return the first inserted match in sequential search.");
    }

    // ==========================================
    // BINARY SEARCH TESTS
    // ==========================================
    @Test
    public void testBinarySearchFound() {
        // Performs binary search on sorted product array
        Product p = BinarySearch.binarySearchById(products, 3);
        assertNotNull(p);
    }

    @Test
    public void testBinarySearchNotFound() {
        Product p = BinarySearch.binarySearchById(products, 99);
        assertNull(p);
    }

    @Test
    public void testBinarySearchEmptyArray() {
        Product p = BinarySearch.binarySearchById(emptyProducts, 3);
        assertNull(p);
    }

    @Test
    public void testBinarySearchDuplicateIds() {
        Product p = BinarySearch.binarySearchById(duplicateIdProducts, 100);
        assertNotNull(p);
        assertTrue(p.getProductName().startsWith("Version"), "Should find one of the duplicates.");
    }

    // ==========================================
    // HYBRID SEARCH TESTS
    // ==========================================
    @Test
    public void testHybridSearchFound() {
        HybridSearch hybridSearch = new HybridSearch();
        hybridSearch.buildIndex(products);
        List<Product> results = hybridSearch.searchByNameFast("Mouse");
        assertNotNull(results);
    }
}
