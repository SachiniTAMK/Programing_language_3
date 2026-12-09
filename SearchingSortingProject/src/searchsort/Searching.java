package searchsort;

/**
 * Searching algorithms of the project (steps 1p and 2p).
 *
 * Both methods are generic static methods (lecture slides 9-5 ... 9-13),
 * so they work for any objects, not only for integers:
 *  - linear search needs only equals(), so the data can be in any order
 *  - binary search needs compareTo(), and the data must be sorted
 *
 * @author Sachini Alwis
 */
public class Searching {

    /** Utility class: no objects needed. */
    private Searching() {
    }

    /**
     * Searches the specified array of objects using a linear search.
     * Examines each item one at a time until the target is found or
     * the search pool between min and max is exhausted. O(n).
     *
     * @param data   the array to be searched
     * @param min    index of the first element to be searched
     * @param max    index of the last element to be searched
     * @param target the element being searched for
     * @return true if the desired element is found
     */
    public static <T> boolean linearSearch(T[] data, int min, int max, T target) {
        int index = min;
        boolean found = false;

        while (!found && index <= max) {
            found = data[index].equals(target);
            index++;
        }
        return found;
    }

    /**
     * Searches the specified sorted array of objects using a recursive
     * binary search. Each comparison eliminates half of the remaining
     * candidates. O(log n).
     *
     * @param data   the sorted array to be searched
     * @param min    index of the first element of the search range
     * @param max    index of the last element of the search range
     * @param target the element being searched for
     * @return true if the desired element is found
     */
    public static <T extends Comparable<T>> boolean binarySearch(T[] data, int min, int max, T target) {
        if (min > max) {                                 // empty range: nothing to search
            return false;
        }

        boolean found = false;
        int midpoint = (min + max) / 2;                  // indexes are never negative here
        int comparison = data[midpoint].compareTo(target);

        if (comparison == 0) {
            found = true;                                // base case: found
        } else if (comparison > 0) {
            if (min <= midpoint - 1) {                   // target can only be in the lower half
                found = binarySearch(data, min, midpoint - 1, target);
            }
        } else if (midpoint + 1 <= max) {                // target can only be in the upper half
            found = binarySearch(data, midpoint + 1, max, target);
        }
        return found;                                    // base case: no candidates left
    }
}
