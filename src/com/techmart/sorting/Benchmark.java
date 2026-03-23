package com.techmart.sorting;

import java.io.File;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Random;

public class Benchmark {

    private static final int[] SIZES = { 100, 1000, 10000, 100000, 1000000 };
    private static final int RUNS = 5;

    static class StatResult {
        double mean;
        double stdDev;
        long avgComparisons;
        long avgSwaps;
        boolean dnr;

        StatResult(boolean dnr) {
            this.dnr = dnr;
        }
    }

    public static void main(String[] args) {
        File resultsDir = new File("results");
        if (!resultsDir.exists()) {
            resultsDir.mkdir();
        }

        try (PrintWriter basicWriter = new PrintWriter(new File("results/sorting_results_basic.txt"));
                PrintWriter statsWriter = new PrintWriter(new File("results/sorting_results_stats.txt"))) {

            runBenchmark("RANDOM", basicWriter, statsWriter);
            runBenchmark("SORTED", basicWriter, statsWriter);
            runBenchmark("REVERSE", basicWriter, statsWriter);
            runBenchmark("NEARLY_SORTED", basicWriter, statsWriter);
            runBenchmark("DUPLICATES", basicWriter, statsWriter);

        } catch (Exception e) {
            System.out.println("Failed to write to results folder.");
        }
    }

    private static void runBenchmark(String dataType, PrintWriter basicWriter, PrintWriter statsWriter) {
        String basicHeader = "\n==================================================================================================\n"
                +
                "SORTING ALGORITHMS COMPARISON (MASTERS LEVEL) - " + dataType + " DATA\n" +
                "==================================================================================================\n";
        String basicCols = String.format("%-12s %-16s %-15s %-15s %-15s\n", "Input Size", "Algorithm", "Time (ms)",
                "Comparisons", "Swaps");

        String statsHeader = "\n==================================================================================================\n"
                +
                "SORTING ALGORITHMS EXPERT ANALYSIS - " + dataType + " DATA\n" +
                "==================================================================================================\n";
        String statsCols = String.format("%-12s %-16s %-12s %-12s %-15s %-15s\n", "Input Size", "Algorithm",
                "Mean (ms)", "StdDev (ms)", "Comparisons", "Swaps");

        System.out.print(statsHeader + statsCols);
        basicWriter.print(basicHeader + basicCols);
        statsWriter.print(statsHeader + statsCols);

        for (int size : SIZES) {
            long[] timeInst = new long[RUNS], compInst = new long[RUNS], swapInst = new long[RUNS];
            long[] timeMerg = new long[RUNS], compMerg = new long[RUNS], swapMerg = new long[RUNS];
            long[] timePMer = new long[RUNS], compPMer = new long[RUNS], swapPMer = new long[RUNS];
            long[] timeTims = new long[RUNS], compTims = new long[RUNS], swapTims = new long[RUNS];
            long[] timeQuic = new long[RUNS], compQuic = new long[RUNS], swapQuic = new long[RUNS];

            boolean instDNR = size > 10000;
            boolean quickDNR = false;

            for (int r = 0; r < RUNS; r++) {
                int[] data = generateData(size, dataType);
                int[] dataInsertion = Arrays.copyOf(data, data.length);
                int[] dataMerge = Arrays.copyOf(data, data.length);
                int[] dataParallel = Arrays.copyOf(data, data.length);
                int[] dataTimsort = Arrays.copyOf(data, data.length);
                int[] dataQuick = Arrays.copyOf(data, data.length);

                if (!instDNR) {
                    long start = System.nanoTime();
                    SortStats statsInst = InsertionSort.sort(dataInsertion);
                    timeInst[r] = (System.nanoTime() - start);
                    compInst[r] = statsInst.getComparisons();
                    swapInst[r] = statsInst.getSwaps();
                }

                long start2 = System.nanoTime();
                SortStats statsMerge = MergeSort.sort(dataMerge);
                timeMerg[r] = (System.nanoTime() - start2);
                compMerg[r] = statsMerge.getComparisons();
                swapMerg[r] = statsMerge.getSwaps();

                long startP = System.nanoTime();
                SortStats statsPMerge = ParallelMergeSort.sort(dataParallel);
                timePMer[r] = (System.nanoTime() - startP);
                compPMer[r] = statsPMerge.getComparisons();
                swapPMer[r] = statsPMerge.getSwaps();

                long startT = System.nanoTime();
                SortStats statsTimsort = Timsort.sort(dataTimsort);
                timeTims[r] = (System.nanoTime() - startT);
                compTims[r] = statsTimsort.getComparisons();
                swapTims[r] = statsTimsort.getSwaps();

                try {
                    long start3 = System.nanoTime();
                    SortStats statsQuick = QuickSort.sort(dataQuick);
                    timeQuic[r] = (System.nanoTime() - start3);
                    compQuic[r] = statsQuick.getComparisons();
                    swapQuic[r] = statsQuick.getSwaps();
                } catch (StackOverflowError e) {
                    quickDNR = true;
                }
            }

            StatResult sInst = calculateStats(timeInst, compInst, swapInst, instDNR);
            StatResult sMerg = calculateStats(timeMerg, compMerg, swapMerg, false);
            StatResult sPMer = calculateStats(timePMer, compPMer, swapPMer, false);
            StatResult sTims = calculateStats(timeTims, compTims, swapTims, false);
            StatResult sQuic = calculateStats(timeQuic, compQuic, swapQuic, quickDNR);

            printRow(size, "Insertion", sInst, basicWriter, statsWriter);
            printRow(size, "Merge [1-Core]", sMerg, basicWriter, statsWriter);
            printRow(size, "Merge [Parallel]", sPMer, basicWriter, statsWriter);
            printRow(size, "Timsort (Java)", sTims, basicWriter, statsWriter);
            printRow(size, "Quick", sQuic, basicWriter, statsWriter);

            if (!sMerg.dnr && !sPMer.dnr && sMerg.mean > 0 && size >= 100000) {
                double speedupX = sMerg.mean / sPMer.mean;
                String speedStr = String.format(
                        "   =====> PARALLEL SPEEDUP (CPU MULTITHREADING): %.2fx Faster than standard MergeSort!\n",
                        speedupX);
                System.out.print(speedStr);
                statsWriter.print(speedStr);
            }
            if (!sQuic.dnr && !sTims.dnr && sTims.mean > 0 && size >= 100000) {
                double diff = sQuic.mean / sTims.mean;
                String speedStr = String.format("   =====> TIMSORT EFFICIENCY: %.2fx Faster than standard QuickSort!\n",
                        diff);
                System.out.print(speedStr);
                statsWriter.print(speedStr);
            }

            System.out.println(
                    "--------------------------------------------------------------------------------------------------");
            statsWriter.println(
                    "--------------------------------------------------------------------------------------------------");
        }
    }

