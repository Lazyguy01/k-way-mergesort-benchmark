# K-Way MergeSort Benchmark (Java)

Empirical algorithm analysis comparing **2-way**, **3-way**, and **4-way** MergeSort implementations across varying input sizes in Java.

## Structure
- `src/TwoWayMergeSort.java` — Classic divide-and-conquer 2-way MergeSort
- `src/ThreeWayMergeSort.java` — 3-way split and merge implementation
- `src/FourWayMergeSort.java` — 4-way split and merge implementation
- `src/MergeSortExperiment.java` — Benchmark harness measuring runtime across array sizes

## Running Locally
```bash
javac src/*.java
java -cp src MergeSortExperiment
```
