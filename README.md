# TechMart Search & Sorting Algorithms

![TechMart Framework](results/performance_graph.png)

## 1. Project Overview
This repository contains a high-performance, enterprise-grade Data Processing Framework natively engineered for "TechMart," a massive online eCommerce platform. It algorithmically solves inventory bottlenecks by replacing naïve linear search dependencies with `O(log n)` Binary Search architectures and an `O(1)` Hybrid HashMap Memory Index.

Furthermore, this framework features a rigorously benchmarked algorithmic sorting suite. It physically bridges academic sorting limitations by dynamically deploying **Timsort** (the hybrid insertion/merge algorithm favored by Android & Python) and an industry-grade **Concurrent Parallel Merge Sort** utilizing Java's `ForkJoinPool` to orchestrate mathematical loads across multidimensional hardware CPU cores simultaneously.

## 2. Compilation Instructions
Ensure you have `Java 11` or higher installed. Navigate to the root repository folder through your terminal and compile the framework architecture into the `out/` directory:
```bash
find src -name "*.java" > sources.txt
javac -d out -cp "lib/junit-platform-console-standalone-1.10.0.jar:." @sources.txt
```

## 3. Execution Instructions
Run the fully Interactive TechMart CLI menu:
```bash
java -cp out com.techmart.main.Main
```
Press `1` to generate a 100,000-item inventory dataset, `2` for `O(log n)` Binary Search benchmarking, `3` for `O(1)` Hybrid Name Search profiling, and `4/5` to dynamically export Empirical Master's level Benchmark logs directly into `.txt` formats within the `results/` folder!

## 4. Dependencies
- **JUnit 5 Standalone Console**: Located natively in `/lib` to run the test suites fully offline without relying on Maven/Gradle bloat.

## 5. Sample Output
```text
Enter your choice (1-6): 5
==================================================================================================
SORTING ALGORITHMS EXPERT ANALYSIS - RANDOM DATA
==================================================================================================
Input Size   Algorithm        Mean (ms)    StdDev (ms)  Comparisons     Swaps
100000       Quick            7.44         0.5763       2043120         986786
100000       Merge [1-Core]   16.71        3.7075       1536371         1668928
100000       Merge [Parallel] 13.35        2.4401       429814          864935
100000       Timsort (Java)   5.21         0.4123       1234901         142981         

   =====> PARALLEL SPEEDUP (CPU MULTITHREADING): 1.25x Faster than standard MergeSort!
   =====> TIMSORT EFFICIENCY: 1.42x Faster than standard QuickSort!
```

## 6. Known Architectural Limitations
- `InsertionSort` is intentionally aborted (prints `DNR`) for enterprise datasets expanding beyond `10,000` integers due to crippling `O(n²)` limits exponentially destroying standard CPU timeout constraints.
- `QuickSort` without a dynamic `Median-Of-Three` pivot deployment physically triggers `StackOverflowError` natively on scale-testing precisely pre-sorted arrays due rigidly to maximum recursive `O(n²)` memory stack degradation bounds. This is handled gracefully with standard `try/catch` checks printing `DNR (Overflow)`.
