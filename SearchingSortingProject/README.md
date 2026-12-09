# Searching and Sorting Program Project (PL3, autumn 2026)

Author: Sachini Alwis

Status: all steps done (5p): 1p linear search, 2p binary search, 3p insertion sort,
4p quicksort, 5p sorting performance test.

## Open in IntelliJ
1. File > Open... and choose the `SearchingSortingProject` folder.
2. If asked, set the Project SDK (File > Project Structure > Project > SDK), JDK 17 or newer.
3. Open `src/searchsort/Main.java` and press Run.

## Command line
```
javac -d out src/searchsort/*.java
java -cp out searchsort.Main
```

## Classes (package `searchsort`)
- `Main` - start point
- `Testbed` - menu user interface
- `Searching` - generic linearSearch and binarySearch
- `Sorting` - generic selectionSort, insertionSort, bubbleSort, quickSort, mergeSort
- `CountedLong` - a long value whose compareTo() counts all comparisons
- `PerformanceTest` - times and counts the five sorts for sizes 1000 ... 10000
