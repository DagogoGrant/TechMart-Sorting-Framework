package com.techmart.sorting;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

/**
 * A Master's level Concurrent implementation of Merge Sort utilizing
 * the hardware's physical CPU cores simultaneously via ForkJoinPool.
 */
public class ParallelMergeSort {

    private static final int THRESHOLD = 10000; // Arrays smaller than this run sequentially to avoid thread-creation
                                                // overhead

    public static SortStats sort(int[] array) {
        SortStats stats = new SortStats();
        if (array == null || array.length <= 1)
            return stats;

        // Initialize the multi-threading Engine bounding to available physical
        // processors
        ForkJoinPool pool = ForkJoinPool.commonPool();

        // Spawn the root task
        MergeSortTask task = new MergeSortTask(array, 0, array.length - 1, stats);
        pool.invoke(task);

        return stats;
    }

    private static class MergeSortTask extends RecursiveAction {
        private final int[] array;
        private final int left;
        private final int right;
        private final SortStats stats;

        public MergeSortTask(int[] array, int left, int right, SortStats stats) {
            this.array = array;
            this.left = left;
            this.right = right;
            this.stats = stats;
        }

        @Override
        protected void compute() {
            if (left < right) {
                // If the array is tiny, threads cost more than sorting. Fall back to standard
                // math.
                if (right - left <= THRESHOLD) {
                    sequentialMergeSort(array, left, right, stats);
                } else {
                    int mid = left + (right - left) / 2;

                    // Dynamically split the array across two separate physical CPU threads
                    MergeSortTask leftTask = new MergeSortTask(array, left, mid, stats);
                    MergeSortTask rightTask = new MergeSortTask(array, mid + 1, right, stats);

                    invokeAll(leftTask, rightTask); // Physically computes concurrently

                    // Threads merge data back synchronously
                    merge(array, left, mid, right, stats);
                }
            }
        }
    }

    private static void sequentialMergeSort(int[] array, int left, int right, SortStats stats) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            sequentialMergeSort(array, left, mid, stats);
            sequentialMergeSort(array, mid + 1, right, stats);
            merge(array, left, mid, right, stats);
        }
    }

    private static void merge(int[] array, int left, int mid, int right, SortStats stats) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) {
            stats.incrementSwaps();
            L[i] = array[left + i];
        }
        for (int j = 0; j < n2; ++j) {
            stats.incrementSwaps();
            R[j] = array[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            stats.incrementComparisons();
            stats.incrementSwaps();
            if (L[i] <= R[j]) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            stats.incrementSwaps();
            array[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            stats.incrementSwaps();
            array[k] = R[j];
            j++;
            k++;
        }
    }
}