    private static StatResult calculateStats(long[] timesNano, long[] comps, long[] swaps, boolean dnr) {
        StatResult res = new StatResult(dnr);
        if (dnr)
            return res;

        double sum = 0;
        long cSum = 0, sSum = 0;
        int n = timesNano.length;
        for (int i = 0; i < n; i++) {
            sum += (timesNano[i] / 1_000_000.0);
            cSum += comps[i];
            sSum += swaps[i];
        }
        res.mean = sum / n;
        res.avgComparisons = cSum / n;
        res.avgSwaps = sSum / n;

        double varianceSum = 0;
        for (int i = 0; i < n; i++) {
            double val = (timesNano[i] / 1_000_000.0);
            varianceSum += Math.pow(val - res.mean, 2);
        }
        res.stdDev = Math.sqrt(varianceSum / (n > 1 ? n - 1 : 1));

        return res;
    }

    private static void printRow(int size, String algo, StatResult stats, PrintWriter basic, PrintWriter stWkt) {
        if (stats.dnr) {
            String reason = algo.equals("Insertion") ? ">10s" : "Overflow";
            String basicRow = String.format("%-12d %-16s DNR (%-8s %-15s %-15s\n", size, algo, reason + ")", "N/A",
                    "N/A");
            basic.print(basicRow);

            String statRow = String.format("%-12d %-16s DNR (%-8s %-12s %-15s %-15s\n", size, algo, reason + ")", "N/A",
                    "N/A", "N/A");
            System.out.print(statRow);
            stWkt.print(statRow);
        } else {
            String timeFormat = String.format("%.2f", stats.mean);
            String basicRow = String.format("%-12d %-16s %-15s %-15d %-15d\n", size, algo, timeFormat,
                    stats.avgComparisons, stats.avgSwaps);
            basic.print(basicRow);

            String statRow = String.format("%-12d %-16s %-12.2f %-12.4f %-15d %-15d\n", size, algo, stats.mean,
                    stats.stdDev, stats.avgComparisons, stats.avgSwaps);
            System.out.print(statRow);
            stWkt.print(statRow);
        }
    }

    private static int[] generateData(int size, String type) {
        int[] arr = new int[size];
        Random rand = new Random();
        switch (type) {
            case "RANDOM":
                for (int i = 0; i < size; i++)
                    arr[i] = rand.nextInt(size * 10);
                break;
            case "SORTED":
                for (int i = 0; i < size; i++)
                    arr[i] = i;
                break;
            case "REVERSE":
                for (int i = 0; i < size; i++)
                    arr[i] = size - i;
                break;
            case "NEARLY_SORTED":
                for (int i = 0; i < size; i++)
                    arr[i] = i;
                for (int i = 0; i < size * 0.1; i++) {
                    int id1 = rand.nextInt(size), id2 = rand.nextInt(size);
                    int tmp = arr[id1];
                    arr[id1] = arr[id2];
                    arr[id2] = tmp;
                }
                break;
            case "DUPLICATES":
                int[] dist = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
                for (int i = 0; i < size; i++)
                    arr[i] = dist[rand.nextInt(10)];
                break;
        }
        return arr;
    }
}
