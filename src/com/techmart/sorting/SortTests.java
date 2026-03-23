package com.techmart.sorting;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SortTests {

    @Test
    public void testInsertionSort() {
        int[] data = { 5, 2, 9, 1, 5, 6 };
        InsertionSort.sort(data);
        assertArrayEquals(new int[] { 1, 2, 5, 5, 6, 9 }, data, "Insertion sort should correctly order the array");
    }

    @Test
    public void testMergeSort() {
        int[] data = { 10, -2, 4, 3, 100, 0 };
        MergeSort.sort(data);
        assertArrayEquals(new int[] { -2, 0, 3, 4, 10, 100 }, data,
                "Merge sort should handle negatives and order correctly");
    }

    @Test
    public void testQuickSort() {
        int[] data = { 3, 1, 4, 1, 5, 9, 2, 6, 5 };
        QuickSort.sort(data);
        assertArrayEquals(new int[] { 1, 1, 2, 3, 4, 5, 5, 6, 9 }, data, "Quick sort should correctly sort duplicates");
    }

    @Test
    public void testParallelMergeSort() {
        int[] data = { 10, -2, 4, 3, 100, 0 };
        ParallelMergeSort.sort(data);
        assertArrayEquals(new int[] { -2, 0, 3, 4, 10, 100 }, data,
                "Parallel Merge sort should handle negatives and order correctly");
    }

    @Test
    public void testTimsort() {
        int[] data = { 3, 1, 4, 1, 5, 9, 2, 6, 5 };
        Timsort.sort(data);
        assertArrayEquals(new int[] { 1, 1, 2, 3, 4, 5, 5, 6, 9 }, data, "Timsort should stably resolve all arrays");
    }

    @Test
    public void testEmptyArrays() {
        int[] empty = {};
        InsertionSort.sort(empty);
        assertArrayEquals(new int[] {}, empty);

        int[] empty2 = {};
        MergeSort.sort(empty2);
        assertArrayEquals(new int[] {}, empty2);

        int[] empty3 = {};
        QuickSort.sort(empty3);
        assertArrayEquals(new int[] {}, empty3);

        int[] empty4 = {};
        ParallelMergeSort.sort(empty4);
        assertArrayEquals(new int[] {}, empty4);

        int[] empty5 = {};
        Timsort.sort(empty5);
        assertArrayEquals(new int[] {}, empty5);
    }
}
