# ICS 4U0 — Playground: Sorting

## Exercise

A place to practise writing sorts from memory. `src/SortPlayground.java` has an array of data and an empty method for each sort. Write each method from its Javadoc, then use `main` to try them out however you like.

1. **`bubbleSort(a)`** compares neighbours and swaps them when they're out of order.
2. **`insertionSort(a)`** shifts larger values right until each value fits into the sorted part.
3. **`selectionSort(a)`** finds the smallest value left and swaps it to the front.
4. **`mergeSort(a)`** splits the array into sorted pieces and merges them back together. You can add your own helper methods for this one.

Every sort changes the array it's given, smallest to largest. Nothing is returned.

- **Write the sorts yourself.** No `Arrays.sort` (a test checks).
- **Don't change the method headers.** Anything else in the file is yours to change.
- Try writing each one without looking at your notes first. Check the notes only when you're stuck.

---

## The data

| Array | What it holds | Length |
|-------|---------------|--------|
| `data` | whole numbers from 1 to 9999, in random order (some repeat) | 1,000 |

Each sort changes `data` itself, so sort a copy if you want to try more than one: `int[] copy = data.clone();`

Some things to try in `main`:

- Sort a copy and print the first and last 10 values.
- Sort a small array you make yourself, like `{5, 2, 9, 1}`, and print it after every pass.
- Sort an array that's already sorted. Which sorts finish faster?
- Add a counter and see how many comparisons each sort makes.

---

## Testing

- Test your code yourself first.
- Open the **Testing** panel from the sidebar (flask icon) and click ▶ **Run Tests**.

A green check next to a test means it passed; a red X means it failed and will show you the expected vs. actual output.
