# Java DSA Practice · Search Showdown

Can linear search win on a sorted array? Pick a target, predict both probe counts, and follow the indices to see why.

## Play a round

From this folder with JDK 8 or newer, run these commands once to compile the exercise.

```sh
mkdir build
javac -d build SearchShowdown.java Arrays/LinearSearch.java "Binary Search/IterativeBinarySearch.java"
```

Run `java -cp build SearchShowdown` for the sample round. In a terminal, enter two counts separated by a space, linear first. Press Enter to skip. IDE consoles without an interactive terminal show the answer directly.

Each probe inspects one array position. The trace uses `[index]=value`, starting at index 0. Counts exclude input validation and measure visits, not elapsed time.

## Four experiments

The first number is the target. The rest are sorted values.

| Run with `java -cp build SearchShowdown` followed by | Question |
| --- | --- |
| `2 2 5 6 7 12 66` | Why does linear search win here? |
| `6 2 5 6 7 12 66` | Which index does binary search try first? |
| `8 2 5 6 7 12 66` | How does each algorithm prove that 8 is missing? |
| `4 1 4 4 4 9` | Can two different answers both be correct? |

## Follow the code

1. Inspect the loop in [linear search](Arrays/LinearSearch.java). It can visit all n positions, giving O(n) worst-case time.
2. Follow the interval in [binary search](Binary%20Search/IterativeBinarySearch.java). Each miss removes at least half the remaining candidates, giving O(log n) worst-case time.
3. Change the duplicate round to find both boundaries using [first and last occurrence](Binary%20Search/FirstAndLastOccurrence.java).

Both searches still run independently. Their overloads accept a callback that records each visited index. Keeping the paths for display costs up to O(n) extra space.
