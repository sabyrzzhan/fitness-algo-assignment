# Assignment 1 — Divide & Conquer Algorithms

**Author:** Akylbek Sabyrzhan  
**Email:** sabyrzhan.akylbek@icloud.com  
**Course:** Algorithms and Data Structures  
**Date:** 2025-09-28  

---

##  Introduction

This project is the implementation and analysis of several **divide-and-conquer algorithms** that are fundamental in computer science.  
The algorithms studied include:

- **MergeSort** – efficient sorting with guaranteed `O(n log n)` performance.  
- **QuickSort** – randomized pivot selection with expected `O(n log n)`.  
- **Deterministic Select (Median-of-Medians)** – guarantees `O(n)` worst-case time for selecting the kth smallest element.  
- **Closest Pair of Points in 2D** – classic computational geometry problem solvable in `O(n log n)`.  

The project also includes **metrics collection**, **empirical experiments**, **recurrence analysis**, and **plots** that show how the algorithms behave in practice compared to their theoretical complexity.

This `README.md` serves as the **report**, combining documentation, theoretical discussion, and experimental analysis.

---

##  Algorithm Descriptions

### MergeSort
- A **stable sorting algorithm** that divides the array into halves recursively.  
- Merges the sorted halves with a **linear-time merge step**.  
- Uses a **reusable auxiliary buffer** to avoid repeated allocations.  
- Small subarrays are handled by **insertion sort** (cutoff optimization).  

**Complexity:**  
- Worst-case: `O(n log n)`  
- Recurrence: `T(n) = 2T(n/2) + Θ(n)`  
- Depth of recursion: `log₂(n)`

---

### QuickSort
- A recursive sorting algorithm that partitions the array around a pivot.  
- Uses a **randomized pivot** to avoid worst-case performance.  
- Always recurses on the **smaller side** first → guarantees recursion depth `O(log n)` in practice.  
- In-place and very fast in practice, though not stable.  

**Complexity:**  
- Average: `O(n log n)`  
- Worst-case: `O(n²)` (rare due to randomization)  
- Recurrence: `T(n) = T(k) + T(n-k-1) + Θ(n)`

---

### Deterministic Select (Median-of-Medians)
- Finds the kth smallest element in an array.  
- Splits elements into groups of 5, finds medians, and recursively computes a pivot.  
- Guarantees that at least 30% of elements are discarded each step → **worst-case linear time**.  

**Complexity:**  
- Worst-case: `O(n)`  
- Recurrence: `T(n) = T(n/5) + T(7n/10) + Θ(n)`

---

### Closest Pair of Points (2D)
- Given `n` points, finds the two closest points in Euclidean distance.  
- Sorts points by x-coordinate, divides recursively, and checks a **“strip”** near the division line.  
- Only up to 7–8 points are checked in the strip per point.  

**Complexity:**  
- Worst-case: `O(n log n)`  
- Recurrence: `T(n) = 2T(n/2) + Θ(n)`

---
## 🧾 Testing

We used **JUnit tests** to verify correctness:

- MergeSort: arrays sorted vs `Arrays.sort`  
- QuickSort: randomized input, sorted order verified  
- Select: kth element compared with sorted array  
- Closest Pair: compared with brute-force `O(n²)` on small inputs  

This ensures correctness even on adversarial cases (duplicates, reversed arrays, small n).

---

##  Git Workflow

Following a professional workflow, the project was organized with **branches**:

- `feature/mergesort`  
- `feature/quicksort`  
- `feature/select`  
- `feature/closest`  
- `feature/metrics`  

Commits were written with semantic messages, e.g.:

- `feat(mergesort): baseline + reuse buffer + cutoff`  
- `feat(quicksort): randomized pivot + smaller-first recursion`  
- `feat(select): deterministic select (MoM) implementation`  
- `feat(closest): divide-and-conquer 2D closest pair`  
- `release: v1.0`  

Final submission: tag `v1.0` on `main`.

---

##  Conclusion

This project demonstrated the power of **divide-and-conquer** strategies:

- **MergeSort** provides stable `O(n log n)` sorting with low constant factors.  
- **QuickSort** is extremely fast in practice thanks to randomization, with recursion depth under control.  
- **Deterministic Select** achieves guaranteed linear-time selection, though constants are larger than randomized algorithms.  
- **Closest Pair** shows how clever geometry plus divide-and-conquer yields efficient algorithms for real-world problems.  

The empirical plots confirm the theoretical complexity: measured growth rates align with expectations (`n log n` or `n`).  

This assignment helped strengthen understanding of recursion, algorithm analysis, and empirical validation of asymptotic behavior.


