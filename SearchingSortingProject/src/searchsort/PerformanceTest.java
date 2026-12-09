package searchsort;

import java.util.Random;

/**
 * Sorting performance test (step 5p).
 *
 * Sorts random data sets of sizes n, 2*n, ..., 10*n with five sorting
 * algorithms (three O(n^2) and two O(n*log(n))) and measures for each run
 *  - the elapsed time in milliseconds (System.nanoTime before and after)
 *  - the number of comparisons (counted by CountedLong.compareTo)
 *
 * Every algorithm sorts its own copy of the same random data set, so the
 * algorithms are compared fairly. The output can be copied to Excel.
 *
 * @author Sachini Alwis
 */
public class PerformanceTest {

    /** Size of the smallest data set; the sizes are N, 2*N, ..., 10*N. */
    public static final int N = 1000;
    private static final int ROUNDS = 10;

    /** Algorithm names in the order they are printed. */
    private static final String[] ALGORITHMS = {
        "bubbleSort", "insertionSort", "mergeSort", "quickSort", "selectionSort"
    };

    private static final int LABEL_WIDTH = 35;   // width of the first column
    private static final int COLUMN_WIDTH = 20;  // width of the other columns

    private final Random random;

    public PerformanceTest(Random random) {
        this.random = random;
    }

    /** Runs all sorts for all sizes and prints the results table. */
    public void run() {
        long[][] comparisons = new long[ALGORITHMS.length][ROUNDS];
        long[][] milliseconds = new long[ALGORITHMS.length][ROUNDS];
        int[] sizes = new int[ROUNDS];

        for (int round = 0; round < ROUNDS; round++) {
            sizes[round] = (round + 1) * N;
            CountedLong[] original = createRandomData(sizes[round]);

            for (int a = 0; a < ALGORITHMS.length; a++) {
                CountedLong[] data = original.clone();      // same data for every algorithm

                CountedLong.resetComparisons();
                long start = System.nanoTime();
                sort(ALGORITHMS[a], data);
                long end = System.nanoTime();

                milliseconds[a][round] = (end - start) / 1_000_000;
                comparisons[a][round] = CountedLong.getComparisons();

                if (!Sorting.isSorted(data)) {               // safety check
                    System.out.println("ERROR: " + ALGORITHMS[a] + " did not sort the data!");
                }
            }
        }

        printTable(sizes, comparisons, milliseconds);
    }

    /** Calls the sorting algorithm with the given name. */
    private static void sort(String algorithm, CountedLong[] data) {
        switch (algorithm) {
            case "bubbleSort":    Sorting.bubbleSort(data);    break;
            case "insertionSort": Sorting.insertionSort(data); break;
            case "mergeSort":     Sorting.mergeSort(data);     break;
            case "quickSort":     Sorting.quickSort(data);     break;
            case "selectionSort": Sorting.selectionSort(data); break;
            default: throw new IllegalArgumentException("Unknown algorithm " + algorithm);
        }
    }

    /** Creates a data set of random numbers in random order. */
    private CountedLong[] createRandomData(int size) {
        CountedLong[] data = new CountedLong[size];
        for (int i = 0; i < size; i++) {
            data[i] = new CountedLong(random.nextInt(1_000_000));
        }
        return data;
    }

    /** Prints the header row of sizes and two rows per algorithm. */
    private static void printTable(int[] sizes, long[][] comparisons, long[][] milliseconds) {
        StringBuilder header = new StringBuilder(pad("", LABEL_WIDTH));
        for (int i = 0; i < sizes.length; i++) {
            header.append(cell(sizes[i], i == sizes.length - 1));
        }
        System.out.println(header);

        for (int a = 0; a < ALGORITHMS.length; a++) {
            printRow(ALGORITHMS[a] + ",random,comparisons", comparisons[a]);
            printRow(ALGORITHMS[a] + ",random,ms", milliseconds[a]);
        }
        System.out.println();
    }

    private static void printRow(String label, long[] values) {
        StringBuilder row = new StringBuilder(pad(label, LABEL_WIDTH));
        for (int i = 0; i < values.length; i++) {
            row.append(cell(values[i], i == values.length - 1));
        }
        System.out.println(row);
    }

    /** A value padded to the column width; the last column is not padded. */
    private static String cell(long value, boolean last) {
        return last ? Long.toString(value) : pad(Long.toString(value), COLUMN_WIDTH);
    }

    private static String pad(String text, int width) {
        return String.format("%-" + width + "s", text);
    }
}
