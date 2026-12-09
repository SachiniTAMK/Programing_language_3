package searchsort;

import java.util.Random;
import java.util.Scanner;

/**
 * Menu based user interface of the Searching and Sorting Testbed.
 *
 * The menu is shown again after every function, so any function can be
 * run as many times as wanted. Only q/Q ends the program. Every function
 * creates its own data, so consecutive runs do not interfere with each other.
 *
 * Functions: 1) linear searching (1p), 2) binary searching (2p),
 * 3) insertion sort, an O(n^2) sort (3p), 4) quicksort, an O(n*log(n))
 * sort (4p), 5) sorting performance test (5p).
 *
 * @author Sachini Alwis
 */
public class Testbed {

    /** Size of the search pool: values 0, ..., 9. */
    private static final int LIST_SIZE = 10;

    /** Size of the random data set of choices 3 and 4. */
    private static final int SORT_SIZE = 10;
    /** Random values of choices 3 and 4 are between -RANGE and RANGE. */
    private static final int RANGE = 100;

    private final Scanner input;
    private final Random random = new Random();

    public Testbed(Scanner input) {
        this.input = input;
    }

    /** Runs the menu loop until the user quits. */
    public void run() {
        boolean running = true;

        while (running) {
            printMenu();
            if (!input.hasNextLine()) {          // input ended (e.g. Ctrl+D): stop cleanly
                break;
            }
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    searchChoice("linear");
                    break;
                case "2":
                    searchChoice("binary");
                    break;
                case "3":
                    sortChoice("insertion sorting");
                    break;
                case "4":
                    sortChoice("quicksort");
                    break;
                case "5":
                    new PerformanceTest(random).run();
                    break;
                case "q":
                case "Q":
                    running = false;
                    break;
                default:
                    System.out.println("Unknown choice " + choice + ".");
                    System.out.println();
                    break;
            }
        }
    }

    private void printMenu() {
        System.out.println("Menu of Searching and Sorting Testbed.");
        System.out.println();
        System.out.println("1)   Linear searching");
        System.out.println("2)   Binary searching");
        System.out.println("3)   O(n^2) type of sorting");
        System.out.println("4)   O(n*log(n)) type of sorting");
        System.out.println("5)   Sorting performance");
        System.out.println();
        System.out.println("q/Q) Quit");
        System.out.println();
        System.out.print("Your choice:  ");
    }

    /**
     * Asks a value and searches it from the list 0, ..., 9 with the given
     * algorithm ("linear" or "binary"). Prints "Found" or "Not found".
     */
    private void searchChoice(String algorithm) {
        Integer[] data = createList();       // fresh list on every run

        System.out.print("In the list are values 0, ..., 9; which value would you like to search with "
                + algorithm + " search? ");
        if (!input.hasNextLine()) {
            return;
        }
        String line = input.nextLine().trim();
        System.out.println();

        Integer target;
        try {
            target = Integer.valueOf(line);
        } catch (NumberFormatException e) {
            System.out.println("Not an integer: " + line);
            System.out.println();
            return;
        }

        boolean found;
        if (algorithm.equals("linear")) {
            found = Searching.linearSearch(data, 0, data.length - 1, target);
        } else {
            found = Searching.binarySearch(data, 0, data.length - 1, target);   // data is sorted
        }

        System.out.println(found ? "Found" : "Not found");
        System.out.println();
    }

    /**
     * Sorts a new random set of ten integers with insertion sort
     * ("insertion sorting") or quicksort ("quicksort") and prints the
     * data set before and after sorting.
     */
    private void sortChoice(String name) {
        Integer[] data = new Integer[SORT_SIZE];
        for (int i = 0; i < SORT_SIZE; i++) {
            data[i] = random.nextInt(2 * RANGE + 1) - RANGE;    // -100 ... 100
        }

        System.out.println();
        System.out.println("Data set before " + name + ":");
        System.out.println(toText(data));

        if (name.equals("insertion sorting")) {
            Sorting.insertionSort(data);                         // O(n^2)
        } else {
            Sorting.quickSort(data);                             // O(n*log(n))
        }

        System.out.println();
        System.out.println("Data set after " + name + ":");
        System.out.println(toText(data));
        System.out.println();
    }

    /** Returns the values separated by single spaces. */
    private static String toText(Integer[] data) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(data[i]);
        }
        return sb.toString();
    }

    /** Creates the sorted search pool 0, 1, ..., 9. */
    private static Integer[] createList() {
        Integer[] data = new Integer[LIST_SIZE];
        for (int i = 0; i < LIST_SIZE; i++) {
            data[i] = i;
        }
        return data;
    }
}
