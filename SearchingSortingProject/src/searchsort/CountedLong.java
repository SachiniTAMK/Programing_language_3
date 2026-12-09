package searchsort;

/**
 * Holds one long number and counts comparisons (step 5p).
 *
 * Every call of compareTo() increments one counter that is shared by all
 * CountedLong objects (a static field). The performance test resets the
 * counter before a sort and reads it afterwards, so it gets the number of
 * comparisons the sorting algorithm made.
 *
 * @author Sachini Alwis
 */
public class CountedLong implements Comparable<CountedLong> {

    /** Comparisons made by all CountedLong objects since the last reset. */
    private static long comparisons = 0;

    private final long value;

    public CountedLong(long value) {
        this.value = value;
    }

    public long getValue() {
        return value;
    }

    /** Compares the values and counts the comparison. */
    @Override
    public int compareTo(CountedLong other) {
        comparisons++;
        return Long.compare(value, other.value);
    }

    /** Sets the shared comparison counter back to zero. */
    public static void resetComparisons() {
        comparisons = 0;
    }

    /** Returns the comparisons counted since the last reset. */
    public static long getComparisons() {
        return comparisons;
    }

    @Override
    public String toString() {
        return Long.toString(value);
    }
}
