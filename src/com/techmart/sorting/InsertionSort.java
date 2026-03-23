package com.techmart.sorting;

/**
 * Implementation of the classic Insertion Sort algorithm.
 * Best for small datasets or nearly sorted data.
 */
public class InsertionSort {

    /**
     * Sorts an array using Insertion Sort and tracks the empirical statistics.
     *
     * @param arr The array of integers to sort.
     * @return SortStats object containing comparisons and swaps count.
     */
    public static SortStats sort(int[] arr) {
        SortStats stats = new SortStats();

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            // Track comparison for the while loop condition
            stats.incrementComparisons();
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                stats.incrementSwaps(); // Element moved
                j = j - 1;

                if (j >= 0) {
                    stats.incrementComparisons(); // Next check
                }
            }
            arr[j + 1] = key;
        }

        return stats;
    }
}
