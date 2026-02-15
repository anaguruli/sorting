# Assignment 1: Sorting 1,000,000 Integers in Java

**Student:** Ana Guruli  
**Language:** Java  
**Goal:** Implement and compare four sorting algorithms on large datasets and analyze their performance using theoretical and practical reasoning.

---

# 1. Introduction

This project compares four sorting algorithms on large integer datasets in Java to study the impact of algorithm choice, input distribution, and JVM behavior on performance.

Algorithms tested:

- Bubble Sort (educational baseline)
- QuickSort (custom implementation)
- LSD Radix Sort (base 256)
- Java Arrays.sort(int[])

The study examines correctness, wall-clock runtime, and algorithmic behavior under different dataset distributions.

---

# 2. Experimental Environment

CPU: 12th Gen Intel Core i5-12400F  
RAM: 32 GB  
OS: Windows 11 Pro  
Java Runtime: Java 1.8.0_411  
JVM: HotSpot Client VM

All benchmarks executed within the same JVM process. Warm-up runs ensure JIT compilation effects are included.

---

# 3. Dataset Generation

All datasets contain N = 1,000,000 integers (except Bubble Sort: 50,000).

Distributions:

1. **Random** - uniform integers across full int range
2. **Sorted** - ascending order
3. **Reverse** - descending order
4. **Nearly Sorted** - ascending with 1% random swaps

Bubble Sort was tested only on **Random (50k)** due to O(N²) runtime constraints.

---

# 4. Algorithms

## Bubble Sort
- Repeatedly swaps adjacent elements until sorted
- Early-exit optimization if no swaps occur
- Complexity: O(N²) worst case, O(N) best case
- Memory: O(1)

## QuickSort (Custom)
- Median-of-three pivot
- Tail recursion optimization
- Insertion sort for small partitions
- Complexity: O(N log N) average, O(N²) worst case
- Memory: O(log N) stack

## LSD Radix Sort
- 4 passes on 32-bit integers (base 256)
- Handles negative numbers correctly
- Complexity: O(W·N), W=4 passes → O(N)
- Memory: O(N) auxiliary array

## Arrays.sort(int[])
- Uses Dual-Pivot QuickSort for primitives
- Optimized for cache locality, branch prediction, small partitions
- Complexity: O(N log N) average
- Memory: O(log N) stack

---

# 5. Correctness Verification

For all runs:

- Output verified as non-decreasing
- Output verified as permutation of input
- Compared against `Arrays.sort()` results

Any mismatch terminates the benchmark.

---

# 6. Benchmark Methodology

- Warm-up runs: 3
- Measured runs: 5
- Timing: `System.nanoTime()`
- No I/O inside timed sections
- Arrays copied for each run to maintain fairness

---

# 7. Results (Average, Min, Max in milliseconds)

| Dataset          | Arrays.sort | QuickSort | Radix | Bubble (50k) |
|-----------------|------------|-----------|-------|--------------|
| Random           | 61.01 / 59.28 / 64.01 | 70.04 / 68.50 / 71.65 | 8.80 / 7.80 / 12.14 | 2883.85 / 2850.18 / 2934.42 |
| Sorted           | 0.27 / 0.19 / 0.58   | 9.81 / 9.74 / 9.86  | 19.32 / 16.86 / 21.48 | - |
| Reverse          | 0.75 / 0.57 / 1.00   | 10.32 / 9.68 / 11.88 | 19.92 / 18.10 / 21.78 | - |
| Nearly Sorted    | 17.45 / 17.11 / 17.88 | 11.63 / 11.24 / 12.19 | 19.68 / 15.91 / 21.29 | - |

---

# 8. Analysis

### Bubble Sort
- Extremely slow on 50k: ~2.88 s
- O(N²) complexity makes it impractical at 1M
- Early-exit optimization helps on already sorted arrays, but still unsuitable for large datasets

### QuickSort
- Average-case performance: 70–11 ms depending on dataset
- Degrades on sorted/reverse inputs if pivot selection is suboptimal
- Still faster than Bubble, but slower than Arrays.sort on random data
- Tail recursion and insertion sort for small partitions stabilize performance

### Radix Sort
- Consistently fastest on random input: 8.8 ms
- Comparison-free algorithm → avoids O(N log N) lower bound
- Memory trade-off: requires auxiliary array
- Slower than QuickSort/Arrays.sort on presorted inputs due to fixed W=4 passes

### Arrays.sort
- Extremely fast on sorted/reverse inputs (<1 ms)
- Takes advantage of JVM optimizations, dual-pivot strategy, and branch prediction
- Reliable across all dataset types

---

# 9. Interpretation per Dataset

- **Random**: Radix > Arrays.sort > QuickSort >> Bubble
- **Sorted**: Arrays.sort fastest (<1 ms), Radix slower than QuickSort due to full 4 passes
- **Reverse**: Arrays.sort still very fast, QuickSort slightly slower, Radix similar to sorted
- **Nearly Sorted**: QuickSort outperforms Radix, Arrays.sort moderate speed (17 ms), showing hybrid behavior

Radix excels on **large, random, unsorted data** where comparison-based lower bound matters.  
QuickSort can degrade on ordered inputs if pivot selection is naive.  
Arrays.sort leverages hybrid optimizations for presorted patterns.

---

# 10. Memory Discussion

| Algorithm      | Memory Usage |
|----------------|--------------|
| Bubble Sort    | O(1)         |
| QuickSort      | O(log N) stack |
| Arrays.sort    | O(log N) stack |
| Radix Sort     | O(N) auxiliary |

Radix trades memory for predictable speed.

---

# 11. Conclusion

- **Radix Sort**: Best for large random integers, memory acceptable
- **Arrays.sort**: Best all-purpose production algorithm, extremely fast on sorted/reverse
- **QuickSort**: Good educational and medium-performance use, sensitive to pivot choice
- **Bubble Sort**: Only for educational demonstration or very small datasets

The experiment demonstrates that **algorithm choice + input distribution + JVM optimizations** significantly affect performance in practice.

---


# How to Run

Compile:
javac *.java

Run:
java BenchmarkRunner
