package com.techmart.sorting;

public class SortStats {
    private long comparisons;
    private long swaps;
    private long timeMs;

    public SortStats() {
        this.comparisons = 0;
        this.swaps = 0;
        this.timeMs = 0;
    }

    public void incrementComparisons() {
        comparisons++;
    }

    public void incrementSwaps() {
        swaps++;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getSwaps() {
        return swaps;
    }

    public long getTimeMs() {
        return timeMs;
    }

    public void setTimeMs(long timeMs) {
        this.timeMs = timeMs;
    }
}
