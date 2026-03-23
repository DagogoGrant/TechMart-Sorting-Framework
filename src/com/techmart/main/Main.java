package com.techmart.main;

import com.techmart.model.Product;
import com.techmart.search.BinarySearch;
import com.techmart.search.HybridSearch;
import com.techmart.search.SequentialSearch;
import com.techmart.util.DataGenerator;
import com.techmart.sorting.Benchmark;

import java.io.File;
import java.io.PrintWriter;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static Product[] products;
    private static HybridSearch hybridSearch;
    private static boolean dataLoaded = false;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        System.out.println("=================================================");
        System.out.println("  🌟 WELCOME TO TECHMART SEARCH SYSTEM CLI 🌟  ");
        System.out.println("=================================================");
        System.out.println("This interactive TUI handles dynamic algorithmic lookups.");

        while (choice != 6) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Generate / Load Data (100,000 items)");
            System.out.println("2. Search by ID (Binary Search)");
            System.out.println("3. Search by Name (Hybrid Search)");
            System.out.println("4. Run Q1 Search Performance Benchmarks & Export");
            System.out.println("5. Run Q2 Sorting Empirical Benchmarks & Export");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    generateData();
                    break;
                case 2:
                    searchById(scanner);
                    break;
                case 3:
                    searchByName(scanner);
                    break;
                case 4:
                    runSearchBenchmarks();
                    break;
                case 5:
                    runSortingBenchmarks();
                    break;
                case 6:
                    System.out.println("Exiting TechMart System! Saving logs locally. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Select from 1 to 6.");
            }
        }
        scanner.close();
    }

    private static void generateData() {
        System.out.print("\nGenerating 100,000 randomized products... ");
        products = DataGenerator.generateProducts(100000);
        BinarySearch.sortProductsById(products); // Crucial for Binary Search precondition

        hybridSearch = new HybridSearch();
        hybridSearch.buildIndex(products); // Crucial for Fast Name Search

        dataLoaded = true;
        System.out.println("DONE!");
        System.out.println("Memory Indexing and Array Sorting completed successfully.");
    }

    private static void searchById(Scanner scanner) {
        if (!dataLoaded) {
            System.out.println("Please Load Data (Option 1) first!");
            return;
        }

        System.out.print("Enter Product ID to Search (e.g. 150): ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            long start = System.nanoTime();
            Product found = BinarySearch.binarySearchById(products, id);
            long end = System.nanoTime();

            if (found != null) {
                System.out.println("\n>> Match Found in " + ((end - start) / 1000000.0) + "ms: \n   " + found);
            } else {
                System.out.println("\n>> No product exists with ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        }
    }

    private static void searchByName(Scanner scanner) {
        if (!dataLoaded) {
            System.out.println("Please Load Data (Option 1) first!");
            return;
        }

        System.out.print("Enter Exactly Product Name (e.g. Product150): ");
        String name = scanner.nextLine().trim();

        long start = System.nanoTime();
        List<Product> matches = hybridSearch.searchByNameFast(name);
        long end = System.nanoTime();

        if (matches != null && !matches.isEmpty()) {
            System.out.println("\n>> O(1) Data Match Found in " + ((end - start) / 1000000.0) + "ms: " + matches.size()
                    + " result(s)");
            for (Product p : matches) {
                System.out.println("   - " + p);
            }
        } else {
            System.out.println("\n>> No product exists with Name '" + name + "'");
        }
    }

    private static void runSearchBenchmarks() {
        if (!dataLoaded) {
            System.out.println("Please Load Data (Option 1) first!");
            return;
        }

        System.out.println("\n[RUNNING Q1 SEARCH ALGORITHMS BENCHMARK]...");

        File resultsDir = new File("results");
        if (!resultsDir.exists()) {
            resultsDir.mkdir();
        }

        try (PrintWriter writer = new PrintWriter(new File("results/search_results.txt"))) {
            Random random = new Random();
            int bestId = products[0].getProductId();
            int avgId = products[random.nextInt(products.length)].getProductId();
            int worstId = -1; // Guaranteed miss

            StringBuilder sb = new StringBuilder();
            sb.append("========================================\n");
            sb.append("TECHMART SEARCH PERFORMANCE ANALYSIS\n");
            sb.append("========================================\n\n");

            // SEQUENTIAL SEARCH
            sb.append("SEQUENTIAL SEARCH:\n");
            long start = System.nanoTime();
            SequentialSearch.sequentialSearchById(products, bestId);
            long end = System.nanoTime();
            long seqBest = end - start;
            sb.append("Best Case: ").append(seqBest).append(" ns\n");

            start = System.nanoTime();
            SequentialSearch.sequentialSearchById(products, avgId);
            end = System.nanoTime();
            long seqAvg = end - start;
            sb.append("Average Case: ").append(seqAvg).append(" ns\n");

            start = System.nanoTime();
            SequentialSearch.sequentialSearchById(products, worstId);
            end = System.nanoTime();
            long seqWorst = end - start;
            sb.append("Worst Case: ").append(seqWorst).append(" ns\n");

            // BINARY SEARCH
            sb.append("\nBINARY SEARCH:\n");
            start = System.nanoTime();
            BinarySearch.binarySearchById(products, bestId);
            end = System.nanoTime();
            long binBest = end - start;
            sb.append("Best Case: ").append(binBest).append(" ns\n");

            start = System.nanoTime();
            BinarySearch.binarySearchById(products, avgId);
            end = System.nanoTime();
            long binAvg = end - start;
            sb.append("Average Case: ").append(binAvg).append(" ns\n");

            start = System.nanoTime();
            BinarySearch.binarySearchById(products, worstId);
            end = System.nanoTime();
            long binWorst = end - start;
            sb.append("Worst Case: ").append(binWorst).append(" ns\n");

            long improvement = seqAvg / (binAvg == 0 ? 1 : binAvg);
            sb.append("\nIMPROVEMENT: ~").append(improvement).append("x faster\n");

            // HYBRID SEARCH
            sb.append("\n========================================\n");
            sb.append("HYBRID NAME SEARCH:\n");

            // Average search time (over 100 runs)
            long totalSearchTime = 0;
            for (int i = 0; i < 100; i++) {
                String targetName = products[random.nextInt(products.length)].getProductName();
                start = System.nanoTime();
                hybridSearch.searchByNameFast(targetName);
                totalSearchTime += (System.nanoTime() - start);
            }
            double avgSearchMs = (totalSearchTime / 100.0) / 1_000_000.0;
            sb.append(String.format("Average search time: %.4f ms\n", avgSearchMs));

            // Average insert time (over 10 runs to avoid huge array bloat)
            long totalInsertTime = 0;
            Product[] tempProducts = products;
            for (int i = 0; i < 10; i++) {
                Product dummy = new Product(999999 + i, "Dummy" + i, "Test", 9.99, 100);
                start = System.nanoTime();
                tempProducts = hybridSearch.addProduct(tempProducts, dummy);
                totalInsertTime += (System.nanoTime() - start);
            }
            double avgInsertMs = (totalInsertTime / 10.0) / 1_000_000.0;
            sb.append(String.format("Average insert time: %.4f ms\n", avgInsertMs));

            sb.append("========================================\n");

            String output = sb.toString();
            System.out.println(output);
            writer.write(output);

            System.out.println("\n✅ Q1 Benchmarks successfully exported to: search_results.txt");
        } catch (Exception e) {
            System.out.println("Failed to write search results.");
        }
    }

    private static void runSortingBenchmarks() {
        System.out.println("\n[RUNNING Q2 SORTING ALGORITHMS BENCHMARK]...");
        System.out.println("Note: This might take a few moments for sizes up to 100,000.");
        Benchmark.main(new String[] {});
        System.out.println("✅ Q2 Benchmarks successfully exported to: sorting_results.txt\n");
    }
}
