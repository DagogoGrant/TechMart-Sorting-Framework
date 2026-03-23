package com.techmart.sorting;

/**
 * Implementation of the Merge Sort algorithm.
 * Provides consistent O(n log n) performance regardless of data order.
 */
public class MergeSort {

    public static SortStats sort(int[] arr) {
        SortStats stats = new SortStats();
        mergeSort(arr, 0, arr.length - 1, stats);
        return stats;
    }

    private static void mergeSort(int[] arr, int left, int right, SortStats stats) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid, stats);
            mergeSort(arr, mid + 1, right, stats);
            merge(arr, left, mid, right, stats);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right, SortStats stats) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            stats.incrementComparisons();
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            // In Merge Sort, we count assignments back to the main array as
            // "swaps/assignments"
            stats.incrementSwaps();
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            stats.incrementSwaps();
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            stats.incrementSwaps();
            j++;
            k++;
        }
    }
}
