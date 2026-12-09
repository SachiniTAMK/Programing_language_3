package searchsort;

/**
 * Sorting algorithms of the project (steps 3p, 4p and 5p).
 *
 * All methods are generic static methods based on the lecture slides
 * (slides 9-21 ... 9-38), so they sort any Comparable objects. Every
 * comparison goes through compareTo(), which lets the performance test
 * count the comparisons with the CountedLong class.
 *
 *  O(n^2):        selectionSort, insertionSort, bubbleSort
 *  O(n*log(n)):   quickSort, mergeSort
 *
 * @author Sachini Alwis
 */
public class Sorting {

    /** Utility class: no objects needed. */
    private Sorting() {
    }

    /**
     * Selection sort: finds the smallest value of the unsorted part and
     * swaps it to the first position of that part. O(n^2).
     *
     * @param data the array to be sorted
     */
    public static <T extends Comparable<T>> void selectionSort(T[] data) {
        int min;

        for (int index = 0; index < data.length - 1; index++) {
            min = index;
            for (int scan = index + 1; scan < data.length; scan++) {
                if (data[scan].compareTo(data[min]) < 0) {
                    min = scan;
                }
            }
            swap(data, min, index);
        }
    }

    /**
     * Insertion sort: inserts each value into its place in the sorted
     * beginning of the array, shifting larger values right. O(n^2).
     *
     * @param data the array to be sorted
     */
    public static <T extends Comparable<T>> void insertionSort(T[] data) {
        for (int index = 1; index < data.length; index++) {
            T key = data[index];
            int position = index;

            // shift larger values to the right
            while (position > 0 && data[position - 1].compareTo(key) > 0) {
                data[position] = data[position - 1];
                position--;
            }
            data[position] = key;
        }
    }

    /**
     * Bubble sort: compares neighbours and swaps them if they are in the
     * wrong order; each round bubbles the biggest value to the end. O(n^2).
     *
     * @param data the array to be sorted
     */
    public static <T extends Comparable<T>> void bubbleSort(T[] data) {
        for (int position = data.length - 1; position >= 0; position--) {
            for (int scan = 0; scan <= position - 1; scan++) {
                if (data[scan].compareTo(data[scan + 1]) > 0) {
                    swap(data, scan, scan + 1);
                }
            }
        }
    }

    /**
     * Quick sort: partitions the array around a partition element and
     * sorts both partitions recursively. O(n*log(n)) on average.
     *
     * @param data the array to be sorted
     */
    public static <T extends Comparable<T>> void quickSort(T[] data) {
        quickSort(data, 0, data.length - 1);
    }

    /** Recursively sorts the range min..max with quick sort. */
    private static <T extends Comparable<T>> void quickSort(T[] data, int min, int max) {
        if (min < max) {
            int indexOfPartition = partition(data, min, max);
            quickSort(data, min, indexOfPartition - 1);     // lower values
            quickSort(data, indexOfPartition + 1, max);     // higher values
        }
    }

    /**
     * Uses the middle value as the partition element and moves smaller
     * values to its left and bigger values to its right.
     *
     * @return the final index of the partition element
     */
    private static <T extends Comparable<T>> int partition(T[] data, int min, int max) {
        int middle = (min + max) / 2;
        T partitionElement = data[middle];
        swap(data, middle, min);                 // move it out of the way for now

        int left = min;
        int right = max;

        while (left < right) {
            // search for an element that is > the partition element
            while (left < right && data[left].compareTo(partitionElement) <= 0) {
                left++;
            }
            // search for an element that is < the partition element
            while (data[right].compareTo(partitionElement) > 0) {
                right--;
            }
            if (left < right) {
                swap(data, left, right);
            }
        }

        swap(data, min, right);                  // move the partition element into place
        return right;
    }

    /**
     * Merge sort: divides the array in halves recursively and merges the
     * sorted halves back together. O(n*log(n)).
     *
     * @param data the array to be sorted
     */
    public static <T extends Comparable<T>> void mergeSort(T[] data) {
        mergeSort(data, 0, data.length - 1);
    }

    /** Recursively sorts the range min..max with merge sort. */
    private static <T extends Comparable<T>> void mergeSort(T[] data, int min, int max) {
        if (min < max) {
            int mid = (min + max) / 2;
            mergeSort(data, min, mid);
            mergeSort(data, mid + 1, max);
            merge(data, min, mid, max);
        }
    }

    /**
     * Merges the sorted ranges first..mid and mid+1..last.
     * Difference to the slides: the temporary array is only as big as the
     * range being merged (the slides allocate data.length on every call,
     * which wastes a lot of memory and time with big arrays).
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends Comparable<T>> void merge(T[] data, int first, int mid, int last) {
        T[] temp = (T[]) (new Comparable[last - first + 1]);

        int first1 = first, last1 = mid;         // endpoints of first subarray
        int first2 = mid + 1, last2 = last;      // endpoints of second subarray
        int index = 0;                           // next open index in temp

        // copy the smaller item from each subarray until one is exhausted
        while (first1 <= last1 && first2 <= last2) {
            if (data[first1].compareTo(data[first2]) < 0) {
                temp[index++] = data[first1++];
            } else {
                temp[index++] = data[first2++];
            }
        }
        while (first1 <= last1) {                // rest of the first subarray
            temp[index++] = data[first1++];
        }
        while (first2 <= last2) {                // rest of the second subarray
            temp[index++] = data[first2++];
        }

        // copy merged data back into the original array
        for (index = 0; index < temp.length; index++) {
            data[first + index] = temp[index];
        }
    }

    /** Swaps two elements of the array. */
    private static <T> void swap(T[] data, int index1, int index2) {
        T temp = data[index1];
        data[index1] = data[index2];
        data[index2] = temp;
    }

    /** Returns true if the array is in ascending order (used to check results). */
    public static <T extends Comparable<T>> boolean isSorted(T[] data) {
        for (int i = 1; i < data.length; i++) {
            if (data[i - 1].compareTo(data[i]) > 0) {
                return false;
            }
        }
        return true;
    }
}
