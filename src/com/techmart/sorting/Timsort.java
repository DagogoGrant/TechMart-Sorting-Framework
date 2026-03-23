package com.techmart.sorting;

/**
 * A Master's level implementation of Timsort (the default sorting algorithm
 * natively used by Java's Array.sort() and Python).
 * 
 * Timsort is a specialized hybrid stable sorting algorithm, derived from
 * Merge Sort and Insertion Sort, designed to natively exploit contiguous
 * subsequences already present in most real-world data distributions.
 */
public class Timsort {

    // Small dataset threshold (usually 32 or 64 in production)
    private static final int RUN = 32;

    public static SortStats sort(int[] array) {
        SortStats stats = new SortStats();
        if (array == null || array.length <= 1)
            return stats;

        int n = array.length;

        // 1. Sort small blocks (runs) of size RUN utilizing Insertion Sort natively
        for (int i = 0; i < n; i += RUN) {
            insertionSort(array, i, Math.min((i + RUN - 1), (n - 1)), stats);
        }

        // 2. Begin combining sorted runs utilizing Merge Sort infrastructure
        for (int size = RUN; size < n; size = 2 * size) {

            // Pick starting points of left arrays
            for (int left = 0; left < n; left += 2 * size) {
                int mid = left + size - 1;
                int right = Math.min((left + 2 * size - 1), (n - 1));

                // Merge sub arrays if right sub array exists
                if (mid < right) {
                    merge(array, left, mid, right, stats);
                }
            }
        }

        return stats;
    }

    // Standardized localized Insertion Sort optimized for small spatial bounds
    private static void insertionSort(int[] array, int left, int right, SortStats stats) {
        for (int i = left + 1; i <= right; i++) {
            int temp = array[i];
            int j = i - 1;

            while (j >= left && array[j] > temp) {
                stats.incrementComparisons();
                array[j + 1] = array[j];
                stats.incrementSwaps();
                j--;
            }
            if (j >= left) {
                // Count the failed comparison that broke the while loop
                stats.incrementComparisons();
            }
            array[j + 1] = temp;
            stats.incrementSwaps();
        }
    }

    // Identical stable merge mechanism abstracted from MergeSort architecture
    private static void merge(int[] array, int left, int mid, int right, SortStats stats) {
        int len1 = mid - left + 1, len2 = right - mid;
        int[] leftArr = new int[len1];
        int[] rightArr = new int[len2];

        for (int x = 0; x < len1; x++)
            leftArr[x] = array[left + x];
        for (int x = 0; x < len2; x++)
            rightArr[x] = array[mid + 1 + x];

        int i = 0, j = 0, k = left;

        while (i < len1 && j < len2) {
            stats.incrementComparisons();
            stats.incrementSwaps();
            if (leftArr[i] <= rightArr[j]) {
                array[k] = leftArr[i];
                i++;
            } else {
                array[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < len1) {
            stats.incrementSwaps();
            array[k] = leftArr[i];
            k++;
            i++;
        }

        while (j < len2) {
            stats.incrementSwaps();
            array[k] = rightArr[j];
            k++;
            j++;
        }
    }
}
