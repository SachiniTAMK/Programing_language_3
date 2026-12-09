package searchsort;

import java.util.Scanner;

/**
 * Searching and Sorting Program Project, Programming Languages 3, autumn 2026.
 * Start point of the application: creates the testbed and runs its menu.
 *
 * @author Sachini Alwis
 */
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        new Testbed(input).run();
        input.close();
    }
}
