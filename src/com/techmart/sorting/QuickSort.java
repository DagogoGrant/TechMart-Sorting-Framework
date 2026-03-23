package com.techmart.sorting;

/**
 * Implementation of the Quick Sort algorithm.
 * Excellent average-case performance for large random datasets.
 */
public class QuickSort {

    public static SortStats sort(int[] arr) {
        SortStats stats = new SortStats();
        quickSort(arr, 0, arr.length - 1, stats);
        return stats;
    }

    private static void quickSort(int[] arr, int low, int high, SortStats stats) {
        if (low < high) {
            int pi = partition(arr, low, high, stats);
            quickSort(arr, low, pi - 1, stats);
            quickSort(arr, pi + 1, high, stats);
        }
    }

    private static int partition(int[] arr, int low, int high, SortStats stats) {
        int pivot = arr[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            stats.incrementComparisons();
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j, stats);
            }
        }
        swap(arr, i + 1, high, stats);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j, SortStats stats) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        // Optimization: don't count swap if swapping with self
        if (i != j) {
            stats.incrementSwaps();
        }
    }
}
