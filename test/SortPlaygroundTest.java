/*
 * SortPlaygroundTest.java -- unit tests for the Sorting playground
 * ICS 4U0 - Playground: Sorting
 *
 * Two kinds of tests:
 *   - Method tests call each sort on a copy of the playground data and on
 *     small arrays, then check the result is sorted with nothing lost.
 *   - A structure test reads src/SortPlayground.java as text to check
 *     that you wrote the sorts yourself (no Arrays.sort).
 * You don't need to change this file -- just run the tests (see README.md)
 * and fix SortPlayground.java until they all pass.
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Arrays;
import java.util.function.Consumer;

import org.junit.jupiter.api.Test;

public class SortPlaygroundTest {

    /** Long enough for any working sort on 1,000 values; short enough to catch a loop that never ends. */
    private static final Duration LIMIT = Duration.ofSeconds(5);

    /**
     * Sorts a copy of {@code input} with {@code sort} and checks the result
     * against the correctly sorted version. Points at the first index that's wrong.
     */
    private void checkSort(String name, Consumer<int[]> sort, int[] input, String description) {
        int[] actual = input.clone();
        int[] expected = input.clone();
        Arrays.sort(expected);

        assertTimeoutPreemptively(LIMIT, () -> sort.accept(actual),
                name + " never finished on " + description + ". Check your loop conditions.");

        for (int i = 0; i < expected.length; i++) {
            if (expected[i] != actual[i]) {
                fail(name + " on " + description + ": index " + i + " should be " + expected[i]
                        + " but is " + actual[i] + "."
                        + (input.length <= 20
                                ? "\n  input:    " + Arrays.toString(input)
                                        + "\n  expected: " + Arrays.toString(expected)
                                        + "\n  actual:   " + Arrays.toString(actual)
                                : ""));
            }
        }
        assertEquals(expected.length, actual.length, name + " changed the length of the array.");
    }

    /** The cases every sort gets checked against. */
    private void checkAllCases(String name, Consumer<int[]> sort) {
        checkSort(name, sort, new int[0], "an empty array");
        checkSort(name, sort, new int[] {7}, "a one-element array");
        checkSort(name, sort, new int[] {9, 4}, "{9, 4}");
        checkSort(name, sort, new int[] {1, 2, 3, 4, 5, 6, 7, 8}, "already sorted data");
        checkSort(name, sort, new int[] {8, 7, 6, 5, 4, 3, 2, 1}, "data in reverse order");
        checkSort(name, sort, new int[] {5, 3, 5, 1, 3, 5, 1}, "data with repeated values");
        checkSort(name, sort, new int[] {6, 2, 9, 4, 1, 8, 3}, "an odd-length array");
        checkSort(name, sort, SortPlayground.data, "the playground data");
    }

    // ------------------------------------------------------------------
    // Method tests: one per sort
    // ------------------------------------------------------------------

    @Test
    public void bubbleSortSortsEveryCase() {
        // Inner loop stopping at a.length - 2 skips the last pair, and a
        // loop running to a.length goes past the end (a[j + 1]).
        checkAllCases("bubbleSort", SortPlayground::bubbleSort);
    }

    @Test
    public void insertionSortSortsEveryCase() {
        // Shifting a[j] right without saving a[i] first overwrites the
        // value being inserted. Reverse-order data shows it quickly.
        checkAllCases("insertionSort", SortPlayground::insertionSort);
    }

    @Test
    public void selectionSortSortsEveryCase() {
        // Comparing a[j] < a[i] instead of a[j] < a[min] finds the wrong
        // smallest value.
        checkAllCases("selectionSort", SortPlayground::selectionSort);
    }

    @Test
    public void mergeSortSortsEveryCase() {
        // Forgetting to copy what's left of one half after the other runs
        // out drops values. Odd lengths catch uneven splits.
        checkAllCases("mergeSort", SortPlayground::mergeSort);
    }

    // ------------------------------------------------------------------
    // Structure test: reads SortPlayground.java as text
    // ------------------------------------------------------------------

    /** SortPlayground.java with // and block comments removed. */
    private String exerciseCode() {
        Path path = Path.of("src", "SortPlayground.java");
        if (!Files.exists(path)) {
            path = Path.of("..", "src", "SortPlayground.java");
        }
        try {
            String code = Files.readString(path, StandardCharsets.UTF_8);
            code = code.replaceAll("(?s)/\\*.*?\\*/", "");
            code = code.replaceAll("//[^\n]*", "");
            return code;
        } catch (IOException e) {
            fail("Couldn't read src/SortPlayground.java: " + e.getMessage());
            return null;
        }
    }

    @Test
    public void sortsAreWrittenByHand() {
        String code = exerciseCode();
        assertFalse(code.matches("(?s).*\\bArrays\\s*\\.\\s*(sort|parallelSort)\\b.*"),
                "Write the sorts yourself. Don't call Arrays.sort.");
        assertFalse(code.matches("(?s).*\\bCollections\\s*\\.\\s*sort\\b.*"),
                "Write the sorts yourself. Don't call Collections.sort.");
    }
}
